const bcrypt = require('bcrypt');
const jwt = require('jsonwebtoken');
const pool = require('../config/db');

const register = async (req, res) => {
    try {
        const { name, email, password, department } = req.body;

        if (!name || !email || !password) {
            return res.status(400).json({
                success: false,
                message: 'Name, email and password are required'
            });
        }

        const [existingUsers] = await pool.query(
            'SELECT user_id FROM users WHERE email = ?',
            [email]
        );

        if (existingUsers.length > 0) {
            return res.status(409).json({
                success: false,
                message: 'User with this email already exists'
            });
        }

        const passwordHash = await bcrypt.hash(password, 10);

        const [result] = await pool.query(
            `INSERT INTO users
            (name, email, password_hash, department)
            VALUES (?, ?, ?, ?)`,
            [name, email, passwordHash, department || null]
        );

        res.status(201).json({
            success: true,
            message: 'User registered successfully',
            data: {
                user_id: result.insertId,
                name,
                email,
                department: department || null,
                role: 'student'
            }
        });

    } catch (error) {
        console.error('Register error:', error);

        res.status(500).json({
            success: false,
            message: 'Internal server error'
        });
    }
};


const login = async (req, res) => {
    try {
        const { email, password } = req.body;

        if (!email || !password) {
            return res.status(400).json({
                success: false,
                message: 'Email and password are required'
            });
        }

        const [users] = await pool.query(
            `SELECT user_id, name, email, password_hash, department
             FROM users
             WHERE email = ?`,
            [email]
        );

        if (users.length === 0) {
            return res.status(401).json({
                success: false,
                message: 'Invalid email or password'
            });
        }

        const user = users[0];

        const passwordMatch = await bcrypt.compare(
            password,
            user.password_hash
        );

        if (!passwordMatch) {
            return res.status(401).json({
                success: false,
                message: 'Invalid email or password'
            });
        }

        const token = jwt.sign(
            {
                user_id: user.user_id,
                email: user.email,
                type: 'user'
            },
            process.env.JWT_SECRET,
            {
                expiresIn: '2h'
            }
        );

        res.json({
            success: true,
            message: 'Login successful',
            token,
            user: {
                user_id: user.user_id,
                name: user.name,
                email: user.email,
                department: user.department,
                role: 'student'
            }
        });

    } catch (error) {
        console.error('Login error:', error);

        res.status(500).json({
            success: false,
            message: 'Internal server error'
        });
    }
};


const getProfile = async (req, res) => {
    try {
        const [users] = await pool.query(
            `SELECT user_id, name, email, department, created_at
             FROM users
             WHERE user_id = ?`,
            [req.user.user_id]
        );

        if (users.length === 0) {
            return res.status(404).json({
                success: false,
                message: 'User not found'
            });
        }

        res.json({
            success: true,
            data: {
                ...users[0],
                role: 'student'
            }
        });

    } catch (error) {
        console.error('Profile error:', error);

        res.status(500).json({
            success: false,
            message: 'Internal server error'
        });
    }
};


const getUserById = async (req, res) => {
    try {
        const [users] = await pool.query(
            `SELECT user_id, name, email, department
             FROM users
             WHERE user_id = ?`,
            [req.params.userId]
        );

        if (users.length === 0) {
            return res.status(404).json({
                success: false,
                message: 'User not found'
            });
        }

        res.json({
            success: true,
            data: users[0]
        });

    } catch (error) {
        console.error('Internal user lookup error:', error);

        res.status(500).json({
            success: false,
            message: 'Internal server error'
        });
    }
};
module.exports = {
    register,
    login,
    getProfile,
    getUserById
};

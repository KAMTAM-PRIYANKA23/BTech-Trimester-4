const bcrypt = require('bcrypt');
const jwt = require('jsonwebtoken');
const { pool } = require('../config/db');

const login = async (req, res) => {
    try {
        const { email, password } = req.body;

        if (!email || !password) {
            return res.status(400).json({
                success: false,
                message: 'Email and password are required'
            });
        }

        const [admins] = await pool.query(
            `SELECT admin_id, name, email, password_hash, department
             FROM admins
             WHERE email = ?`,
            [email]
        );

        if (admins.length === 0) {
            return res.status(401).json({
                success: false,
                message: 'Invalid email or password'
            });
        }

        const admin = admins[0];

        const passwordMatch = await bcrypt.compare(
            password,
            admin.password_hash
        );

        if (!passwordMatch) {
            return res.status(401).json({
                success: false,
                message: 'Invalid email or password'
            });
        }

        const token = jwt.sign(
            {
                admin_id: admin.admin_id,
                email: admin.email,
                type: 'admin',
                role: 'admin'
            },
            process.env.JWT_SECRET,
            {
                expiresIn: '2h'
            }
        );

        res.json({
            success: true,
            message: 'Admin login successful',
            token,
            user: {
                admin_id: admin.admin_id,
                name: admin.name,
                email: admin.email,
                department: admin.department,
                role: 'admin'
            }
        });

    } catch (error) {
        console.error('Admin login error:', error);

        res.status(500).json({
            success: false,
            message: 'Internal server error'
        });
    }
};

const getProfile = async (req, res) => {
    try {
        const [admins] = await pool.query(
            `SELECT admin_id, name, email, department, created_at
             FROM admins
             WHERE admin_id = ?`,
            [req.admin.admin_id]
        );

        if (admins.length === 0) {
            return res.status(404).json({
                success: false,
                message: 'Admin not found'
            });
        }

        res.json({
            success: true,
            data: {
                ...admins[0],
                role: 'admin'
            }
        });

    } catch (error) {
        console.error('Admin profile error:', error);

        res.status(500).json({
            success: false,
            message: 'Internal server error'
        });
    }
};

module.exports = {
    login,
    getProfile
};
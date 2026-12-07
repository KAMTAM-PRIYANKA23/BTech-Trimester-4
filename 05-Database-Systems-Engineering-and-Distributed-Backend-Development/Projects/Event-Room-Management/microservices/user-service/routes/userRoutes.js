const express = require('express');

const {
    register,
    login,
    getProfile,
    getUserById
} = require('../controllers/userController');

const authenticateToken = require('../middleware/authMiddleware');

const router = express.Router();

// Authentication
router.post('/auth/register', register);
router.post('/auth/login', login);

// User profile
router.get('/users/me', authenticateToken, getProfile);
router.get('/internal/users/:userId', getUserById);

module.exports = router;

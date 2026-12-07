const express = require('express');

const {
    login,
    getProfile
} = require('../controllers/adminController');

const authenticateAdmin = require('../middleware/authMiddleware');

const router = express.Router();

router.post('/auth/login', login);

router.get('/admins/me', authenticateAdmin, getProfile);

module.exports = router;
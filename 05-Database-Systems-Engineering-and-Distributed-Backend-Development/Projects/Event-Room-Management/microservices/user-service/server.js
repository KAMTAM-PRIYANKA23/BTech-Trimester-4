const express = require('express');
const cors = require('cors');
require('dotenv').config();

const userRoutes = require('./routes/userRoutes');

const app = express();

app.use(cors());
app.use(express.json());

app.get('/health', (req, res) => {
    res.json({
        success: true,
        service: 'User Service',
        status: 'running'
    });
});

app.use('/', userRoutes);

const PORT = process.env.PORT || 5001;

app.listen(PORT, () => {
    console.log(`User Service running on http://localhost:${PORT}`);
});
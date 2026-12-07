const express = require('express');
const cors = require('cors');
require('dotenv').config();

const adminRoutes = require('./routes/adminRoutes');

const app = express();

app.use(cors());
app.use(express.json());

app.get('/health', (req, res) => {
    res.json({
        success: true,
        service: 'Admin Service',
        status: 'running'
    });
});

app.use('/admin', adminRoutes);

const PORT = process.env.PORT || 5002;

app.listen(PORT, () => {
    console.log(`Admin Service running on http://localhost:${PORT}`);
});

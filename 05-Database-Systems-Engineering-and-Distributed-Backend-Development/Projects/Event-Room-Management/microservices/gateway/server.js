const express = require('express');
const cors = require('cors');
const axios = require('axios');

const app = express();

app.use(cors());
app.use(express.json());

// ================================
// Gateway Health Check
// ================================

app.get('/health', (req, res) => {
    res.json({
        success: true,
        service: 'API Gateway',
        status: 'running'
    });
});

// ================================
// User Service
// ================================

app.use('/api/auth', async (req, res) => {
    await forwardRequest(
        req,
        res,
        'http://localhost:5001'
    );
});

app.use('/api/users', async (req, res) => {
    await forwardRequest(
        req,
        res,
        'http://localhost:5001'
    );
});

// ================================
// Event Service
// ================================

app.use('/api/events', async (req, res) => {
    await forwardRequest(
        req,
        res,
        'http://localhost:5003'
    );
});

app.use('/api/rooms', async (req, res) => {
    await forwardRequest(
        req,
        res,
        'http://localhost:5003'
    );
});

app.use('/api/registrations', async (req, res) => {
    await forwardRequest(
        req,
        res,
        'http://localhost:5003'
    );
});

app.use('/api/bookings', async (req, res) => {
    await forwardRequest(
        req,
        res,
        'http://localhost:5003'
    );
});

app.use('/api/occupancy', async (req, res) => {
    await forwardRequest(
        req,
        res,
        'http://localhost:5003'
    );
});

// ================================
// Admin Service
// ================================

app.use('/api/admin', async (req, res) => {
    await forwardRequest(
        req,
        res,
        'http://localhost:5002'
    );
});

// ================================
// Forwarding Function
// ================================

async function forwardRequest(req, res, serviceUrl) {
    try {
        const servicePath = req.originalUrl.replace(/^\/api/, '');

        const response = await axios({
            method: req.method,
            url: `${serviceUrl}${servicePath}`,
            data: req.body,

            headers: {
                'Content-Type': 'application/json',

                ...(req.headers.authorization
                    ? {
                        Authorization: req.headers.authorization
                    }
                    : {})
            },

            validateStatus: () => true
        });

        res
            .status(response.status)
            .json(response.data);

    } catch (error) {
        console.error(
            'Gateway forwarding error:',
            error.message
        );

        res.status(502).json({
            success: false,
            message: 'Target service is unavailable'
        });
    }
}

// ================================
// Start Gateway
// ================================

const PORT = 4000;

app.listen(PORT, () => {
    console.log(
        `API Gateway running on http://localhost:${PORT}`
    );
});
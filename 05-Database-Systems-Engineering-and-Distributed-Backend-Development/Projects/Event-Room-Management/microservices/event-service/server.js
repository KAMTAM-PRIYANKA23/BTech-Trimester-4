const express = require('express');
const cors = require('cors');
require('dotenv').config();

const eventRoutes = require('./routes/eventRoutes');
const registrationRoutes = require('./routes/registrationRoutes');
const roomRoutes = require('./routes/roomRoutes');
const bookingRoutes = require('./routes/bookingRoutes');
const occupancyRoutes = require('./routes/occupancyRoutes');

const app = express();

app.use(cors());
app.use(express.json());

app.get('/health', (req, res) => {
    res.json({
        success: true,
        service: 'Event Service',
        status: 'running'
    });
});

app.use('/events', eventRoutes);
app.use('/registrations', registrationRoutes);
app.use('/rooms', roomRoutes);
app.use('/bookings', bookingRoutes);
app.use('/occupancy', occupancyRoutes);

const PORT = process.env.PORT || 5003;

app.listen(PORT, () => {
    console.log(`Event Service running on http://localhost:${PORT}`);
});
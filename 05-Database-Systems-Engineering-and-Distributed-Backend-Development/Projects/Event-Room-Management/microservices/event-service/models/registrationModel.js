// models/registrationModel.js
const { pool } = require('../config/db');

const USER_SERVICE_URL =
    process.env.USER_SERVICE_URL || 'http://localhost:5001';

// Get student details from User Service.
// Event Service must not directly access user_service_db.
async function getUserById(userId) {
    try {
        const response = await fetch(
            `${USER_SERVICE_URL}/internal/users/${userId}`
        );

        if (!response.ok) {
            return null;
        }

        const result = await response.json();

        return result.success ? result.data : null;

    } catch (error) {
        console.error(
            `User Service lookup failed for user ${userId}:`,
            error.message
        );

        return null;
    }
}

async function findRegistration(userId, eventId) {
    const [rows] = await pool.query(
        'SELECT * FROM registrations WHERE user_id = ? AND event_id = ?',
        [userId, eventId]
    );

    return rows[0];
}

async function countActiveRegistrations(eventId) {
    const [[row]] = await pool.query(
        "SELECT COUNT(*) AS count FROM registrations WHERE event_id = ? AND status = 'Registered'",
        [eventId]
    );

    return row.count;
}

async function createRegistration(userId, eventId, notes) {
    const [result] = await pool.query(
        `INSERT INTO registrations
         (user_id, event_id, status, notes)
         VALUES (?, ?, 'Registered', ?)`,
        [userId, eventId, notes || null]
    );

    return result.insertId;
}

async function getRegistrationById(registrationId) {
    const [rows] = await pool.query(
        `SELECT
            reg.*,
            e.event_name,
            e.start_date,
            e.end_date
         FROM registrations reg
         JOIN events e
            ON reg.event_id = e.event_id
         WHERE reg.registration_id = ?`,
        [registrationId]
    );

    if (rows.length === 0) {
        return null;
    }

    const registration = rows[0];

    const user = await getUserById(registration.user_id);

    return {
        ...registration,
        student_name: user?.name || null,
        student_email: user?.email || null,
        department: user?.department || null
    };
}

// A student's own registrations.
async function getMyRegistrations(userId) {
    const [rows] = await pool.query(
        `SELECT
            reg.registration_id,
            reg.status,
            reg.registration_date,
            reg.notes,
            e.event_id,
            e.event_name,
            e.event_type,
            e.start_date,
            e.end_date,
            r.room_name,
            r.room_number
         FROM registrations reg
         JOIN events e
            ON reg.event_id = e.event_id
         LEFT JOIN rooms r
            ON e.room_id = r.room_id
         WHERE reg.user_id = ?
         ORDER BY e.start_date DESC`,
        [userId]
    );

    return rows;
}

// All registrations for one event.
async function getRegistrationsByEvent(eventId) {
    const [rows] = await pool.query(
        `SELECT
            reg.registration_id,
            reg.status,
            reg.registration_date,
            reg.notes,
            reg.user_id
         FROM registrations reg
         WHERE reg.event_id = ?
         ORDER BY reg.registration_date ASC`,
        [eventId]
    );

    const enrichedRows = await Promise.all(
        rows.map(async (registration) => {
            const user = await getUserById(registration.user_id);

            return {
                ...registration,
                student_name: user?.name || null,
                student_email: user?.email || null,
                department: user?.department || null
            };
        })
    );

    return enrichedRows;
}

// Admin-wide registration view.
async function getAllRegistrations({ eventId, status }) {
    const conditions = [];
    const params = [];

    if (eventId) {
        conditions.push('reg.event_id = ?');
        params.push(eventId);
    }

    if (status) {
        conditions.push('reg.status = ?');
        params.push(status);
    }

    const whereClause = conditions.length
        ? `WHERE ${conditions.join(' AND ')}`
        : '';

    const [rows] = await pool.query(
        `SELECT
            reg.registration_id,
            reg.status,
            reg.registration_date,
            reg.notes,
            reg.user_id,
            e.event_id,
            e.event_name
         FROM registrations reg
         JOIN events e
            ON reg.event_id = e.event_id
         ${whereClause}
         ORDER BY reg.registration_date DESC`,
        params
    );

    const enrichedRows = await Promise.all(
        rows.map(async (registration) => {
            const user = await getUserById(registration.user_id);

            return {
                ...registration,
                student_name: user?.name || null,
                student_email: user?.email || null,
                department: user?.department || null
            };
        })
    );

    return enrichedRows;
}

module.exports = {
    findRegistration,
    countActiveRegistrations,
    createRegistration,
    getRegistrationById,
    getMyRegistrations,
    getRegistrationsByEvent,
    getAllRegistrations
};

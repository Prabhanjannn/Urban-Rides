import { useEffect, useState } from "react";
import api from "../api";
import "./css/DashboardPage.css";

export default function DashboardPage() {
    const [stats, setStats] = useState({
        users: 0,
        drivers: 0,
        rides: 0,
        bookings: 0
    });

    const [activities, setActivities] = useState([]);

    useEffect(() => {
        Promise.all([
            api.get("/users"),
            api.get("/driver-profiles"),
            api.get("/rides"),
            api.get("/bookings"),
            api.get("/admin/recent-activity") // ✅ NEW
        ])
            .then(([usersRes, driversRes, ridesRes, bookingsRes, activityRes]) => {
                setStats({
                    users: usersRes.data.length,
                    drivers: driversRes.data.length,
                    rides: ridesRes.data.length,
                    bookings: bookingsRes.data.length
                });

                setActivities(activityRes.data); // ✅ set activity
            })
            .catch(err => console.error(err));
    }, []);

    return (
        <div className="dashboard">

            {/* Header */}
            <div className="dashboard-header">
                <h1>Admin Dashboard</h1>
                <p>Overview of platform activity and statistics</p>
            </div>

            {/* Stat Cards */}
            <div className="dashboard-cards">
                <div className="card users">
                    <h3>Users</h3>
                    <span>{stats.users}</span>
                </div>

                <div className="card drivers">
                    <h3>Drivers</h3>
                    <span>{stats.drivers}</span>
                </div>

                <div className="card rides">
                    <h3>Rides</h3>
                    <span>{stats.rides}</span>
                </div>

                <div className="card bookings">
                    <h3>Bookings</h3>
                    <span>{stats.bookings}</span>
                </div>
            </div>

            {/* ✅ Recent Activity Section */}
            <div className="recent-activity">
                <h2>Recent Activity</h2>

                {activities.length === 0 ? (
                    <p className="empty">No recent activity</p>
                ) : (
                    <ul>
                        {activities.map((a, index) => (
                            <li key={index}>
                                <span className="message">{a.message}</span>
                                <span className="time">{a.time}</span>
                            </li>
                        ))}
                    </ul>
                )}
            </div>

        </div>
    );
}

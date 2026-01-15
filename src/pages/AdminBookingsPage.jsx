import { useEffect, useState } from "react";
import api from "../api";
import "./css/BookingsPage.css";

export default function AdminBookingsPage() {
    const [bookings, setBookings] = useState([]);

    useEffect(() => {
        api.get("/bookings")
            .then(res => setBookings(res.data))
            .catch(err => console.error("Failed to load bookings", err));
    }, []);

    return (
        <div className="bookings-page">
            <h2>All Bookings (Admin)</h2>

            <table className="bookings-table">
                <thead>
                    <tr>
                        <th>Passenger</th>
                        <th>Driver</th> {/* Added Driver Column */}
                        <th>Origin</th>
                        <th>Destination</th>
                        <th>Status</th>
                    </tr>
                </thead>
                <tbody>
                    {bookings.map(b => (
                        <tr key={b.id}>
                            <td>{b.passengerName}</td>
                            <td>{b.driverName || "Unassigned"}</td> {/* Only driver name */}
                            <td>{b.origin}</td>
                            <td>{b.destination}</td>
                            <td>
                                <span className={`status ${b.status?.toLowerCase()}`}>
                                    {b.status || "—"}
                                </span>
                            </td>
                        </tr>
                    ))}
                </tbody>
            </table>
        </div>
    );
}

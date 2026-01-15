import { useEffect, useState } from "react";
import api from "../api";
import "./css/BookingsPage.css";
import { getRole } from "../auth";

export default function MyBookingsPage() {
    const [bookings, setBookings] = useState([]);
    const [loading, setLoading] = useState(true);
    const role = getRole();

    useEffect(() => {
        const endpoint =
            role === "ADMIN"
                ? "/bookings"
                : "/bookings/my-rides";

        api.get(endpoint)
            .then(res => setBookings(res.data))
            .catch(err => {
                console.error("Failed to load bookings", err);
                setBookings([]);
            })
            .finally(() => setLoading(false));
    }, [role]);

    if (loading) return <p>Loading bookings...</p>;

    return (
        <div className="bookings-page">
            <h2>{role === "ADMIN" ? "All Bookings" : "My Booked Rides"}</h2>

            {bookings.length === 0 ? (
                <p>No bookings found.</p>
            ) : (
                <table className="bookings-table">
                    <thead>
                        <tr>
                            <th>Origin</th>
                            <th>Destination</th>

                            {role !== "ADMIN" && (
                                <>
                                    <th>Driver</th>
                                    <th>Car</th>
                                    <th>Driver Phone</th>
                                    <th>Departure</th>
                                    <th>Status</th>
                                </>
                            )}

                            {role === "ADMIN" && (
                                <>
                                    <th>Passenger</th>
                                    <th>Driver</th>
                                    <th>Status</th>
                                    <th>Driver Phone</th>
                                </>
                            )}
                        </tr>
                    </thead>

                    <tbody>
                        {bookings.map(b => (
                            <tr key={b.id}>
                                <td>{b.origin}</td>
                                <td>{b.destination}</td>

                                {/* PASSENGER VIEW */}
                                {role !== "ADMIN" && (
                                    <>
                                        <td>{b.driverName}</td>
                                        <td>{b.carDetails || "—"}</td>

                                        <td>
                                            {b.status === "CONFIRMED"
                                                ? b.driverPhoneNumber || "—"
                                                : "—"}
                                        </td>

                                        <td>
                                            {b.departureTime
                                                ? new Date(b.departureTime).toLocaleString()
                                                : "—"}
                                        </td>

                                        <td>
                                            <span className={`status ${b.status.toLowerCase()}`}>
                                                {b.status}
                                            </span>
                                        </td>
                                    </>
                                )}

                                {/* ADMIN VIEW */}
                                {role === "ADMIN" && (
                                    <>
                                        <td>{b.passengerName}</td>
                                        <td>{b.driverName}</td>
                                        <td>
                                            <span className={`status ${b.status.toLowerCase()}`}>
                                                {b.status}
                                            </span>
                                        </td>
                                        <td>{b.driverPhoneNumber || "—"}</td>
                                    </>
                                )}
                            </tr>
                        ))}
                    </tbody>
                </table>
            )}
        </div>
    );
}

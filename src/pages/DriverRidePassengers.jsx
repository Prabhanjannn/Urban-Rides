import { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import api from "../api";
import "./css/DriverRidePassengers.css";

export default function DriverRidePassengers() {
    const { rideId } = useParams();

    const [passengers, setPassengers] = useState([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState("");

    // ✅ CORRECT ENDPOINT
    const fetchPassengers = async () => {
        try {
            setLoading(true);
            const res = await api.get(`/bookings/ride/${rideId}`);
            setPassengers(res.data);
            setLoading(false);
        } catch (err) {
            console.error(err.response);
            setError("Failed to load passengers");
            setLoading(false);
        }
    };

    useEffect(() => {
        fetchPassengers();
    }, [rideId]);

    const confirmBooking = async (bookingId) => {
        try {
            await api.put(`/bookings/${bookingId}/confirm`);
            fetchPassengers(); // refresh table
        } catch (err) {
            console.error("CONFIRM ERROR:", err.response?.data);
            alert(err.response?.data?.message || "Failed to confirm booking");
        }
    };


    const rejectBooking = async (bookingId) => {
        try {
            await api.put(`/bookings/${bookingId}/reject`);
            fetchPassengers();
        } catch (err) {
            console.error("REJECT ERROR:", err.response?.data);
            alert(err.response?.data || "Failed to reject booking");
        }
    };

    if (loading) return <p className="loading-text">Loading passengers...</p>;
    if (error) return <p className="error-text">{error}</p>;

    return (
        <div className="driver-passengers-page">
            <div className="driver-passengers-card">
                <h2>Passengers for this Ride</h2>

                {passengers.length === 0 ? (
                    <p className="empty-text">No booking requests yet.</p>
                ) : (
                    <table className="passenger-table">
                        <thead>
                            <tr>
                                <th>Name</th>
                                <th>Status</th>
                                <th>Action</th>
                            </tr>
                        </thead>
                        <tbody>
                            {passengers.map((p) => (
                                <tr key={p.id}>
                                    <td>{p.passengerName}</td>
                                    <td>
                                        <span className={`status ${p.status.toLowerCase()}`}>
                                            {p.status}
                                        </span>
                                    </td>
                                    <td>
                                        {p.status === "PENDING" ? (
                                            <>
                                                <button
                                                    className="confirm-btn"
                                                    onClick={() => confirmBooking(p.id)}
                                                >
                                                    Confirm
                                                </button>
                                                <button
                                                    className="reject-btn"
                                                    onClick={() => rejectBooking(p.id)}
                                                >
                                                    Reject
                                                </button>
                                            </>
                                        ) : (
                                            <span>—</span>
                                        )}
                                    </td>
                                </tr>
                            ))}
                        </tbody>
                    </table>
                )}
            </div>
        </div>
    );
}

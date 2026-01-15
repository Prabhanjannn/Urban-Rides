import { useEffect, useState } from "react";
import api from "../api";
import "./css/BookRidePage.css";


export default function BookRidePage() {
    const [rides, setRides] = useState([]);
    const [rideId, setRideId] = useState("");
    const [bookedRideIds, setBookedRideIds] = useState([]);
    const [loading, setLoading] = useState(false);

    useEffect(() => {
        api.get("/rides")
            .then(res => setRides(res.data))
            .catch(err => console.error("Failed to load rides", err));

        api.get("/bookings/my-rides")
            .then(res => {
                const ids = res.data.map(b => b.rideId);
                setBookedRideIds(ids);
            })
            .catch(() => setBookedRideIds([]));
    }, []);

    const handleSubmit = (e) => {
        e.preventDefault();
        if (!rideId) return alert("Select a ride");

        const rideIdNumber = Number(rideId); // safer than parseInt
        if (isNaN(rideIdNumber)) return alert("Invalid ride selected");

        setLoading(true);

        api.post("/bookings", { rideId: rideIdNumber })
            .then(() => {
                alert("Booking successful");
                setRideId("");
                return api.get("/bookings/my-rides");
            })
            .then(res => {
                const ids = res.data.map(b => b.rideId);
                setBookedRideIds(ids);
            })
            .catch(err => {
                if (err.response?.status === 409) {
                    alert("You have already booked this ride.");
                } else if (err.response?.data) {
                    alert("Booking failed: " + err.response.data);
                } else {
                    alert("Booking failed");
                }
            })
            .finally(() => setLoading(false));
    };


    return (
        <div className="book-ride-page">
            <div className="book-ride-card">
                <h2>Book a Ride</h2>

                <form onSubmit={handleSubmit}>
                    <div className="book-ride-form-group">
                        <label>Select Ride</label>
                        <select
                            value={rideId}
                            onChange={e => setRideId(e.target.value)}
                            required
                        >
                            <option value="">Choose a ride</option>
                            {rides.map(r => (
                                <option
                                    key={r.id}
                                    value={r.id}
                                    disabled={bookedRideIds.includes(r.id)}
                                >
                                    {r.origin} → {r.destination}
                                    {bookedRideIds.includes(r.id)
                                        ? " (Already booked)"
                                        : ""}
                                </option>
                            ))}
                        </select>
                    </div>

                    <button
                        className="book-ride-button"
                        type="submit"
                        disabled={loading || !rideId}
                    >
                        {loading ? "Booking..." : "Book Ride"}
                    </button>
                </form>
            </div>
        </div>
    );

}

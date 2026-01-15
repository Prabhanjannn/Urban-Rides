import { useState, useEffect } from "react";
import api from "../api";
import { useNavigate } from "react-router-dom";
import "./css/CreateRidePage.css";


export default function CreateRidePage() {
    const navigate = useNavigate();

    const [ride, setRide] = useState({
        origin: "",
        destination: "",
        departureTime: "",
        availableSeats: ""
    });

    // 🔒 Guard: driver must have profile
    useEffect(() => {
        api.get("/driver-profiles/me")
            .catch(err => {
                const status = err.response?.status;
                if (status === 400 || status === 403 || status === 404) {
                    alert("Please create your driver profile before creating rides.");
                    navigate("/driver-profiles/create");
                }
            });
    }, [navigate]);

    const handleChange = (e) => {
        setRide({ ...ride, [e.target.name]: e.target.value });
    };

    const handleSubmit = (e) => {
        e.preventDefault();

        const payload = {
            origin: ride.origin,
            destination: ride.destination,
            departureTime: ride.departureTime,
            availableSeats: Number(ride.availableSeats)
        };

        api.post("/rides", payload)
            .then(() => {
                alert("Ride created successfully");
                navigate("/rides");
            })
            .catch(err => {
                const message = err.response?.data?.message;
                if (message === "Driver profile not created") {
                    alert("Please create your driver profile first.");
                    navigate("/driver-profiles/create");
                } else {
                    alert(message || "Failed to create ride");
                }
            });
    };

    return (
        <div className="create-ride-page">
            <h2>Create Ride</h2>

            <form onSubmit={handleSubmit}>
                <input
                    name="origin"
                    placeholder="Origin"
                    value={ride.origin}
                    onChange={handleChange}
                    required
                />

                <input
                    name="destination"
                    placeholder="Destination"
                    value={ride.destination}
                    onChange={handleChange}
                    required
                />

                <input
                    type="text"
                    name="departureTime"
                    placeholder="Select Date"
                    value={ride.departureTime}
                    onChange={handleChange}
                    onFocus={(e) => e.target.type = 'datetime-local'}
                    required
                />


                <input
                    type="number"
                    name="availableSeats"
                    placeholder="Available Seats"
                    min="1"
                    value={ride.availableSeats}
                    onChange={handleChange}
                    required
                />

                <button type="submit">Create Ride</button>
            </form>
        </div>
    );
}

import { useEffect, useState } from "react";
import api from "../api";
import { useNavigate } from "react-router-dom";
import "./css/RidesPage.css";
import { getRole } from "../auth";

export default function RidesPage() {
    const [rides, setRides] = useState([]);
    const [searchQuery, setSearchQuery] = useState("");
    const [filteredRides, setFilteredRides] = useState([]);
    const navigate = useNavigate();
    const role = getRole();

    useEffect(() => {
        const endpoint = role === "DRIVER" ? "/rides/my-rides" : "/rides";

        api.get(endpoint)
            .then(res => {
                setRides(res.data);
                setFilteredRides(res.data);
            })
            .catch(err => console.error("Failed to load rides", err));
    }, [role]);

    // Live filter rides as passenger types
    useEffect(() => {
        const query = searchQuery.toLowerCase();
        const results = rides.filter(r =>
            r.origin.toLowerCase().includes(query) ||
            r.destination.toLowerCase().includes(query) ||
            r.driverName.toLowerCase().includes(query)
        );
        setFilteredRides(results);
    }, [searchQuery, rides]);

    return (
        <div className="rides-page">
            <div className="rides-header">
                <h1>
                    {role === "DRIVER" ? "My Rides" : "Available Rides"}
                </h1>

                {role === "DRIVER" && (
                    <button onClick={() => navigate("/rides/create")}>
                        Create Ride
                    </button>
                )}
            </div>

            {role === "PASSENGER" && (
                <div className="rides-search">
                    <input
                        type="text"
                        placeholder="Search rides by destination, origin, or driver..."
                        value={searchQuery}
                        onChange={e => setSearchQuery(e.target.value)}
                    />
                </div>
            )}

            <table className="rides-table">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Origin</th>
                        <th>Destination</th>
                        <th>Driver</th>
                        <th>Seats</th>
                        <th>Action</th>
                    </tr>
                </thead>
                <tbody>
                    {filteredRides.map(ride => (
                        <tr key={ride.id}>
                            <td>{ride.id}</td>
                            <td>{ride.origin}</td>
                            <td>{ride.destination}</td>
                            <td>{ride.driverName}</td>
                            <td>{ride.availableSeats}</td>
                            <td>
                                {role === "PASSENGER" && ride.availableSeats > 0 && (
                                    <button onClick={() => navigate(`/book-ride?rideId=${ride.id}`)}>
                                        Book
                                    </button>
                                )}

                                {role === "PASSENGER" && ride.availableSeats === 0 && (
                                    <span className="sold-out">Sold Out</span>
                                )}

                                {role === "DRIVER" && (
                                    <button
                                        onClick={() => navigate(`/driver/rides/${ride.id}/passengers`)}
                                        className="view-passengers-btn"
                                    >
                                        View Passengers
                                    </button>
                                )}
                            </td>
                        </tr>
                    ))}
                </tbody>
            </table>
        </div>
    );
}

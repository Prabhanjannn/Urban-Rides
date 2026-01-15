import { useEffect, useState } from "react";
import api from "../api";

export default function AdminRidesPage() {
    const [rides, setRides] = useState([]);

    useEffect(() => {
        api.get("/rides")
            .then(res => setRides(res.data))
            .catch(err => console.error("Failed to load rides", err));
    }, []);

    return (
        <div className="rides-page">
            <h2>All Rides (Admin)</h2>

            <table className="rides-table">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Origin</th>
                        <th>Destination</th>
                        <th>Driver</th>
                        <th>Seats</th>
                    </tr>
                </thead>
                <tbody>
                    {rides.map(r => (
                        <tr key={r.id}>
                            <td>{r.id}</td>
                            <td>{r.origin}</td>
                            <td>{r.destination}</td>
                            <td>{r.driverName}</td>
                            <td>{r.availableSeats}</td>
                        </tr>
                    ))}
                </tbody>
            </table>
        </div>
    );
}

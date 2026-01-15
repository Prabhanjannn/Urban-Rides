import { useEffect, useState } from "react";
import api from "../api";
import { FaPhoneAlt } from "react-icons/fa"; // ✅ import phone icon
import "./css/DriverProfilesPage.css";

export default function DriverProfilesPage() {
    const [drivers, setDrivers] = useState([]);

    useEffect(() => {
        api.get("/driver-profiles")
            .then(res => setDrivers(res.data))
            .catch(err => console.error(err));
    }, []);

    return (
        <div className="driver-profiles-page">
            <h1>Driver Profiles</h1>
            <table className="driver-profiles-table">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>User</th>
                        <th>License Number</th>
                        <th>Car Details</th>
                        <th>Contact Number</th> {/* ✅ New column */}
                    </tr>
                </thead>
                <tbody>
                    {drivers.map(d => (
                        <tr key={d.id}>
                            <td>{d.id}</td>
                            <td>{d.userName}</td>
                            <td>{d.licenseNumber}</td>
                            <td>{d.carDetails || "—"}</td>
                            <td>
                                {d.phoneNumber ? (
                                    <>
                                        <FaPhoneAlt style={{ marginRight: "6px", color: "#4338ca" }} />
                                        {d.phoneNumber}
                                    </>
                                ) : (
                                    "—"
                                )}
                            </td>
                        </tr>
                    ))}
                </tbody>
            </table>
        </div>
    );
}

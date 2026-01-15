import { useState, useEffect } from "react";
import api from "../api";
import { useNavigate } from "react-router-dom";
import { getRole } from "../auth";
import "./css/CreateDriverProfilePage.css";

export default function CreateDriverProfilePage() {
    const navigate = useNavigate();
    const role = getRole();

    const [drivers, setDrivers] = useState([]);
    const [profile, setProfile] = useState({
        userId: "",
        carDetails: "",
        licenseNumber: "",
        phoneNumber: ""
    });

    // Load drivers only for ADMIN
    useEffect(() => {
        if (role !== "ADMIN") return;

        api.get("/users")
            .then(res => {
                const driverUsers = res.data.filter(
                    user => user.role === "DRIVER" && !user.driverProfile
                );
                setDrivers(driverUsers);
            })
            .catch(err => console.error(err));
    }, [role]);

    const handleChange = (e) => {
        setProfile({ ...profile, [e.target.name]: e.target.value });
    };

    const handleSubmit = (e) => {
        e.preventDefault();

        const payload = {
            carDetails: profile.carDetails,
            licenseNumber: profile.licenseNumber,
            phoneNumber: profile.phoneNumber
        };

        console.log("Creating profile with payload:", payload); // ✅ Add this line

        if (role === "ADMIN") {
            payload.userId = Number(profile.userId);

            api.post("/driver-profiles/admin", payload)
                .then(() => {
                    alert("Driver profile created successfully");
                    navigate("/rides/create");
                })
                .catch(err => {
                    console.error(err.response?.data || err.message);
                    alert(err.response?.data?.message || "Failed to create driver profile");
                });

        } else {
            api.post("/driver-profiles", payload)
                .then(() => {
                    alert("Driver profile created successfully");
                    navigate("/rides/create");
                })
                .catch(err => {
                    console.error(err.response?.data || err.message);
                    alert(err.response?.data?.message || "Failed to create driver profile");
                });
        }
    };



    return (
        <div className="driver-profile-page">
            <h2>Create Driver Profile</h2>

            <form onSubmit={handleSubmit}>
                {role === "ADMIN" && (
                    <select
                        name="userId"
                        value={profile.userId}
                        onChange={handleChange}
                        required
                    >
                        <option value="">Select Driver</option>
                        {drivers.map(d => (
                            <option key={d.id} value={d.id}>
                                {d.name} ({d.email})
                            </option>
                        ))}
                    </select>
                )}

                <input
                    name="carDetails"
                    placeholder="Car Details (e.g., Swift Dzire)"
                    value={profile.carDetails}
                    onChange={handleChange}
                    required
                />

                <input
                    name="licenseNumber"
                    placeholder="License Number"
                    value={profile.licenseNumber}
                    onChange={handleChange}
                    required
                />

                <input
                    name="phoneNumber"
                    placeholder="Phone Number"
                    value={profile.phoneNumber}
                    onChange={handleChange}
                    required
                />

                <button type="submit">Create Profile</button>
            </form>
        </div>
    );
}

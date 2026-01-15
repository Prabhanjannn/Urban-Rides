import { useEffect, useState } from "react";
import api from "../api";
import "./css/MyDriverProfilePage.css";

export default function MyDriverProfilePage() {
    const [profile, setProfile] = useState(null);
    const [loading, setLoading] = useState(true);

    // ✅ Place the useEffect here, inside the component
    useEffect(() => {
        api.get("/driver-profiles/me")
            .then(res => {
                console.log(res.data); // 🔍 This logs the API response to check phoneNumber
                setProfile(res.data);
            })
            .catch(() => setProfile(null))
            .finally(() => setLoading(false));
    }, []); // Empty dependency array -> runs once on component mount

    if (loading) return <p>Loading profile...</p>;

    if (!profile) {
        return <p>No driver profile found. Please create one.</p>;
    }

    return (
        <div className="driver-profile-page">
            <h2>My Driver Profile</h2>

            <p><strong>Name:</strong> {profile.userName}</p>
            <p><strong>License Number:</strong> {profile.licenseNumber}</p>
            <p><strong>Car Details:</strong> {profile.carDetails}</p>
            <p><strong>Phone Number:</strong> {profile.phoneNumber}</p>
        </div>
    );
}

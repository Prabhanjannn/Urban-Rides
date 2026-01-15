import { useState } from "react";
import api from "../api";
import { useNavigate } from "react-router-dom";
import "./ForgotPassword.css";


export default function ForgotPasswordPage() {
    const [email, setEmail] = useState("");
    const [newPassword, setNewPassword] = useState("");
    const [message, setMessage] = useState("");
    const navigate = useNavigate();

    const handleReset = async (e) => {
        e.preventDefault();

        try {
            await api.post("/auth/reset-password", {
                email: email,
                newPassword: newPassword
            });

            setMessage("Password reset successful. Redirecting to login...");
            setTimeout(() => navigate("/login"), 2000);

        } catch (err) {
            setMessage("Email not found or reset failed");
        }
    };

    return (
        <div className="forgot-password-page">
            <form onSubmit={handleReset} className="forgot-password-container">
                <h2>Reset Password</h2>

                <input
                    type="email"
                    placeholder="Enter your registered email"
                    value={email}
                    onChange={(e) => setEmail(e.target.value)}
                    required
                />

                <input
                    type="password"
                    placeholder="Enter new password"
                    value={newPassword}
                    onChange={(e) => setNewPassword(e.target.value)}
                    required
                />

                {message && <p>{message}</p>}

                <button type="submit">Reset Password</button>
            </form>
        </div>
    );
}

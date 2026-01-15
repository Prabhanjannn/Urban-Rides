import { useState } from "react";
import { useNavigate } from "react-router-dom";
import api from "../api"; // your axios instance
import "./Register.css";
 // new CSS for Register only

export default function Register() {
    const [name, setName] = useState("");
    const [email, setEmail] = useState("");
    const [password, setPassword] = useState("");
    const [role, setRole] = useState("DRIVER"); // default role
    const [error, setError] = useState("");
    const navigate = useNavigate();

    const handleRegister = async (e) => {
        e.preventDefault();
        setError("");

        try {
            // Call backend registration endpoint
            await api.post("/auth/register", { name, email, password, role });

            alert("Registration successful! Please log in.");
            navigate("/login"); // redirect to login page
        } catch (err) {
            console.error(err);
            setError("Registration failed. Email may already exist.");
        }
    };

    return (
        <div className="register-page">
            <div className="register-container">
                <h2>Register</h2>

                <form onSubmit={handleRegister} autoComplete="off">
                    <input
                        type="text"
                        placeholder="Full Name"
                        value={name}
                        onChange={(e) => setName(e.target.value)}
                        required
                        autoComplete="off"
                    />

                    <input
                        type="email"
                        placeholder="Email"
                        value={email}
                        onChange={(e) => setEmail(e.target.value)}
                        required
                        autoComplete="off"
                    />

                    <input
                        type="password"
                        placeholder="Password"
                        value={password}
                        onChange={(e) => setPassword(e.target.value)}
                        required
                        autoComplete="new-password"
                    />

                    <select value={role} onChange={(e) => setRole(e.target.value)} required>
                        <option value="DRIVER">Driver</option>
                        <option value="PASSENGER">Passenger</option>
                    </select>

                    {error && <div className="error">{error}</div>}

                    <button type="submit">Register</button>
                </form>
            </div>
        </div>
    );
}

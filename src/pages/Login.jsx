import { useState } from "react";
import { useNavigate } from "react-router-dom";
import { login } from "../auth";
import "./Login.css";

export default function Login() {
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [error, setError] = useState("");
  const navigate = useNavigate();

  const handleLogin = async (e) => {
    e.preventDefault();
    setError("");

    try {
      const auth = await login(email, password);

      // Redirect based on role
      if (auth.role === "ADMIN") navigate("/");
      else if (auth.role === "DRIVER" || auth.role === "PASSENGER") navigate("/rides");
      else navigate("/login");
    } catch (err) {
      console.error(err);
      setError("Invalid email or password");
    }
  };

  return (
    <div className="login-page">
      <div className="login-container">
        <h2 className="login-title">Login</h2>
        <p className="login-label">What's your email and password?</p>

        <form onSubmit={handleLogin} autoComplete="off">
          <input
            type="email"
            placeholder="Email or Phone"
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

          {error && <div className="login-error">{error}</div>}

          {/* Forgot Password */}
          <div className="forgot-password">
            <a href="/forgot-password">Forgot Password?</a>
          </div>

          <button type="submit" className="login-button">
            Login
          </button>
        </form>

      </div>
    </div>
  );
}

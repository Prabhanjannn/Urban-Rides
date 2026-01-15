import { Link } from "react-router-dom";
import "../components/Navbar.css";

// Import icons
import { FaHome, FaInfoCircle, FaSignInAlt, FaUserPlus } from "react-icons/fa";

export default function GuestNavbar() {
    return (
        <nav className="navbar">
            <div className="navbar-left">
                <img
                    src="/Images/UrbanRideLogo.jpg"
                    alt="UrbanRide Logo"
                    className="navbar-logo-img"
                />
                <span className="navbar-logo-text">UrbanRide</span>
            </div>

            <div className="navbar-links">
                <Link to="/">
                    <FaHome /> Home
                </Link>
                <Link to="/about">
                    <FaInfoCircle /> About
                </Link>
                <Link to="/login">
                    <FaSignInAlt /> Login
                </Link>
                <Link to="/register" className="signup-btn">
                    <FaUserPlus /> Sign Up
                </Link>
            </div>
        </nav>
    );
}

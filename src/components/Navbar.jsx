import { NavLink, useNavigate } from "react-router-dom";
import { useEffect, useState } from "react";
import api from "../api";
import { getRole, isAuthenticated, logout } from "../auth";
import "./Navbar.css";

import {
    FaHome,
    FaUsers,
    FaCar,
    FaRoute,
    FaClipboardList,
    FaUser,
    FaPlusCircle,
    FaSignOutAlt,
    FaIdCard
} from "react-icons/fa";

export default function Navbar() {
    const navigate = useNavigate();
    const role = getRole();
    const [hasDriverProfile, setHasDriverProfile] = useState(false);

    useEffect(() => {
        if (role !== "DRIVER") return;

        api.get("/driver-profiles/me")
            .then(() => setHasDriverProfile(true))
            .catch(err => {
                if (err.response?.status === 404) {
                    setHasDriverProfile(false);
                } else if (err.response?.status === 403) {
                    logout();
                    navigate("/login");
                }
            });
    }, [role, navigate]);

    const handleLogout = () => {
        logout();
        navigate("/login");
    };

    if (!isAuthenticated()) return null;

    return (
        <nav className="navbar">
            <div className="navbar-left">
                <img
                    src="/Images/UrbanRideLogo.jpg"
                    alt="UrbanRide Logo"
                    className="navbar-logo-img"
                />
                <span className="navbar-logo-text">Urban Rides</span>
            </div>

            <div className="navbar-links">

                {/* ADMIN */}
                {role === "ADMIN" && (
                    <>
                        <NavLink to="/">
                            <FaHome /> Dashboard
                        </NavLink>
                        <NavLink to="/users">
                            <FaUsers /> Users
                        </NavLink>
                        <NavLink to="/driver-profiles">
                            <FaIdCard /> Drivers
                        </NavLink>
                        <NavLink to="/admin/rides">
                            <FaRoute /> Rides
                        </NavLink>
                        <NavLink to="/admin/bookings">
                            <FaClipboardList /> Bookings
                        </NavLink>
                    </>
                )}

                {/* DRIVER */}
                {role === "DRIVER" && (
                    <>
                        <NavLink to="/rides">
                            <FaCar /> My Rides
                        </NavLink>

                        {!hasDriverProfile && (
                            <NavLink to="/driver-profiles/create">
                                <FaPlusCircle /> Create Profile
                            </NavLink>
                        )}

                        {hasDriverProfile && (
                            <>
                                <NavLink to="/rides/create">
                                    <FaPlusCircle /> Create Ride
                                </NavLink>
                                <NavLink to="/driver-profiles/me">
                                    <FaUser /> My Profile
                                </NavLink>
                            </>
                        )}
                    </>
                )}

                {/* PASSENGER */}
                {role === "PASSENGER" && (
                    <>
                        <NavLink to="/rides">
                            <FaRoute /> Browse Rides
                        </NavLink>
                        <NavLink to="/book-ride">
                            <FaPlusCircle /> Book Ride
                        </NavLink>
                        <NavLink to="/passenger/bookings">
                            <FaClipboardList /> My Bookings
                        </NavLink>
                    </>
                )}

                <button className="btn-logout" onClick={handleLogout}>
                    <FaSignOutAlt /> Logout
                </button>
            </div>
        </nav>
    );
}

import { Navigate } from "react-router-dom";
import { isAuthenticated, getRole } from "../auth";

export default function ProtectedRoute({ children, allowedRoles }) {
    // Not logged in
    if (!isAuthenticated()) {
        return <Navigate to="/login" replace />;
    }

    const role = getRole();

    // Logged in but role not allowed
    if (allowedRoles && !allowedRoles.includes(role)) {
        return <h3>Access Denied</h3>;
    }

    return children;
}

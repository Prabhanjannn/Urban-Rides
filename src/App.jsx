// src/App.jsx
import { Routes, Route, useLocation } from "react-router-dom";
import Navbar from "./components/Navbar";
import GuestNavbar from "./pages/GuestNavbar";
import Footer from "./components/Footer";

import ProtectedRoute from "./components/ProtectedRoute";

// Pages
import Dashboard from "./pages/DashboardPage";
import UsersPage from "./pages/UsersPage";
import RidesPage from "./pages/RidesPage";
import BookingsPage from "./pages/BookingsPage";
import DriverProfilesPage from "./pages/DriverProfilesPage";
import CreateRidePage from "./pages/CreateRidePage";
import CreateDriverProfilePage from "./pages/CreateDriverProfilePage";
import LoginPage from "./pages/Login";
import RegisterPage from "./pages/Register";
import MyDriverProfilePage from "./pages/MyDriverProfilePage";
import BookRidePage from "./pages/BookRidePage";
import AdminRidesPage from "./pages/AdminRidesPage";
import AdminBookingsPage from "./pages/AdminBookingsPage";
import DriverRidePassengers from "./pages/DriverRidePassengers";
import Home from "./pages/Home";
import About from "./pages/About";
import ForgotPasswordPage from "./pages/ForgotPasswordPage";


// Auth helpers
import { isAuthenticated } from "./auth";

function App() {
  const location = useLocation();

  // Hide navbars for login/register pages
  const hideNavbar = ["/login", "/register"].includes(location.pathname);

  return (
    <div className="app-layout">
      {/* Navbar */}
      {!hideNavbar && (isAuthenticated() ? <Navbar /> : <GuestNavbar />)}

      {/* Routes */}
      <div className="app-content">
        <Routes>
          {/* PUBLIC */}
          <Route path="/" element={<Home />} />
          <Route path="/login" element={<LoginPage />} />
          <Route path="/register" element={<RegisterPage />} />
          <Route path="/about" element={<About />} />
          <Route path="/forgot-password" element={<ForgotPasswordPage />} /> 

          {/* ADMIN */}
          <Route
            path="/dashboard"
            element={
              <ProtectedRoute allowedRoles={["ADMIN"]}>
                <Dashboard />
              </ProtectedRoute>
            }
          />
          <Route
            path="/users"
            element={
              <ProtectedRoute allowedRoles={["ADMIN"]}>
                <UsersPage />
              </ProtectedRoute>
            }
          />
          <Route
            path="/driver-profiles"
            element={
              <ProtectedRoute allowedRoles={["ADMIN"]}>
                <DriverProfilesPage />
              </ProtectedRoute>
            }
          />
          <Route
            path="/driver-profiles/create"
            element={
              <ProtectedRoute allowedRoles={["ADMIN", "DRIVER"]}>
                <CreateDriverProfilePage />
              </ProtectedRoute>
            }
          />

          {/* DRIVER */}
          <Route
            path="/rides"
            element={
              <ProtectedRoute allowedRoles={["DRIVER", "PASSENGER"]}>
                <RidesPage />
              </ProtectedRoute>
            }
          />
          <Route
            path="/rides/create"
            element={
              <ProtectedRoute allowedRoles={["DRIVER"]}>
                <CreateRidePage />
              </ProtectedRoute>
            }
          />
          <Route
            path="/driver-profiles/me"
            element={
              <ProtectedRoute allowedRoles={["DRIVER"]}>
                <MyDriverProfilePage />
              </ProtectedRoute>
            }
          />

          {/* PASSENGER */}
          <Route
            path="/book-ride"
            element={
              <ProtectedRoute allowedRoles={["PASSENGER"]}>
                <BookRidePage />
              </ProtectedRoute>
            }
          />
          <Route
            path="/passenger/bookings"
            element={
              <ProtectedRoute allowedRoles={["PASSENGER"]}>
                <BookingsPage />
              </ProtectedRoute>
            }
          />

          {/* ADMIN */}
          <Route
            path="/admin/rides"
            element={
              <ProtectedRoute allowedRoles={["ADMIN"]}>
                <AdminRidesPage />
              </ProtectedRoute>
            }
          />
          <Route
            path="/admin/bookings"
            element={
              <ProtectedRoute allowedRoles={["ADMIN"]}>
                <AdminBookingsPage />
              </ProtectedRoute>
            }
          />

          

          {/* DRIVER RIDE PASSENGERS */}
          <Route
            path="/driver/rides/:rideId/passengers"
            element={<DriverRidePassengers />}
          />

          
        </Routes>
      </div>

      {/* Footer */}
      {!hideNavbar && <Footer />}
    </div>
  );
}

export default App;

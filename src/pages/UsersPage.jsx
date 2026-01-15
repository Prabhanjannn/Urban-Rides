import { useEffect, useState } from "react";
import api from "../api";
import "./css/UsersPage.css";

export default function UsersPage() {
    const [users, setUsers] = useState([]);
    const [editingUserId, setEditingUserId] = useState(null);

    const [form, setForm] = useState({
        name: "",
        email: "",
        password: "",
        role: "PASSENGER",
    });

    const fetchUsers = async () => {
        const res = await api.get("/users");
        setUsers(res.data);
    };

    useEffect(() => {
        fetchUsers();
    }, []);

    // CREATE or UPDATE
    const handleSubmit = async (e) => {
        e.preventDefault();

        try {
            if (editingUserId) {
                // UPDATE
                await api.put(`/users/${editingUserId}`, form);
            } else {
                // CREATE
                await api.post("/users", form);
            }

            fetchUsers();
            resetForm();
        } catch (err) {
            alert(err.response?.data?.message || "Operation failed");
        }
    };

    // DELETE
    const handleDelete = async (id) => {
        if (!window.confirm("Are you sure you want to delete this user?")) return;

        try {
            await api.delete(`/users/${id}`);
            fetchUsers();
        } catch {
            alert("Failed to delete user");
        }
    };

    // EDIT
    const handleEdit = (user) => {
        setEditingUserId(user.id);
        setForm({
            name: user.name,
            email: user.email,
            password: "",
            role: user.role,
        });
    };

    const resetForm = () => {
        setEditingUserId(null);
        setForm({
            name: "",
            email: "",
            password: "",
            role: "PASSENGER",
        });
    };

    return (
        <div className="users-page">
            <h2>{editingUserId ? "Update User" : "Create User"}</h2>

            <form className="user-form" onSubmit={handleSubmit}>
                <input
                    type="text"
                    placeholder="Name"
                    value={form.name}
                    onChange={(e) => setForm({ ...form, name: e.target.value })}
                    required
                />

                <input
                    type="email"
                    placeholder="Email"
                    value={form.email}
                    onChange={(e) => setForm({ ...form, email: e.target.value })}
                    required
                />

                <input
                    type="password"
                    placeholder={editingUserId ? "New password (optional)" : "Password"}
                    value={form.password}
                    onChange={(e) => setForm({ ...form, password: e.target.value })}
                />

                <select
                    value={form.role}
                    onChange={(e) => setForm({ ...form, role: e.target.value })}
                >
                    <option value="PASSENGER">Passenger</option>
                    <option value="DRIVER">Driver</option>
                    <option value="ADMIN">Admin</option>
                </select>

                <button type="submit">
                    {editingUserId ? "Update" : "Create"}
                </button>

                {editingUserId && (
                    <button
                        type="button"
                        className="cancel-btn"
                        onClick={resetForm}
                    >
                        Cancel
                    </button>
                )}
            </form>

            <h2>Users</h2>

            <table className="users-table">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Name</th>
                        <th>Email</th>
                        <th>Role</th>
                        <th>Actions</th>
                    </tr>
                </thead>

                <tbody>
                    {users.map((u) => (
                        <tr key={u.id}>
                            <td>{u.id}</td>
                            <td>{u.name}</td>
                            <td>{u.email}</td>
                            <td>{u.role}</td>
                            <td>
                                <button onClick={() => handleEdit(u)}>Edit</button>
                                <button
                                    className="danger"
                                    onClick={() => handleDelete(u.id)}
                                >
                                    Delete
                                </button>
                            </td>
                        </tr>
                    ))}
                </tbody>
            </table>
        </div>
    );
}

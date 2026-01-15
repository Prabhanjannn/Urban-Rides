import api from "./api";

const AUTH_KEY = "auth";

export const login = async (email, password) => {
  const response = await api.post("/auth/login", { email, password });

  // Store full auth object
  localStorage.setItem(AUTH_KEY, JSON.stringify(response.data));

  return response.data; // { token, role, userId, name }
};

export const logout = () => {
  localStorage.removeItem(AUTH_KEY);
};

export const getAuth = () => {
  const data = localStorage.getItem(AUTH_KEY);
  return data ? JSON.parse(data) : null;
};

export const getToken = () => {
  const auth = getAuth();
  return auth?.token || null;
};

export const getRole = () => {
  const auth = getAuth();
  return auth?.role || null;
};

export const isAuthenticated = () => {
  return !!getToken();
};

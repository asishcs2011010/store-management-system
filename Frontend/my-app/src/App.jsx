import { BrowserRouter, Routes, Route } from "react-router-dom";
import { useEffect, useState } from "react";

import { getCurrentUser } from "./auth";

import ProtectedRoute from "./components/ProtectedRoute";




import Navbar from "./components/NavBar";
import Login from "./pages/ Login";
import Register from "./pages/Register";
import Main from "./pages/Main";
import Items from "./pages/Items";
import About from "./pages/About";
import NotFound from "./pages/NotFound";

export default function App() {
  const [user, setUser] = useState(null);
  const [loading, setLoading] = useState(true);

  // Runs on page refresh
  useEffect(() => {
    if (localStorage.getItem("token")) {
      getCurrentUser()
        .then(setUser)
        .catch(() => {
          localStorage.removeItem("token");
          setUser(null);
        })
        .finally(() => setLoading(false));
    } else {
      setLoading(false);
    }
  }, []);

  if (loading) return null;

  return (
    <BrowserRouter>
      <Navbar user={user} setUser={setUser} />

          <Routes>
      <Route path="/login" element={<Login setUser={setUser} />} />
      <Route path="/register" element={<Register />} />

      <Route element={<ProtectedRoute />}>
        <Route path="/" element={<Main />} />
        <Route path="/items" element={<Items user={user} />} />

        <Route path="/about" element={<About />} />
      </Route>

        {/* 🔥 404 MUST BE LAST */}

        <Route path="*" element={<NotFound/>} />
      </Routes>
    </BrowserRouter>
  );
}


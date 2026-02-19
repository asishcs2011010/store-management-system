import { useState } from "react";
import { useNavigate } from "react-router-dom";
import { request } from "../api";
import { getCurrentUser } from "../auth";

export default function Login({ setUser }) {
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [error, setError] = useState("");
  const navigate = useNavigate();

  async function handleLogin(e) {
    e.preventDefault();
    setError("");

    try {
      const res = await request("/auth/login", {
        method: "POST",
        body: JSON.stringify({ email, password }),
      });

      localStorage.setItem("token", res.token);

      const user = await getCurrentUser();
      setUser(user);

      navigate("/");
    } catch {
      setError("Invalid email or password");
    }
  }

  return (
    <div style={styles.container}>
      <form onSubmit={handleLogin} style={styles.card}>
        <h2>Login</h2>

        {error && <p style={styles.error}>{error}</p>}

        <input
          type="email"
          placeholder="Email"
          required
          onChange={(e) => setEmail(e.target.value)}
        />

        <input
          type="password"
          placeholder="Password"
          required
          onChange={(e) => setPassword(e.target.value)}
        />

        <button type="submit">Login</button>
      </form>
    </div>
  );
}

const styles = {
  container: {
    minHeight: "80vh",
    display: "flex",
    alignItems: "center",
    justifyContent: "center",
  },
  card: {
    width: 320,
    padding: 25,
    display: "flex",
    flexDirection: "column",
    gap: 12,
    borderRadius: 8,
    background: "white",
    boxShadow: "0 10px 25px rgba(0,0,0,0.1)",
  },
  error: {
    color: "red",
    fontSize: 14,
  },
};

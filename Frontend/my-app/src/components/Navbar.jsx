import { Link, useNavigate } from "react-router-dom";

export default function Navbar({ user, setUser }) {
  const navigate = useNavigate();

  function handleLogout() {
    localStorage.removeItem("token");
    setUser(null);
    navigate("/login");
  }

  return (
    <nav style={styles.nav}>
      <h3 style={styles.logo}>StoreApp</h3>

      <div style={styles.links}>
        {!user && (
          <>
            <Link to="/login">Login</Link>
            <Link to="/register">Register</Link>
          </>
        )}

        {user && (
          <>
            <span style={styles.user}>Hi, {user.email}</span>
            <Link to="/">Main</Link>
            <Link to="/items">Items</Link>
            <Link to="/about">About</Link>
            <button onClick={handleLogout} style={styles.logout}>
              Logout
            </button>
          </>
        )}
      </div>
    </nav>
  );
}

const styles = {
  nav: {
    display: "flex",
    justifyContent: "space-between",
    alignItems: "center",
    padding: "12px 20px",
    background: "#0f172a",
    color: "white",
  },
  logo: {
    margin: 0,
  },
  links: {
    display: "flex",
    gap: 16,
    alignItems: "center",
  },
  user: {
    fontWeight: "bold",
    color: "#38bdf8",
  },
  logout: {
    background: "#dc2626",
    border: "none",
    color: "white",
    padding: "6px 12px",
    cursor: "pointer",
    borderRadius: 4,
  },
};

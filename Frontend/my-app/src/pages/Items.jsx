import { useEffect, useState } from "react";
import { request } from "../api";

export default function Items({ user }) {
  const [items, setItems] = useState([]);
  const [loading, setLoading] = useState(true);

  
  // add-item form state (ADMIN only)
  const [name, setName] = useState("");
  const [price, setPrice] = useState("");
  const [stockQuantity, setStockQuantity] = useState("");
  const [description, setDescription] = useState("");

  useEffect(() => {
    fetchItems();
  }, []);

  async function fetchItems() {
    try {
      const data = await request("/items");
      setItems(data);
    } catch {
      alert("Failed to fetch items");
    } finally {
      setLoading(false);
    }
  }

  async function handleAddItem(e) {
    e.preventDefault();

    const item = {
      name,
      price: Number(price),
      stockQuantity: Number(stockQuantity),
      description,
    };

    try {
      await request("/items", {
        method: "POST",
        body: JSON.stringify(item),
      });

      setName("");
      setPrice("");
      setStockQuantity("");
      setDescription("");

      fetchItems();
    } catch {
      alert("Failed to add item");
    }
  }

  if (loading) return <p style={{ padding: 20 }}>Loading items...</p>;

  console.log("USER FROM PROPS:", user);
  console.log("USER ROLE:", user?.role);

  const isAdmin = user?.role === "ROLE_ADMIN";

  return (
    <div style={styles.container}>
      <h2>Available Items</h2>

      {/* 🔐 ADMIN ONLY */}
      {isAdmin && (
        <form onSubmit={handleAddItem} style={styles.form}>
          <h3>Add Item (Admin)</h3>

          <input
            placeholder="Name"
            value={name}
            required
            onChange={(e) => setName(e.target.value)}
          />

          <input
            type="number"
            placeholder="Price"
            value={price}
            required
            onChange={(e) => setPrice(e.target.value)}
          />

          <input
            type="number"
            placeholder="Stock Quantity"
            value={stockQuantity}
            required
            onChange={(e) => setStockQuantity(e.target.value)}
          />

          <textarea
            placeholder="Description"
            value={description}
            onChange={(e) => setDescription(e.target.value)}
          />

          <button type="submit">Add Item</button>
        </form>
      )}

      {/* ITEM LIST – FOR ALL USERS */}
      <div style={styles.list}>
        {items.map((item) => (
          <div key={item.id} style={styles.card}>
            <h4>{item.name}</h4>
            <p>₹ {item.price}</p>
            <p>Stock: {item.stockQuantity}</p>
            <p>Rating: {item.rating ?? "N/A"}</p>
          </div>
        ))}
      </div>
    </div>
  );
}

const styles = {
  container: {
    padding: 20,
    maxWidth: 900,
    margin: "0 auto",
  },
  form: {
    display: "flex",
    flexDirection: "column",
    gap: 10,
    marginBottom: 30,
    padding: 20,
    borderRadius: 8,
    background: "#f1f5f9",
  },
  list: {
    display: "grid",
    gridTemplateColumns: "repeat(auto-fill, minmax(220px, 1fr))",
    gap: 16,
  },
  card: {
    padding: 16,
    borderRadius: 8,
    background: "white",
    boxShadow: "0 4px 10px rgba(0,0,0,0.08)",
  },
};

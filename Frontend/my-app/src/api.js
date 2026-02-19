const BASE_URL = "http://localhost:8080";

export async function request(endpoint, options = {}) {
  const token = localStorage.getItem("token");

  const response = await fetch(`${BASE_URL}${endpoint}`, {
    headers: {
      "Content-Type": "application/json",
      ...(token && { Authorization: `Bearer ${token}` }),
    },
    ...options,
  });

  if (!response.ok) {
    const text = await response.text();
    throw new Error(`${response.status} ${text}`);
  }

  // ✅ IMPORTANT FIX
  if (response.status === 204 || response.status === 201) {
    return null;
  }

  return response.json();
}

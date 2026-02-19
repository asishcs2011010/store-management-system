import { request } from "./api";

export function getItems() {
  return request("/items");
}

export function addItem(item) {
  return request("/items", {
    method: "POST",
    body: JSON.stringify(item),
  });
}

export function deleteItem(id) {
  return request(`/items/${id}`, {
    method: "DELETE",
  });
}

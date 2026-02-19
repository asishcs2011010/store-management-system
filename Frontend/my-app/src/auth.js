export function isLoggedIn() {
  return !!localStorage.getItem("token");
}

export function logout() {
  localStorage.removeItem("token");
}

import { request } from "./api";

export function getCurrentUser() {
  return request("/auth/me");
}
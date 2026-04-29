import type { AuthResponse } from "@/types/auth";

const AUTH_KEY = "bookstore-auth";

type StoredAuth = {
  token: string;
  user: AuthResponse;
};

export const authStorage = {
  get(): StoredAuth | null {
    const raw = localStorage.getItem(AUTH_KEY);
    if (!raw) {
      return null;
    }

    try {
      return JSON.parse(raw) as StoredAuth;
    } catch {
      return null;
    }
  },
  set(value: StoredAuth) {
    localStorage.setItem(AUTH_KEY, JSON.stringify(value));
  },
  clear() {
    localStorage.removeItem(AUTH_KEY);
  },
};


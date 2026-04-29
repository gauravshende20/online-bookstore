import { createAsyncThunk, createSlice } from "@reduxjs/toolkit";
import type { AuthResponse, LoginRequest, RegisterRequest } from "@/types/auth";
import { authApi } from "@/api/authApi";
import { authStorage } from "@/utils/storage";

type AuthState = {
  user: AuthResponse | null;
  token: string | null;
  loading: boolean;
  initialized: boolean;
  error: string | null;
};

const storedAuth = authStorage.get();

const initialState: AuthState = {
  user: storedAuth?.user ?? null,
  token: storedAuth?.token ?? null,
  loading: false,
  initialized: true,
  error: null,
};

export const login = createAsyncThunk("auth/login", async (payload: LoginRequest) => {
  return authApi.login(payload);
});

export const register = createAsyncThunk("auth/register", async (payload: RegisterRequest) => {
  return authApi.register(payload);
});

const authSlice = createSlice({
  name: "auth",
  initialState,
  reducers: {
    logout(state) {
      state.user = null;
      state.token = null;
      state.error = null;
      authStorage.clear();
    },
    hydrateFromStorage(state) {
      const auth = authStorage.get();
      state.user = auth?.user ?? null;
      state.token = auth?.token ?? null;
      state.initialized = true;
    },
  },
  extraReducers: (builder) => {
    builder
      .addCase(login.pending, (state) => {
        state.loading = true;
        state.error = null;
      })
      .addCase(login.fulfilled, (state, action) => {
        state.loading = false;
        state.user = action.payload;
        state.token = action.payload.accessToken;
        authStorage.set({ token: action.payload.accessToken, user: action.payload });
      })
      .addCase(login.rejected, (state, action) => {
        state.loading = false;
        state.error = action.error.message ?? "Unable to login";
      })
      .addCase(register.pending, (state) => {
        state.loading = true;
        state.error = null;
      })
      .addCase(register.fulfilled, (state, action) => {
        state.loading = false;
        state.user = action.payload;
        state.token = action.payload.accessToken;
        authStorage.set({ token: action.payload.accessToken, user: action.payload });
      })
      .addCase(register.rejected, (state, action) => {
        state.loading = false;
        state.error = action.error.message ?? "Unable to register";
      });
  },
});

export const { logout, hydrateFromStorage } = authSlice.actions;
export default authSlice.reducer;


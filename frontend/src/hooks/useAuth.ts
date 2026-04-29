import { useMemo } from "react";
import { useAppSelector } from "@/hooks/useAppSelector";

export const useAuth = () => {
  const auth = useAppSelector((state) => state.auth);

  return useMemo(
    () => ({
      ...auth,
      isAuthenticated: Boolean(auth.token),
    }),
    [auth],
  );
};


import { useAuthStore } from "@/store/auth.store"

export function useAuth() {
  const authStore = useAuthStore()

  return {
    user: authStore.user,
    accessToken: authStore.accessToken,
    refreshToken: authStore.refreshToken,
    isAuthenticated: authStore.isAuthenticated,
    isLoading: authStore.isLoading,
    login: authStore.login,
    register: authStore.register,
    logout: authStore.logout,
    fetchUser: authStore.fetchUser,
    setUser: authStore.setUser,
    setTokens: authStore.setTokens,
    setLoading: authStore.setLoading,
  }
}

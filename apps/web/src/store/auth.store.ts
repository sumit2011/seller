import { create } from 'zustand'
import { persist } from 'zustand/middleware'
import { AuthState, UserResponse } from '@/types/auth.types'
import { STORAGE_KEYS } from '@/utils/constants'
import { authService } from '@/services/auth.service'

interface AuthActions {
  setUser: (user: UserResponse) => void
  setTokens: (accessToken: string, refreshToken: string) => void
  login: (email: string, password: string) => Promise<void>
  register: (email: string, password: string, role: 'SELLER' | 'ADMIN') => Promise<void>
  logout: () => Promise<void>
  fetchUser: () => Promise<void>
  setLoading: (loading: boolean) => void
}

export const useAuthStore = create<AuthState & AuthActions>()(
  persist(
    (set, get) => ({
      user: null,
      accessToken: null,
      refreshToken: null,
      isAuthenticated: false,
      isLoading: false,

      setUser: (user) => set({ user, isAuthenticated: !!user }),

      setTokens: (accessToken, refreshToken) =>
        set({ accessToken, refreshToken }),

      login: async (email, password) => {
        set({ isLoading: true })
        try {
          const response = await authService.login({ email, password })
          const { accessToken, refreshToken, userId, email: userEmail, role } = response.data

          set({
            accessToken,
            refreshToken,
            user: {
              id: userId,
              email: userEmail,
              role,
              createdAt: '',
              updatedAt: '',
            },
            isAuthenticated: true,
            isLoading: false,
          })

          localStorage.setItem(STORAGE_KEYS.ACCESS_TOKEN, accessToken)
          localStorage.setItem(STORAGE_KEYS.REFRESH_TOKEN, refreshToken)
        } catch (error) {
          set({ isLoading: false })
          throw error
        }
      },

      register: async (email, password, role) => {
        set({ isLoading: true })
        try {
          const response = await authService.register({ email, password, role })
          set({
            user: response.data,
            isAuthenticated: true,
            isLoading: false,
          })
        } catch (error) {
          set({ isLoading: false })
          throw error
        }
      },

      logout: async () => {
        try {
          await authService.logout()
        } catch (error) {
          console.error('Logout error:', error)
        } finally {
          set({
            user: null,
            accessToken: null,
            refreshToken: null,
            isAuthenticated: false,
          })
          localStorage.removeItem(STORAGE_KEYS.ACCESS_TOKEN)
          localStorage.removeItem(STORAGE_KEYS.REFRESH_TOKEN)
        }
      },

      fetchUser: async () => {
        set({ isLoading: true })
        try {
          const response = await authService.getCurrentUser()
          set({
            user: response.data,
            isAuthenticated: true,
            isLoading: false,
          })
        } catch (error) {
          set({
            user: null,
            isAuthenticated: false,
            isLoading: false,
          })
          throw error
        }
      },

      setLoading: (loading) => set({ isLoading: loading }),
    }),
    {
      name: 'auth-storage',
      partialize: (state) => ({
        user: state.user,
        accessToken: state.accessToken,
        refreshToken: state.refreshToken,
        isAuthenticated: state.isAuthenticated,
      }),
    }
  )
)

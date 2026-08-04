import { create } from 'zustand'

interface UIState {
  isCartOpen: boolean
  isSidebarOpen: boolean
  theme: 'light' | 'dark'
}

interface UIActions {
  toggleCart: () => void
  openCart: () => void
  closeCart: () => void
  toggleSidebar: () => void
  openSidebar: () => void
  closeSidebar: () => void
  setTheme: (theme: 'light' | 'dark') => void
}

export const useUIStore = create<UIState & UIActions>((set) => ({
  isCartOpen: false,
  isSidebarOpen: false,
  theme: 'light',

  toggleCart: () => set((state) => ({ isCartOpen: !state.isCartOpen })),
  openCart: () => set({ isCartOpen: true }),
  closeCart: () => set({ isCartOpen: false }),

  toggleSidebar: () => set((state) => ({ isSidebarOpen: !state.isSidebarOpen })),
  openSidebar: () => set({ isSidebarOpen: true }),
  closeSidebar: () => set({ isSidebarOpen: false }),

  setTheme: (theme) => set({ theme }),
}))

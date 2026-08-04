import { create } from 'zustand'
import { persist } from 'zustand/middleware'

export interface CartItem {
  productId: string
  name: string
  price: number
  quantity: number
  imageUrl?: string
}

interface CartState {
  items: CartItem[]
  totalItems: number
  totalPrice: number
}

interface CartActions {
  addItem: (item: Omit<CartItem, 'quantity'>) => void
  removeItem: (productId: string) => void
  updateQuantity: (productId: string, quantity: number) => void
  clearCart: () => void
}

export const useCartStore = create<CartState & CartActions>()(
  persist(
    (set, get) => ({
      items: [],
      totalItems: 0,
      totalPrice: 0,

      addItem: (item) => {
        const items = get().items
        const existingItem = items.find((i) => i.productId === item.productId)

        let newItems: CartItem[]
        if (existingItem) {
          newItems = items.map((i) =>
            i.productId === item.productId
              ? { ...i, quantity: i.quantity + 1 }
              : i
          )
        } else {
          newItems = [...items, { ...item, quantity: 1 }]
        }

        const totalItems = newItems.reduce((sum, i) => sum + i.quantity, 0)
        const totalPrice = newItems.reduce(
          (sum, i) => sum + i.price * i.quantity,
          0
        )

        set({ items: newItems, totalItems, totalPrice })
      },

      removeItem: (productId) => {
        const items = get().items.filter((i) => i.productId !== productId)
        const totalItems = items.reduce((sum, i) => sum + i.quantity, 0)
        const totalPrice = items.reduce(
          (sum, i) => sum + i.price * i.quantity,
          0
        )

        set({ items, totalItems, totalPrice })
      },

      updateQuantity: (productId, quantity) => {
        if (quantity <= 0) {
          get().removeItem(productId)
          return
        }

        const items = get().items.map((i) =>
          i.productId === productId ? { ...i, quantity } : i
        )
        const totalItems = items.reduce((sum, i) => sum + i.quantity, 0)
        const totalPrice = items.reduce(
          (sum, i) => sum + i.price * i.quantity,
          0
        )

        set({ items, totalItems, totalPrice })
      },

      clearCart: () => {
        set({ items: [], totalItems: 0, totalPrice: 0 })
      },
    }),
    {
      name: 'cart-storage',
    }
  )
)

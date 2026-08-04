export interface Order {
  id: string
  orderNumber: string
  customerName: string
  customerEmail: string
  customerPhone: string
  shippingAddress: string
  totalAmount: number
  status: "NEW" | "CONFIRMED" | "PACKED" | "SHIPPED" | "DELIVERED" | "CANCELLED"
  storeId: string
  items: OrderItem[]
  createdAt: string
  updatedAt: string
}

export interface OrderItem {
  id: string
  productId: string
  productName: string
  quantity: number
  price: number
}

export interface CreateOrderRequest {
  customerName: string
  customerEmail: string
  customerPhone: string
  shippingAddress: string
  items: Array<{
    productId: string
    quantity: number
  }>
}

export interface UpdateOrderStatusRequest {
  status: "NEW" | "CONFIRMED" | "PACKED" | "SHIPPED" | "DELIVERED" | "CANCELLED"
}

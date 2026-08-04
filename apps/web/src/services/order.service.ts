import { api } from "./api"
import { API_ENDPOINTS } from "@/utils/constants"
import {
  ApiResponse,
  PageResponse,
} from "@/types/common.types"

export interface Order {
  id: string
  orderNumber: string
  customerName: string
  customerEmail: string
  customerPhone: string
  shippingAddress: string
  totalAmount: number
  status: string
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

export const orderService = {
  getOrders: async (params?: { page?: number; size?: number; status?: string }) => {
    const response = await api.get<ApiResponse<PageResponse<Order>>>(
      API_ENDPOINTS.ORDER.LIST,
      { params }
    )
    return response.data
  },

  getOrderById: async (id: string) => {
    const response = await api.get<ApiResponse<Order>>(
      API_ENDPOINTS.ORDER.GET_BY_ID(id)
    )
    return response.data
  },

  createOrder: async (data: CreateOrderRequest) => {
    const response = await api.post<ApiResponse<Order>>(
      API_ENDPOINTS.ORDER.CREATE,
      data
    )
    return response.data
  },

  updateOrderStatus: async (id: string, status: string) => {
    const response = await api.patch<ApiResponse<Order>>(
      API_ENDPOINTS.ORDER.UPDATE_STATUS(id),
      { status }
    )
    return response.data
  },
}

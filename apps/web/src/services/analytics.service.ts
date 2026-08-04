import { api } from "./api"
import { API_ENDPOINTS } from "@/utils/constants"
import {
  ApiResponse,
} from "@/types/common.types"

export interface DashboardStats {
  totalRevenue: number
  totalOrders: number
  totalProducts: number
  totalVisitors: number
  revenueChange: number
  ordersChange: number
  visitorsChange: number
}

export interface RevenueData {
  date: string
  revenue: number
}

export interface VisitorData {
  date: string
  visitors: number
}

export interface TopProduct {
  id: string
  name: string
  views: number
  orders: number
  revenue: number
}

export const analyticsService = {
  getDashboard: async () => {
    const response = await api.get<ApiResponse<DashboardStats>>(
      API_ENDPOINTS.ANALYTICS.DASHBOARD
    )
    return response.data
  },

  getRevenue: async (params?: { startDate?: string; endDate?: string }) => {
    const response = await api.get<ApiResponse<RevenueData[]>>(
      API_ENDPOINTS.ANALYTICS.REVENUE,
      { params }
    )
    return response.data
  },

  getVisitors: async (params?: { startDate?: string; endDate?: string }) => {
    const response = await api.get<ApiResponse<VisitorData[]>>(
      API_ENDPOINTS.ANALYTICS.VISITORS,
      { params }
    )
    return response.data
  },

  getTopProducts: async (params?: { limit?: number }) => {
    const response = await api.get<ApiResponse<TopProduct[]>>(
      API_ENDPOINTS.ANALYTICS.TOP_PRODUCTS,
      { params }
    )
    return response.data
  },
}

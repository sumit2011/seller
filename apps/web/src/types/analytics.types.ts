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

export interface AnalyticsFilter {
  startDate?: string
  endDate?: string
  storeId?: string
}

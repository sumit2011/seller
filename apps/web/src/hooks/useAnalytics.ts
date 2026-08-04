import { useQuery } from "@tanstack/react-query"
import { analyticsService } from "@/services/analytics.service"

export function useAnalytics() {
  const dashboardQuery = useQuery({
    queryKey: ["analytics", "dashboard"],
    queryFn: analyticsService.getDashboard,
  })

  const revenueQuery = useQuery({
    queryKey: ["analytics", "revenue"],
    queryFn: analyticsService.getRevenue,
  })

  const visitorsQuery = useQuery({
    queryKey: ["analytics", "visitors"],
    queryFn: analyticsService.getVisitors,
  })

  const topProductsQuery = useQuery({
    queryKey: ["analytics", "top-products"],
    queryFn: analyticsService.getTopProducts,
  })

  return {
    dashboard: dashboardQuery.data,
    revenue: revenueQuery.data,
    visitors: visitorsQuery.data,
    topProducts: topProductsQuery.data,
    isLoading: dashboardQuery.isLoading,
    error: dashboardQuery.error,
  }
}

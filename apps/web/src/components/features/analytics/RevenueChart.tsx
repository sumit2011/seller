"use client"

import { Card, CardContent, CardHeader, CardTitle } from "@/components/ui/card"

interface RevenueChartProps {
  data: Array<{
    date: string
    revenue: number
  }>
}

export function RevenueChart({ data }: RevenueChartProps) {
  const maxRevenue = Math.max(...data.map(d => d.revenue))
  const chartHeight = 200

  return (
    <Card>
      <CardHeader>
        <CardTitle>Revenue Over Time</CardTitle>
      </CardHeader>
      <CardContent>
        <div className="relative h-64">
          <div className="flex items-end justify-between h-48 gap-2">
            {data.map((item, index) => {
              const height = (item.revenue / maxRevenue) * chartHeight
              return (
                <div key={index} className="flex-1 flex flex-col items-center">
                  <div
                    className="w-full bg-indigo-600 rounded-t transition-all hover:bg-indigo-700"
                    style={{ height: `${height}px` }}
                  />
                  <p className="text-xs text-gray-600 mt-2">
                    {new Date(item.date).toLocaleDateString(undefined, { month: 'short', day: 'numeric' })}
                  </p>
                </div>
              )
            })}
          </div>
        </div>
      </CardContent>
    </Card>
  )
}

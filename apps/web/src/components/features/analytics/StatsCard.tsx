import { Card, CardContent } from "@/components/ui/card"

interface StatsCardProps {
  title: string
  value: string | number
  change?: string
  changeType?: "increase" | "decrease"
}

export function StatsCard({ title, value, change, changeType }: StatsCardProps) {
  return (
    <Card>
      <CardContent className="p-6">
        <div className="space-y-2">
          <p className="text-sm font-medium text-gray-600">{title}</p>
          <p className="text-3xl font-bold text-gray-900">{value}</p>
          {change && (
            <p className={`text-sm ${changeType === "increase" ? "text-green-600" : "text-red-600"}`}>
              {change}
            </p>
          )}
        </div>
      </CardContent>
    </Card>
  )
}

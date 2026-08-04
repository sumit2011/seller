interface OrderStatusBadgeProps {
  status: string
}

const statusColors: Record<string, string> = {
  NEW: "bg-blue-100 text-blue-800",
  CONFIRMED: "bg-green-100 text-green-800",
  PACKED: "bg-yellow-100 text-yellow-800",
  SHIPPED: "bg-purple-100 text-purple-800",
  DELIVERED: "bg-emerald-100 text-emerald-800",
  CANCELLED: "bg-red-100 text-red-800",
}

export function OrderStatusBadge({ status }: OrderStatusBadgeProps) {
  const colorClass = statusColors[status] || "bg-gray-100 text-gray-800"

  return (
    <span className={`px-2 py-1 rounded-full text-xs font-medium ${colorClass}`}>
      {status}
    </span>
  )
}

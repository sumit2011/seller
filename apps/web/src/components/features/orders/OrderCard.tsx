import { Card, CardContent, CardHeader, CardTitle } from "@/components/ui/card"
import { Button } from "@/components/ui/button"
import { OrderStatusBadge } from "./OrderStatusBadge"

interface OrderCardProps {
  id: string
  orderNumber: string
  customerName: string
  totalAmount: number
  status: string
  createdAt: string
  onView?: () => void
}

export function OrderCard({ id, orderNumber, customerName, totalAmount, status, createdAt, onView }: OrderCardProps) {
  return (
    <Card>
      <CardHeader>
        <div className="flex justify-between items-start">
          <CardTitle>Order #{orderNumber}</CardTitle>
          <OrderStatusBadge status={status} />
        </div>
      </CardHeader>
      <CardContent>
        <div className="space-y-2">
          <div className="flex justify-between">
            <span className="text-gray-600">Customer:</span>
            <span className="font-medium">{customerName}</span>
          </div>
          <div className="flex justify-between">
            <span className="text-gray-600">Total:</span>
            <span className="font-bold">${totalAmount.toFixed(2)}</span>
          </div>
          <div className="flex justify-between">
            <span className="text-gray-600">Date:</span>
            <span className="text-sm">{new Date(createdAt).toLocaleDateString()}</span>
          </div>
          {onView && (
            <Button variant="outline" className="w-full mt-4" onClick={onView}>
              View Details
            </Button>
          )}
        </div>
      </CardContent>
    </Card>
  )
}

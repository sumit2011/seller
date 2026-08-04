import { Card, CardContent, CardHeader, CardTitle } from "@/components/ui/card"

interface TopProductsTableProps {
  products: Array<{
    id: string
    name: string
    views: number
    orders: number
    revenue: number
  }>
}

export function TopProductsTable({ products }: TopProductsTableProps) {
  return (
    <Card>
      <CardHeader>
        <CardTitle>Top Products</CardTitle>
      </CardHeader>
      <CardContent>
        <div className="overflow-x-auto">
          <table className="w-full">
            <thead>
              <tr className="border-b">
                <th className="text-left py-3 px-4">Product</th>
                <th className="text-right py-3 px-4">Views</th>
                <th className="text-right py-3 px-4">Orders</th>
                <th className="text-right py-3 px-4">Revenue</th>
              </tr>
            </thead>
            <tbody>
              {products.map((product) => (
                <tr key={product.id} className="border-b">
                  <td className="py-3 px-4">{product.name}</td>
                  <td className="text-right py-3 px-4">{product.views}</td>
                  <td className="text-right py-3 px-4">{product.orders}</td>
                  <td className="text-right py-3 px-4 font-medium">
                    ${product.revenue.toFixed(2)}
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </CardContent>
    </Card>
  )
}

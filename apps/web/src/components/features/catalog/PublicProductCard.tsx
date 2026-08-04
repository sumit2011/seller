import { Card, CardContent, CardDescription, CardHeader, CardTitle } from "@/components/ui/card"
import { Button } from "@/components/ui/button"

interface PublicProductCardProps {
  id: string
  name: string
  description: string
  price: number
  imageUrl?: string
  onAddToCart?: () => void
}

export function PublicProductCard({ id, name, description, price, imageUrl, onAddToCart }: PublicProductCardProps) {
  return (
    <Card className="hover:shadow-lg transition">
      <CardHeader>
        {imageUrl && (
          <div className="w-full h-48 bg-gray-100 rounded-md mb-4 overflow-hidden">
            <img src={imageUrl} alt={name} className="w-full h-full object-cover" />
          </div>
        )}
        <CardTitle className="text-lg">{name}</CardTitle>
        <CardDescription className="line-clamp-2">{description}</CardDescription>
      </CardHeader>
      <CardContent>
        <div className="flex justify-between items-center">
          <span className="text-2xl font-bold text-indigo-600">${price.toFixed(2)}</span>
          {onAddToCart && (
            <Button size="sm" onClick={onAddToCart}>
              Add to Cart
            </Button>
          )}
        </div>
      </CardContent>
    </Card>
  )
}

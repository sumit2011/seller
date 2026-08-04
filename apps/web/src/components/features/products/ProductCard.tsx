import { Card, CardContent, CardDescription, CardHeader, CardTitle } from "@/components/ui/card"
import { Button } from "@/components/ui/button"

interface ProductCardProps {
  id: string
  name: string
  description: string
  price: number
  imageUrl?: string
  onEdit?: () => void
  onDelete?: () => void
}

export function ProductCard({ id, name, description, price, imageUrl, onEdit, onDelete }: ProductCardProps) {
  return (
    <Card>
      <CardHeader>
        {imageUrl && (
          <div className="w-full h-48 bg-gray-100 rounded-md mb-4 overflow-hidden">
            <img src={imageUrl} alt={name} className="w-full h-full object-cover" />
          </div>
        )}
        <CardTitle>{name}</CardTitle>
        <CardDescription>{description}</CardDescription>
      </CardHeader>
      <CardContent>
        <div className="flex justify-between items-center">
          <span className="text-2xl font-bold text-indigo-600">${price.toFixed(2)}</span>
          <div className="flex gap-2">
            {onEdit && (
              <Button variant="outline" size="sm" onClick={onEdit}>
                Edit
              </Button>
            )}
            {onDelete && (
              <Button variant="destructive" size="sm" onClick={onDelete}>
                Delete
              </Button>
            )}
          </div>
        </div>
      </CardContent>
    </Card>
  )
}

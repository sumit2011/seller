import { ProductCard } from "./ProductCard"

interface Product {
  id: string
  name: string
  description: string
  price: number
  imageUrl?: string
}

interface ProductListProps {
  products: Product[]
  onEdit?: (product: Product) => void
  onDelete?: (productId: string) => void
}

export function ProductList({ products, onEdit, onDelete }: ProductListProps) {
  if (products.length === 0) {
    return (
      <div className="text-center py-12">
        <p className="text-gray-500">No products found</p>
      </div>
    )
  }

  return (
    <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
      {products.map((product) => (
        <ProductCard
          key={product.id}
          {...product}
          onEdit={() => onEdit?.(product)}
          onDelete={() => onDelete?.(product.id)}
        />
      ))}
    </div>
  )
}

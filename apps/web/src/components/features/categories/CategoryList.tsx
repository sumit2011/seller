import { CategoryCard } from "./CategoryCard"

interface Category {
  id: string
  name: string
  description?: string
  productCount?: number
}

interface CategoryListProps {
  categories: Category[]
  onEdit?: (category: Category) => void
  onDelete?: (categoryId: string) => void
}

export function CategoryList({ categories, onEdit, onDelete }: CategoryListProps) {
  if (categories.length === 0) {
    return (
      <div className="text-center py-12">
        <p className="text-gray-500">No categories found</p>
      </div>
    )
  }

  return (
    <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
      {categories.map((category) => (
        <CategoryCard
          key={category.id}
          {...category}
          onEdit={() => onEdit?.(category)}
          onDelete={() => onDelete?.(category.id)}
        />
      ))}
    </div>
  )
}

export interface Product {
  id: string
  name: string
  description: string
  price: number
  sku: string
  categoryId: string
  storeId: string
  imageUrl?: string
  status: "ACTIVE" | "HIDDEN" | "OUT_OF_STOCK"
  createdAt: string
  updatedAt: string
}

export interface CreateProductRequest {
  name: string
  description: string
  price: number
  sku: string
  categoryId: string
}

export interface UpdateProductRequest {
  name?: string
  description?: string
  price?: number
  sku?: string
  categoryId?: string
  status?: "ACTIVE" | "HIDDEN" | "OUT_OF_STOCK"
}

export interface ProductFilter {
  categoryId?: string
  status?: string
  search?: string
  minPrice?: number
  maxPrice?: number
}

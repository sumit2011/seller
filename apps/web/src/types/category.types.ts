export interface Category {
  id: string
  name: string
  description?: string
  storeId: string
  productCount?: number
  createdAt: string
  updatedAt: string
}

export interface CreateCategoryRequest {
  name: string
  description?: string
}

export interface UpdateCategoryRequest {
  name?: string
  description?: string
}

import { api } from "./api"
import { API_ENDPOINTS } from "@/utils/constants"
import {
  ApiResponse,
  PageResponse,
} from "@/types/common.types"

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

export const categoryService = {
  getCategories: async (params?: { page?: number; size?: number }) => {
    const response = await api.get<ApiResponse<PageResponse<Category>>>(
      API_ENDPOINTS.CATEGORY.LIST,
      { params }
    )
    return response.data
  },

  getCategoryById: async (id: string) => {
    const response = await api.get<ApiResponse<Category>>(
      API_ENDPOINTS.CATEGORY.UPDATE(id)
    )
    return response.data
  },

  createCategory: async (data: CreateCategoryRequest) => {
    const response = await api.post<ApiResponse<Category>>(
      API_ENDPOINTS.CATEGORY.CREATE,
      data
    )
    return response.data
  },

  updateCategory: async (id: string, data: UpdateCategoryRequest) => {
    const response = await api.put<ApiResponse<Category>>(
      API_ENDPOINTS.CATEGORY.UPDATE(id),
      data
    )
    return response.data
  },

  deleteCategory: async (id: string) => {
    const response = await api.delete<ApiResponse<void>>(
      API_ENDPOINTS.CATEGORY.DELETE(id)
    )
    return response.data
  },
}

import { api } from "./api"
import { API_ENDPOINTS } from "@/utils/constants"
import {
  ApiResponse,
  PageResponse,
} from "@/types/common.types"

export interface Product {
  id: string
  name: string
  description: string
  price: number
  sku: string
  categoryId: string
  storeId: string
  imageUrl?: string
  status: string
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
  status?: string
}

export const productService = {
  getProducts: async (params?: { page?: number; size?: number; categoryId?: string }) => {
    const response = await api.get<ApiResponse<PageResponse<Product>>>(
      API_ENDPOINTS.PRODUCT.LIST,
      { params }
    )
    return response.data
  },

  getProductById: async (id: string) => {
    const response = await api.get<ApiResponse<Product>>(
      API_ENDPOINTS.PRODUCT.GET_BY_ID(id)
    )
    return response.data
  },

  createProduct: async (data: CreateProductRequest) => {
    const response = await api.post<ApiResponse<Product>>(
      API_ENDPOINTS.PRODUCT.CREATE,
      data
    )
    return response.data
  },

  updateProduct: async (id: string, data: UpdateProductRequest) => {
    const response = await api.put<ApiResponse<Product>>(
      API_ENDPOINTS.PRODUCT.UPDATE(id),
      data
    )
    return response.data
  },

  deleteProduct: async (id: string) => {
    const response = await api.delete<ApiResponse<void>>(
      API_ENDPOINTS.PRODUCT.DELETE(id)
    )
    return response.data
  },

  searchProducts: async (query: string) => {
    const response = await api.get<ApiResponse<PageResponse<Product>>>(
      API_ENDPOINTS.PRODUCT.SEARCH,
      { params: { query } }
    )
    return response.data
  },
}

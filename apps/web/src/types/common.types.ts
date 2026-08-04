/**
 * Common API response wrapper
 */
export interface ApiResponse<T> {
  success: boolean
  data: T
  message?: string
  timestamp: string
}

/**
 * Error response
 */
export interface ErrorResponse {
  success: false
  error: {
    code: string
    message: string
    details?: ValidationError[]
    path?: string
  }
  timestamp: string
}

/**
 * Validation error detail
 */
export interface ValidationError {
  field: string
  message: string
  rejectedValue?: unknown
}

/**
 * Paginated response
 */
export interface PageResponse<T> {
  content: T[]
  pageNumber: number
  pageSize: number
  totalElements: number
  totalPages: number
  first: boolean
  last: boolean
  empty: boolean
}

/**
 * Pagination parameters
 */
export interface PaginationParams {
  page?: number
  size?: number
  sort?: string
  direction?: 'ASC' | 'DESC'
}

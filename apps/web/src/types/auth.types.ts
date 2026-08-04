/**
 * User role
 */
export type Role = 'SELLER' | 'ADMIN'

/**
 * Register request
 */
export interface RegisterRequest {
  email: string
  password: string
  role: Role
}

/**
 * Login request
 */
export interface LoginRequest {
  email: string
  password: string
}

/**
 * Auth response
 */
export interface AuthResponse {
  accessToken: string
  refreshToken: string
  tokenType: string
  userId: string
  email: string
  role: Role
}

/**
 * Refresh token request
 */
export interface RefreshTokenRequest {
  refreshToken: string
}

/**
 * User response
 */
export interface UserResponse {
  id: string
  email: string
  role: Role
  createdAt: string
  updatedAt: string
}

/**
 * Auth state
 */
export interface AuthState {
  user: UserResponse | null
  accessToken: string | null
  refreshToken: string | null
  isAuthenticated: boolean
  isLoading: boolean
}

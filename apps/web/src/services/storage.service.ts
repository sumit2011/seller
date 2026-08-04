import { api } from "./api"
import { API_ENDPOINTS } from "@/utils/constants"
import {
  ApiResponse,
} from "@/types/common.types"

export interface UploadResponse {
  id: string
  url: string
  filename: string
  size: number
  contentType: string
}

export const storageService = {
  uploadFile: async (file: File) => {
    const formData = new FormData()
    formData.append("file", file)

    const response = await api.post<ApiResponse<UploadResponse>>(
      API_ENDPOINTS.STORAGE.UPLOAD,
      formData,
      {
        headers: {
          "Content-Type": "multipart/form-data",
        },
      }
    )
    return response.data
  },

  deleteFile: async (id: string) => {
    const response = await api.delete<ApiResponse<void>>(
      API_ENDPOINTS.STORAGE.DELETE(id)
    )
    return response.data
  },
}

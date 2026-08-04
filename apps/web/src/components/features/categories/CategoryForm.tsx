"use client"

import { useState } from "react"
import { Button } from "@/components/ui/button"
import { Input } from "@/components/ui/input"
import { Label } from "@/components/ui/label"

interface CategoryFormProps {
  onSubmit: (data: CategoryFormData) => void
  initialData?: CategoryFormData
  isLoading?: boolean
}

export interface CategoryFormData {
  name: string
  description?: string
}

export function CategoryForm({ onSubmit, initialData, isLoading }: CategoryFormProps) {
  const [formData, setFormData] = useState<CategoryFormData>(
    initialData || {
      name: "",
      description: "",
    }
  )

  const handleSubmit = (e: React.FormEvent) => {
    e.preventDefault()
    onSubmit(formData)
  }

  return (
    <form onSubmit={handleSubmit} className="space-y-6">
      <div>
        <Label htmlFor="name">Category Name</Label>
        <Input
          id="name"
          value={formData.name}
          onChange={(e) => setFormData({ ...formData, name: e.target.value })}
          required
        />
      </div>

      <div>
        <Label htmlFor="description">Description</Label>
        <textarea
          id="description"
          className="w-full px-3 py-2 border rounded-md"
          rows={4}
          value={formData.description}
          onChange={(e) => setFormData({ ...formData, description: e.target.value })}
        />
      </div>

      <Button type="submit" disabled={isLoading} className="w-full">
        {isLoading ? "Saving..." : initialData ? "Update Category" : "Create Category"}
      </Button>
    </form>
  )
}

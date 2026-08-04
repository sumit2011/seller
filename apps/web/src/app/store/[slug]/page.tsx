"use client"

export default function PublicStorePage({ params }: { params: { slug: string } }) {
  return (
    <div className="min-h-screen bg-gray-50">
      <nav className="bg-white shadow-sm border-b">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          <div className="flex justify-between h-16">
            <div className="flex items-center">
              <a href="/" className="text-xl font-bold text-indigo-600">
                {params.slug}
              </a>
            </div>
            <div className="flex items-center gap-4">
              <a href="/(auth)/login" className="text-gray-600 hover:text-gray-900">
                Login
              </a>
            </div>
          </div>
        </div>
      </nav>

      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-12">
        <div className="mb-8">
          <h1 className="text-3xl font-bold text-gray-900">
            {params.slug}'s Catalog
          </h1>
          <p className="text-gray-600 mt-2">
            Browse our amazing products
          </p>
        </div>

        <div className="bg-white rounded-lg shadow-sm border p-6">
          <p className="text-gray-500">Products will be displayed here</p>
        </div>
      </div>
    </div>
  )
}

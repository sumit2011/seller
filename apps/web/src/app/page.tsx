import Link from 'next/link'
import { Button } from '@/components/ui/button'
import { Card, CardContent, CardDescription, CardHeader, CardTitle } from '@/components/ui/card'

export default function Home() {
  return (
    <div className="min-h-screen flex items-center justify-center bg-gradient-to-br from-blue-50 to-indigo-100 dark:from-gray-900 dark:to-gray-800">
      <div className="container mx-auto px-4 py-16">
        <div className="max-w-4xl mx-auto text-center space-y-8">
          <h1 className="text-5xl font-bold tracking-tight text-gray-900 dark:text-white sm:text-6xl">
            Product Catalogue Platform
          </h1>
          <p className="text-xl text-gray-600 dark:text-gray-300">
            Create and share your digital product catalogue with customers in minutes
          </p>
          
          <div className="grid md:grid-cols-2 gap-6 mt-12">
            <Card>
              <CardHeader>
                <CardTitle>I'm a Seller</CardTitle>
                <CardDescription>
                  Manage your products, track orders, and grow your business
                </CardDescription>
              </CardHeader>
              <CardContent>
                <div className="space-y-4">
                  <Link href="/auth/login">
                    <Button className="w-full" size="lg">
                      Login to Dashboard
                    </Button>
                  </Link>
                  <Link href="/auth/register">
                    <Button className="w-full" variant="outline" size="lg">
                      Create Account
                    </Button>
                  </Link>
                </div>
              </CardContent>
            </Card>

            <Card>
              <CardHeader>
                <CardTitle>I'm a Customer</CardTitle>
                <CardDescription>
                  Browse products, add to cart, and place orders
                </CardDescription>
              </CardHeader>
              <CardContent>
                <div className="space-y-4">
                  <div className="text-sm text-gray-600 dark:text-gray-400">
                    Enter a store URL to browse their catalogue
                  </div>
                  <div className="flex gap-2">
                    <input
                      type="text"
                      placeholder="store-name"
                      className="flex-1 px-4 py-2 border rounded-md dark:bg-gray-800 dark:border-gray-700"
                    />
                    <Button variant="outline">Go</Button>
                  </div>
                </div>
              </CardContent>
            </Card>
          </div>

          <div className="mt-16 grid md:grid-cols-3 gap-8 text-left">
            <div className="space-y-2">
              <h3 className="font-semibold text-lg">Easy Setup</h3>
              <p className="text-gray-600 dark:text-gray-400">
                Create your store in minutes with our intuitive interface
              </p>
            </div>
            <div className="space-y-2">
              <h3 className="font-semibold text-lg">Share Anywhere</h3>
              <p className="text-gray-600 dark:text-gray-400">
                Share your catalogue via a simple URL with anyone
              </p>
            </div>
            <div className="space-y-2">
              <h3 className="font-semibold text-lg">Track Orders</h3>
              <p className="text-gray-600 dark:text-gray-400">
                Receive orders instantly and manage them efficiently
              </p>
            </div>
          </div>
        </div>
      </div>
    </div>
  )
}

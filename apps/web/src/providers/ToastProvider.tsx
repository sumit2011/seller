'use client'

import * as React from 'react'
import { Toaster as SonnerToaster } from 'sonner'

export function ToastProvider() {
  return (
    <SonnerToaster
      position="top-right"
      richColors
      closeButton
      expand={false}
    />
  )
}

const API_BASE_URL = import.meta.env.VITE_API_BASE_URL ?? 'http://localhost:8080'

// 백엔드 com.mytoon.backend.webtoon.controller.dto.PurchaseHistoryResponse 와 동일한 형태.
export interface PurchaseHistoryResponse {
  webtoonId: number
  webtoonTitle: string
  episodeId: number
  episodeNumber: number
  episodeTitle: string
  purchasedAt: string
  currentlyPublic: boolean
}

export async function fetchPurchaseHistory(accessToken: string): Promise<PurchaseHistoryResponse[]> {
  const response = await fetch(`${API_BASE_URL}/api/me/purchases`, {
    headers: { Authorization: `Bearer ${accessToken}` },
  })

  if (!response.ok) {
    throw new Error(`구매 내역을 불러오지 못했습니다 (status: ${response.status})`)
  }

  return response.json()
}

const API_BASE_URL = import.meta.env.VITE_API_BASE_URL ?? 'http://localhost:8080'

// 백엔드 com.mytoon.backend.user.controller.dto.InkBalanceResponse 와 동일한 형태.
export interface InkBalanceResponse {
  inkBalance: number
}

export async function fetchInkBalance(accessToken: string): Promise<InkBalanceResponse> {
  const response = await fetch(`${API_BASE_URL}/api/me/ink`, {
    headers: { Authorization: `Bearer ${accessToken}` },
  })

  if (!response.ok) {
    throw new Error(`잉크 잔액을 불러오지 못했습니다 (status: ${response.status})`)
  }

  return response.json()
}

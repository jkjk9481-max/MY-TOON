const API_BASE_URL = import.meta.env.VITE_API_BASE_URL ?? 'http://localhost:8080'

// 백엔드 com.mytoon.backend.webtoon.controller.dto.EpisodeAccessResponse 와 동일한 형태.
export interface EpisodeAccessResponse {
  id: number
  episodeNumber: number
  title: string
  accessible: boolean
  reason: 'LOGIN_REQUIRED' | 'INK_REQUIRED' | null
  // 무료 전환(예약 공개) 하루 전이면 true. PREVIEW 회차에서만 의미가 있다.
  releasingTomorrow: boolean
}

export function accessReasonLabel(reason: EpisodeAccessResponse['reason']): string {
  return reason === 'INK_REQUIRED' ? '미리보기 (잉크 필요)' : '로그인 필요'
}

export async function fetchEpisodes(
  webtoonId: number,
  accessToken?: string,
): Promise<EpisodeAccessResponse[]> {
  const response = await fetch(`${API_BASE_URL}/api/webtoons/${webtoonId}/episodes`, {
    headers: accessToken ? { Authorization: `Bearer ${accessToken}` } : undefined,
  })

  if (!response.ok) {
    throw new Error(`회차 목록을 불러오지 못했습니다 (status: ${response.status})`)
  }

  return response.json()
}

// 백엔드 EpisodeController.purchase()의 응답과 동일한 형태.
export interface EpisodePurchaseResponse {
  inkBalance: number
}

// status를 그대로 들고 있어서, 호출하는 쪽이 409(잉크 부족)인지 구분해서 다른 안내를 보여줄 수 있다.
export class PurchaseError extends Error {
  status: number

  constructor(status: number) {
    super(`구매에 실패했습니다 (status: ${status})`)
    this.status = status
  }
}

export async function purchaseEpisode(
  webtoonId: number,
  episodeId: number,
  accessToken: string,
): Promise<EpisodePurchaseResponse> {
  const response = await fetch(
    `${API_BASE_URL}/api/webtoons/${webtoonId}/episodes/${episodeId}/purchase`,
    {
      method: 'POST',
      headers: { Authorization: `Bearer ${accessToken}` },
    },
  )

  if (!response.ok) {
    throw new PurchaseError(response.status)
  }

  return response.json()
}

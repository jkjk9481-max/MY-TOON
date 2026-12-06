import { useEffect, useState } from 'react'
import { useAuth } from '../auth/AuthContext'
import { fetchEpisodes, type EpisodeAccessResponse } from '../api/episodes'

export type EpisodesState =
  | { status: 'loading' }
  | { status: 'error'; message: string }
  | { status: 'success'; episodes: EpisodeAccessResponse[] }

// 세 화면(메인/작품 상세/뷰어)이 전부 같은 회차 목록+접근 가능 여부를 써서 훅으로 공용화했다.
// reloadToken이 바뀌면 캐시 없이 다시 불러온다 (구매 성공 후 accessible 값을 최신화할 때 씀).
export function useEpisodes(webtoonId: number): [EpisodesState, () => void] {
  const { auth } = useAuth()
  const [state, setState] = useState<EpisodesState>({ status: 'loading' })
  const [reloadToken, setReloadToken] = useState(0)

  useEffect(() => {
    let cancelled = false
    setState({ status: 'loading' })

    fetchEpisodes(webtoonId, auth?.accessToken)
      .then((episodes) => {
        if (!cancelled) {
          setState({ status: 'success', episodes })
        }
      })
      .catch((error: unknown) => {
        if (!cancelled) {
          setState({
            status: 'error',
            message: error instanceof Error ? error.message : '알 수 없는 오류가 발생했습니다.',
          })
        }
      })

    return () => {
      cancelled = true
    }
  }, [webtoonId, auth?.accessToken, reloadToken])

  function refetch() {
    setReloadToken((token) => token + 1)
  }

  return [state, refetch]
}

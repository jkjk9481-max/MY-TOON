import { useEffect, useState } from 'react'
import { Link } from 'react-router-dom'
import { useAuth } from '../auth/AuthContext'
import { fetchPurchaseHistory, type PurchaseHistoryResponse } from '../api/purchases'
import './MyPage.css'

type PurchasesState =
  | { status: 'loading' }
  | { status: 'error'; message: string }
  | { status: 'success'; purchases: PurchaseHistoryResponse[] }

function formatDate(iso: string): string {
  const date = new Date(iso)
  return `${date.getFullYear()}.${date.getMonth() + 1}.${date.getDate()}`
}

export default function MyPage() {
  const { auth } = useAuth()
  const [state, setState] = useState<PurchasesState>({ status: 'loading' })

  useEffect(() => {
    if (!auth) {
      return
    }

    let cancelled = false
    setState({ status: 'loading' })

    fetchPurchaseHistory(auth.accessToken)
      .then((purchases) => {
        if (!cancelled) {
          setState({ status: 'success', purchases })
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
  }, [auth])

  if (!auth) {
    return (
      <div className="my-page page-container">
        <p>마이페이지는 로그인 후 볼 수 있어요. 오른쪽 위 로그인 버튼을 눌러주세요.</p>
      </div>
    )
  }

  return (
    <div className="my-page page-container">
      <h1 className="my-page__title">마이페이지</h1>

      <section className="my-page__section">
        <h2 className="my-page__section-title">구매 내역</h2>

        {state.status === 'loading' && <p>불러오는 중...</p>}
        {state.status === 'error' && <p>{state.message}</p>}

        {state.status === 'success' && state.purchases.length === 0 && (
          <div className="my-page__empty">
            <p className="my-page__empty-emoji">🛒</p>
            <p>아직 구매한 회차가 없어요.</p>
          </div>
        )}

        {state.status === 'success' && state.purchases.length > 0 && (
          <ul className="my-page__purchase-list">
            {state.purchases.map((purchase) => (
              <li key={purchase.episodeId} className="my-page__purchase-item">
                <Link
                  to={`/webtoons/${purchase.webtoonId}/episodes/${purchase.episodeNumber}`}
                  className="my-page__purchase-link"
                >
                  <div className="my-page__purchase-info">
                    <span className="my-page__purchase-webtoon">{purchase.webtoonTitle}</span>
                    <span className="my-page__purchase-episode">{purchase.episodeTitle}</span>
                  </div>
                  <div className="my-page__purchase-meta">
                    {purchase.currentlyPublic && (
                      <span className="my-page__purchase-badge">무료 공개됨</span>
                    )}
                    <span className="my-page__purchase-date">{formatDate(purchase.purchasedAt)}</span>
                  </div>
                </Link>
              </li>
            ))}
          </ul>
        )}
      </section>
    </div>
  )
}

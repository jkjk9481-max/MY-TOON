import { createContext, useContext, useEffect, useState, type ReactNode } from 'react'
import { useAuth } from '../auth/AuthContext'
import { fetchInkBalance } from '../api/me'

interface InkContextValue {
  inkBalance: number | null
  refresh: () => Promise<void>
}

const InkContext = createContext<InkContextValue | null>(null)

// 로그인 여부와 무관하게 "지금 잉크가 몇 개인지"만 담당. AuthContext(로그인 정보)와 책임을 분리한다.
export function InkProvider({ children }: { children: ReactNode }) {
  const { auth } = useAuth()
  const [inkBalance, setInkBalance] = useState<number | null>(null)

  async function refresh() {
    if (!auth) {
      setInkBalance(null)
      return
    }
    try {
      const { inkBalance: balance } = await fetchInkBalance(auth.accessToken)
      setInkBalance(balance)
    } catch {
      // 네트워크 오류 등으로 잔액을 못 가져와도 화면이 깨지면 안 되니, Header에는 '-'로 표시되게 둔다.
      setInkBalance(null)
    }
  }

  // 로그인/로그아웃될 때마다(= accessToken이 바뀔 때마다) 잔액을 다시 불러오거나 비운다.
  useEffect(() => {
    void refresh()
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [auth?.accessToken])

  return <InkContext.Provider value={{ inkBalance, refresh }}>{children}</InkContext.Provider>
}

export function useInk(): InkContextValue {
  const context = useContext(InkContext)
  if (!context) {
    throw new Error('useInk는 InkProvider 안에서만 쓸 수 있습니다.')
  }
  return context
}

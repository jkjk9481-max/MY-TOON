import { useEffect, useState } from 'react'
import { Link } from 'react-router-dom'
import { useAuth } from '../auth/AuthContext'
import { useInk } from '../ink/InkContext'
import './Header.css'

const SCROLL_THRESHOLD_PX = 24

function showRechargeInfo() {
  // 실제 결제는 아직 없어서, 지금은 미션 설명만 띄운다. (나중에 전용 화면으로 교체 예정)
  window.alert(
    '잉크는 아직 결제로 충전할 수 없어요.\n\n' +
      '그날 안 읽은 회차를 끝까지 읽으면 일일 미션 완료! 3일 연속 성공하면 잉크 2개를 받아요. (한 달에 한 번만)',
  )
}

export default function Header() {
  const { auth, loginMock, logout } = useAuth()
  const { inkBalance } = useInk()
  const [showLoginOptions, setShowLoginOptions] = useState(false)
  const [showUserMenu, setShowUserMenu] = useState(false)
  const [isScrolled, setIsScrolled] = useState(false)

  // 히어로 배너 위에서는 투명하게 떠 있다가, 스크롤하면 기존 반투명+블러 스타일로 전환된다.
  useEffect(() => {
    function handleScroll() {
      setIsScrolled(window.scrollY > SCROLL_THRESHOLD_PX)
    }
    handleScroll()
    window.addEventListener('scroll', handleScroll, { passive: true })
    return () => window.removeEventListener('scroll', handleScroll)
  }, [])

  return (
    <header className={`header ${isScrolled ? 'header--scrolled' : ''}`}>
      <div className="header__inner page-container">
        <Link to="/" className="header__logo">
          MY-TOON
        </Link>

        <nav className="header__nav">
          <Link to="/" className="header__nav-link">
            홈
          </Link>
          <a href="#explore" className="header__nav-link">
            작품 탐색
          </a>
        </nav>

        <div className="header__actions">
          {/* 검색 API가 아직 없어서 자리만 잡아둔 비활성 버튼 */}
          <button
            type="button"
            className="header__icon-button"
            disabled
            title="검색 기능은 준비 중입니다"
            aria-label="검색 (준비 중)"
          >
            🔍
          </button>

          {auth ? (
            <div className="header__user">
              <span className="header__ink">잉크 {inkBalance ?? '-'}개</span>
              <button type="button" className="header__recharge-button" onClick={showRechargeInfo}>
                충전하기
              </button>
              <div className="header__user-dropdown">
                <button
                  type="button"
                  className="header__nickname-button"
                  onClick={() => setShowUserMenu((v) => !v)}
                >
                  {auth.nickname}님
                </button>
                {showUserMenu && (
                  <div className="header__user-options">
                    <Link to="/my" onClick={() => setShowUserMenu(false)}>
                      마이페이지
                    </Link>
                    <button
                      type="button"
                      onClick={() => {
                        setShowUserMenu(false)
                        void logout()
                      }}
                    >
                      로그아웃
                    </button>
                  </div>
                )}
              </div>
            </div>
          ) : (
            <div className="header__login-dropdown">
              <button
                type="button"
                className="header__login-button"
                onClick={() => setShowLoginOptions((v) => !v)}
              >
                로그인
              </button>
              {showLoginOptions && (
                <div className="header__login-options">
                  <button
                    type="button"
                    onClick={() => {
                      loginMock('google')
                      setShowLoginOptions(false)
                    }}
                  >
                    Google로 로그인 (mock)
                  </button>
                  <button
                    type="button"
                    onClick={() => {
                      loginMock('kakao')
                      setShowLoginOptions(false)
                    }}
                  >
                    Kakao로 로그인 (mock)
                  </button>
                </div>
              )}
            </div>
          )}
        </div>
      </div>
    </header>
  )
}

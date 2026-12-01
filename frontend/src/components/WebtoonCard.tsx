import { Link } from 'react-router-dom'
import './WebtoonCard.css'

export default function WebtoonCard({
  id,
  title,
  authorName,
  coverGradient,
  posterImageUrl,
  comingSoon,
}: {
  id: number
  title: string
  authorName: string
  coverGradient: string
  posterImageUrl?: string
  comingSoon?: boolean
}) {
  const content = (
    <>
      <div className="webtoon-card__cover" style={{ backgroundImage: coverGradient }}>
        {posterImageUrl && <img className="webtoon-card__poster" src={posterImageUrl} alt={title} />}
        {comingSoon && <span className="webtoon-card__badge">준비중</span>}
      </div>
      <p className="webtoon-card__title">{title}</p>
      <p className="webtoon-card__author">{authorName}</p>
    </>
  )

  // 아직 회차가 없는 작품은 상세 페이지로 들어가도 볼 게 없어서 링크를 비활성화한다.
  if (comingSoon) {
    return <div className="webtoon-card webtoon-card--disabled">{content}</div>
  }

  return (
    <Link to={`/webtoons/${id}`} className="webtoon-card">
      {content}
    </Link>
  )
}

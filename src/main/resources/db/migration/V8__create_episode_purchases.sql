-- V8__create_episode_purchases.sql
-- 독자가 잉크로 구매한 PREVIEW 회차 기록 (평생 1번만 구매, 재구매 없음)

CREATE TABLE episode_purchases (
    id            BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    user_id       BIGINT NOT NULL,
    episode_id    BIGINT NOT NULL,
    purchased_at  TIMESTAMPTZ NOT NULL DEFAULT now(),
    CONSTRAINT fk_episode_purchases_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE,
    CONSTRAINT fk_episode_purchases_episode FOREIGN KEY (episode_id) REFERENCES episodes (id) ON DELETE CASCADE,
    CONSTRAINT uq_episode_purchases_user_episode UNIQUE (user_id, episode_id)
);

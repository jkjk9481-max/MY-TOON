-- V7__add_ink_and_mission.sql
-- 잉크 잔액 + 연속 완독 미션(일일 1회, 3일 연속 시 매달 1회 보상) + 완독 이력

ALTER TABLE users
    ADD COLUMN ink_balance INT NOT NULL DEFAULT 0,
    ADD COLUMN mission_streak_days INT NOT NULL DEFAULT 0,
    ADD COLUMN last_mission_date DATE,
    ADD COLUMN last_claimed_month VARCHAR(7);

CREATE TABLE episode_read_history (
    id         BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    user_id    BIGINT NOT NULL,
    episode_id BIGINT NOT NULL,
    read_at    TIMESTAMPTZ NOT NULL DEFAULT now(),
    CONSTRAINT fk_episode_read_history_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE,
    CONSTRAINT fk_episode_read_history_episode FOREIGN KEY (episode_id) REFERENCES episodes (id) ON DELETE CASCADE,
    CONSTRAINT uq_episode_read_history_user_episode UNIQUE (user_id, episode_id)
);

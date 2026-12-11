-- V10__create_characters_and_discoveries.sql
-- 세계관 도감: 인물(characters) + 독자별 수집 기록(character_discoveries)

CREATE TABLE characters (
    id                 BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    webtoon_id         BIGINT NOT NULL,
    name               VARCHAR(50) NOT NULL,
    description        TEXT NOT NULL,
    feature            TEXT NOT NULL,
    first_episode_id   BIGINT NOT NULL,
    created_at         TIMESTAMPTZ NOT NULL DEFAULT now(),
    CONSTRAINT fk_characters_webtoon FOREIGN KEY (webtoon_id) REFERENCES webtoons (id) ON DELETE RESTRICT,
    CONSTRAINT fk_characters_first_episode FOREIGN KEY (first_episode_id) REFERENCES episodes (id) ON DELETE RESTRICT
);

CREATE TABLE character_discoveries (
    id              BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    user_id         BIGINT NOT NULL,
    character_id    BIGINT NOT NULL,
    discovered_at   TIMESTAMPTZ NOT NULL DEFAULT now(),
    CONSTRAINT fk_character_discoveries_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE,
    CONSTRAINT fk_character_discoveries_character FOREIGN KEY (character_id) REFERENCES characters (id) ON DELETE CASCADE,
    CONSTRAINT uq_character_discoveries_user_character UNIQUE (user_id, character_id)
);

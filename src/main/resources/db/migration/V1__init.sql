CREATE TABLE deck (
                      id          BIGSERIAL PRIMARY KEY,
                      name        VARCHAR(100) NOT NULL,
                      description TEXT,
                      created_at  TIMESTAMPTZ NOT NULL DEFAULT now(),
                      updated_at  TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE TABLE card (
                      id          BIGSERIAL PRIMARY KEY,
                      deck_id     BIGINT NOT NULL REFERENCES deck(id) ON DELETE CASCADE,
                      front       TEXT NOT NULL,
                      back        TEXT NOT NULL,
                      created_at  TIMESTAMPTZ NOT NULL DEFAULT now(),
                      updated_at  TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE INDEX idx_card_deck_id ON card(deck_id);

CREATE TABLE words (
                       id          BIGSERIAL PRIMARY KEY,
                       term        VARCHAR(100) NOT NULL UNIQUE,
                       definition  TEXT NOT NULL,
                       source      VARCHAR(50) NOT NULL,
                       fetched_at  TIMESTAMPTZ NOT NULL DEFAULT now()
);

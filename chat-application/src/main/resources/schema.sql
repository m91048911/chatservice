CREATE TABLE IF NOT EXISTS users (
    id         BIGSERIAL   PRIMARY KEY,
    name       VARCHAR(20) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE IF NOT EXISTS chat_rooms (
    id         BIGSERIAL   PRIMARY KEY,
    name       VARCHAR(50) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL
);

CREATE TABLE IF NOT EXISTS chat_room_members (
    id            BIGSERIAL   PRIMARY KEY,
    room_id       BIGINT      NOT NULL,
    user_id       BIGINT      NOT NULL,
    last_read_seq BIGINT      NOT NULL DEFAULT 0,
    joined_at     TIMESTAMPTZ NOT NULL,
    CONSTRAINT uk_chat_room_members_room_user UNIQUE (room_id, user_id)
);

CREATE INDEX IF NOT EXISTS idx_chat_room_members_user ON chat_room_members (user_id);

CREATE TABLE IF NOT EXISTS messages (
    id                BIGSERIAL     PRIMARY KEY,
    room_id           BIGINT        NOT NULL,
    seq               BIGINT        NOT NULL,
    sender_id         BIGINT        NOT NULL,
    content           VARCHAR(1000) NOT NULL,
    client_message_id UUID          NOT NULL,
    created_at        TIMESTAMPTZ   NOT NULL,
    CONSTRAINT uk_messages_room_seq UNIQUE (room_id, seq),
    CONSTRAINT uk_messages_sender_client UNIQUE (sender_id, client_message_id)
);
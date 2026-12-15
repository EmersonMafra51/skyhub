CREATE TABLE users(
    id UUID PRIMARY KEY,

    name VARCHAR(150) NOT NULL,

    email VARCHAR(254) NOT NULL,

    password_hash VARCHAR(255) NOT NULL,

    role VARCHAR(20) NOT NULL,

    active BOOLEAN NOT NULL,

    created_at TIMESTAMPTZ NOT NULL,

    updated_at TIMESTAMPTZ NOT NULL,

    CONSTRAINT uk_users_email
    UNIQUE (email),

    CONSTRAINT ck_users_role
    CHECK (role IN ('ADMIN', 'TEACHER', 'STUDENT')),

    CONSTRAINT ck_users_email_normalized
    CHECK (email = LOWER(TRIM(email)) AND email <> ''),

    CONSTRAINT ck_users_name
    CHECK (TRIM(name) <> '')

    );



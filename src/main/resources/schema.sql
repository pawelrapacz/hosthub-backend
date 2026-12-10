DROP TABLE IF EXISTS users;
CREATE TABLE users (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    name VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL DEFAULT 'USER'
);

DROP TABLE IF EXISTS properties;
CREATE TABLE properties (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description TEXT NOT NULL,
    equipment TEXT,
    cleaning_checklist TEXT,
    base_price NUMERIC(10,2) NOT NULL,
    address TEXT NOT NULL,
    max_guests SMALLINT NOT NULL,
    room_count SMALLINT,
    min_nights SMALLINT NOT NULL CHECK (min_nights > 0) DEFAULT 1,
    max_nights SMALLINT,
    active BOOL NOT NULL DEFAULT TRUE,

    CONSTRAINT nights_range CHECK (max_nights IS NULL OR max_nights >= min_nights)
);

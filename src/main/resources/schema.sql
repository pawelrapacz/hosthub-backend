DROP TABLE IF EXISTS reservations CASCADE;
DROP TABLE IF EXISTS properties CASCADE;
DROP TABLE IF EXISTS users CASCADE;

DROP TYPE IF EXISTS user_role;
CREATE TYPE user_role AS ENUM (
    'USER',
    'ADMIN'
);

CREATE TABLE users (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    name VARCHAR(255) NOT NULL,
    lastname VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    role user_role NOT NULL DEFAULT 'USER'
);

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

DROP TYPE IF EXISTS reservation_status;
CREATE TYPE reservation_status AS ENUM (
    'PENDING',
    'CONFIRMED',
    'REJECTED',
    'CANCELLED',
    'COMPLETED'
);

CREATE TABLE reservations (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    user_id BIGINT NOT NULL,
    property_id BIGINT NOT NULL,
    begin_date DATE NOT NULL,
    end_date DATE NOT NULL,
    guest_count SMALLINT NOT NULL,
    status reservation_status NOT NULL,
    price NUMERIC(10, 2) NOT NULL,

    CONSTRAINT fk_reservation_user FOREIGN KEY (user_id) REFERENCES users(id),
    CONSTRAINT fk_reservation_property FOREIGN KEY (property_id) REFERENCES properties(id)
);
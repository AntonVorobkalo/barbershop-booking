CREATE TABLE barber (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    specialization VARCHAR(100),
    is_active BOOLEAN NOT NULL DEFAULT true
);

CREATE TYPE booking_status AS ENUM ('PENDING', 'APPROVED', 'CANCELLED');

CREATE TABLE booking (
    id UUID PRIMARY KEY,
    barber_id BIGINT NOT NULL REFERENCES barber(id),
    customer_name VARCHAR(100) NOT NULL,
    customer_phone VARCHAR(32) NOT NULL,
    customer_email VARCHAR(255) NOT NULL,
    date_time TIMESTAMPTZ NOT NULL,
    comment TEXT,
    status booking_status NOT NULL DEFAULT 'PENDING',
    created_at TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE UNIQUE INDEX uq_booking_slot ON booking (barber_id, date_time);
CREATE TABLE stock_position (
 id UUID PRIMARY KEY,
 ticker VARCHAR(15) NOT NULL,
 currency VARCHAR(3) NOT NULL,
 quantity NUMERIC(20,8) NOT NULL CHECK(quantity > 0),
 average_purchase_price NUMERIC(20,8) NOT NULL CHECK(average_purchase_price > 0),
 target_profit_pct NUMERIC(10,4) NOT NULL CHECK(target_profit_pct >= 0),
 target_price NUMERIC(20,8) NOT NULL CHECK(target_price > 0),
 purchase_date DATE NOT NULL,
 monitoring_start DATE NOT NULL,
 monitoring_end DATE NOT NULL,
 status VARCHAR(20) NOT NULL CHECK(status IN ('ACTIVE','PAUSED','CLOSED','EXPIRED')),
 created_at TIMESTAMPTZ NOT NULL,
 updated_at TIMESTAMPTZ NOT NULL,
 CONSTRAINT chk_monitoring_dates CHECK(monitoring_end >= monitoring_start)
);
CREATE INDEX idx_stock_position_status ON stock_position(status);
CREATE INDEX idx_stock_position_ticker ON stock_position(ticker);

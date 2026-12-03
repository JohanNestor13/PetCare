ALTER TABLE recordatorios ADD COLUMN ultima_notificacion INTEGER NOT NULL DEFAULT 0 CHECK(ultima_notificacion >= 0);
PRAGMA user_version = 2;

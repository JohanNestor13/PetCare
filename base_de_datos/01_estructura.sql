PRAGMA foreign_keys = ON;

CREATE TABLE mascotas (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nombre TEXT NOT NULL,
                nombre_clave TEXT NOT NULL UNIQUE,
                especie TEXT NOT NULL,
                raza TEXT NOT NULL,
                peso REAL NOT NULL CHECK(peso > 0 AND peso <= 200),
                vacunado INTEGER NOT NULL CHECK(vacunado IN (0, 1))
            );

CREATE TABLE recordatorios (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                mascota_id INTEGER NOT NULL,
                descripcion TEXT NOT NULL,
                hora TEXT NOT NULL,
                repetir INTEGER NOT NULL CHECK(repetir IN (0, 1)),
                cumplido INTEGER NOT NULL CHECK(cumplido IN (0, 1)),
                ultima_notificacion INTEGER NOT NULL DEFAULT 0 CHECK(ultima_notificacion >= 0),
                FOREIGN KEY(mascota_id) REFERENCES mascotas(id) ON DELETE CASCADE
            );

CREATE INDEX indice_recordatorio_mascota ON recordatorios(mascota_id);
PRAGMA user_version = 2;

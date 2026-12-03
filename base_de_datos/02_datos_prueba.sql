PRAGMA foreign_keys = ON;
INSERT OR IGNORE INTO mascotas(id,nombre,nombre_clave,especie,raza,peso,vacunado) VALUES(1,'Luna','luna','Gato','Mestizo',4.5,1);
INSERT OR IGNORE INTO mascotas(id,nombre,nombre_clave,especie,raza,peso,vacunado) VALUES(2,'Toby','toby','Perro','Mestizo',10.0,0);
INSERT OR IGNORE INTO recordatorios(id,mascota_id,descripcion,hora,repetir,cumplido,ultima_notificacion) VALUES(1,1,'Revisar alimento','09:00',1,0,0);
INSERT OR IGNORE INTO recordatorios(id,mascota_id,descripcion,hora,repetir,cumplido,ultima_notificacion) VALUES(2,2,'Consulta veterinaria','16:00',0,0,0);

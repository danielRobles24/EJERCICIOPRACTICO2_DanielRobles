INSERT INTO roles(nombre) VALUES ('ROLE_ADMIN') ON DUPLICATE KEY UPDATE nombre=nombre;
INSERT INTO roles(nombre) VALUES ('ROLE_USER')  ON DUPLICATE KEY UPDATE nombre=nombre;

INSERT INTO usuarios(username, password, enabled)
VALUES ('admin','{noop}admin',true)
ON DUPLICATE KEY UPDATE username=username;

INSERT INTO usuarios(username, password, enabled)
VALUES ('user','{noop}user',true)
ON DUPLICATE KEY UPDATE username=username;

INSERT IGNORE INTO usuario_roles(usuario_id, rol_id)
SELECT u.id, r.id FROM usuarios u, roles r WHERE u.username='admin' AND r.nombre='ROLE_ADMIN';

INSERT IGNORE INTO usuario_roles(usuario_id, rol_id)
SELECT u.id, r.id FROM usuarios u, roles r WHERE u.username='user' AND r.nombre='ROLE_USER';

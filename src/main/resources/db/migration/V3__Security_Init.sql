CREATE TABLE t_permission (
                              id BIGSERIAL PRIMARY KEY,
                              name VARCHAR(255) NOT NULL
);

CREATE TABLE t_user (
                        id BIGSERIAL PRIMARY KEY,
                        username VARCHAR(255),
                        email VARCHAR(255) NOT NULL UNIQUE,
                        password VARCHAR(255) NOT NULL
);

CREATE TABLE t_user_permissions (
                                    t_user_id BIGINT NOT NULL,
                                    permissions_id BIGINT NOT NULL,
                                    FOREIGN KEY (t_user_id) REFERENCES t_user(id),
                                    FOREIGN KEY (permissions_id) REFERENCES t_permission(id)
);

INSERT INTO t_permission (name) VALUES ('ROLE_ADMIN'), ('ROLE_USER');

--  admin@mail.ru / admin123
INSERT INTO t_user (username, email, password)
VALUES ('admin', 'admin@mail.ru', '$2a$10$8zSIsV3S8S7W8B4X4O.Yuep0XvIqXmN/uQvB2kG5yL9.fGv/6I6K.');

INSERT INTO t_user_permissions (t_user_id, permissions_id) VALUES (1, 1);
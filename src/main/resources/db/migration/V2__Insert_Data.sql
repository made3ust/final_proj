INSERT INTO t_studio (name) VALUES ('Warner Bros.');
INSERT INTO t_studio (name) VALUES ('Marvel Studios');

INSERT INTO t_genre (name, code) VALUES ('Science Fiction', 'SCI-FI');
INSERT INTO t_genre (name, code) VALUES ('Action', 'ACTION');
INSERT INTO t_genre (name, code) VALUES ('Drama', 'DRAMA');

INSERT INTO t_movie (title, description, duration, studio_id)
VALUES ('Inception', 'A thief steals corporate secrets through dream-sharing.', 148, 1);

INSERT INTO t_movie_genres (movie_id, genres_id) VALUES (1, 1);
INSERT INTO t_movie_genres (movie_id, genres_id) VALUES (1, 2);
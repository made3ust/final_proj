DROP TABLE IF EXISTS t_movie_genres CASCADE;
DROP TABLE IF EXISTS t_movie CASCADE;
DROP TABLE IF EXISTS t_genre CASCADE;
DROP TABLE IF EXISTS t_studio CASCADE;

CREATE TABLE t_studio (
                          id BIGSERIAL PRIMARY KEY,
                          name VARCHAR(255) NOT NULL
);

CREATE TABLE t_genre (
                         id BIGSERIAL PRIMARY KEY,
                         name VARCHAR(255) NOT NULL,
                         code VARCHAR(50) NOT NULL
);

CREATE TABLE t_movie (
                         id BIGSERIAL PRIMARY KEY,
                         title VARCHAR(255) NOT NULL,
                         description TEXT,
                         duration INTEGER,
                         studio_id BIGINT,
                         CONSTRAINT fk_movie_studio FOREIGN KEY (studio_id) REFERENCES t_studio(id)
);

CREATE TABLE t_movie_genres (
                                movie_id BIGINT NOT NULL,
                                genres_id BIGINT NOT NULL,
                                CONSTRAINT fk_m_g_movie FOREIGN KEY (movie_id) REFERENCES t_movie(id),
                                CONSTRAINT fk_m_g_genre FOREIGN KEY (genres_id) REFERENCES t_genre(id)
);
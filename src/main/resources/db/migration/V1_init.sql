CREATE TABLE t_user (
                        id SERIAL PRIMARY KEY,
                        email VARCHAR(100),
                        password VARCHAR(100) NOT NULL,
                        role VARCHAR(50) NOT NULL
);

CREATE TABLE t_movie (
                         id SERIAL PRIMARY KEY,
                         title VARCHAR(100) NOT NULL,
                         genre VARCHAR(50),
                         duration INT,
                         rating INT,
                         description VARCHAR(100)
);

CREATE TABLE t_ticket (
                          id SERIAL PRIMARY KEY,
                          seat_number INT NOT NULL,
                          price INT NOT NULL,
                          user_id INT REFERENCES t_user(id),
                          movie_id INT REFERENCES t_movie(id)
);

CREATE DATABASE IF NOT EXISTS my_anime_list CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE my_anime_list;

CREATE TABLE role (
    id   INT PRIMARY KEY,
    name VARCHAR(32) NOT NULL UNIQUE
);

-- Role names must match UserPrivilegeRole (case-insensitive); id 3 is used for new users.
INSERT INTO role (id, name) VALUES
    (1, 'administrator'),
    (2, 'visitor'),
    (3, 'user');

CREATE TABLE user (
    id           INT AUTO_INCREMENT PRIMARY KEY,
    login        VARCHAR(64)  NOT NULL UNIQUE,
    password     CHAR(64)     NOT NULL,
    role_id      INT          NOT NULL,
    status_value FLOAT        NOT NULL DEFAULT 0,
    image_path   VARCHAR(255) NULL,
    ban          BOOLEAN      NOT NULL DEFAULT FALSE,
    FOREIGN KEY (role_id) REFERENCES role (id)
);

-- admin1 / admin123 (must satisfy CredentialsValidator; password stored as SHA-256)
INSERT INTO user (login, password, role_id) VALUES
    ('admin1', SHA2('admin123', 256), 1);

CREATE TABLE anime (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(255) NOT NULL,
    author      VARCHAR(255) NOT NULL,
    rating      FLOAT        NOT NULL DEFAULT 0,
    image_path  VARCHAR(255) NULL,
    year        INT          NOT NULL,
    description TEXT
);

-- Column order matters: SQLAnimeReview.getReview reads columns by index.
CREATE TABLE review (
    id       INT AUTO_INCREMENT PRIMARY KEY,
    user_id  INT   NOT NULL,
    anime_id INT   NOT NULL,
    rate     FLOAT NOT NULL,
    comment  TEXT,
    FOREIGN KEY (user_id)  REFERENCES user (id),
    FOREIGN KEY (anime_id) REFERENCES anime (id) ON DELETE CASCADE
);

INSERT INTO anime (name, author, rating, image_path, year, description) VALUES
    ('Fullmetal Alchemist: Brotherhood', 'Hiromu Arakawa', 9.1, 'fullmetal_alchemist_brotherhood.webp', 2009, 'Two brothers search for the Philosopher''s Stone.'),
    ('Steins;Gate', '5pb. / Nitroplus', 9.1, 'steins_gate.webp', 2011, 'A self-proclaimed mad scientist discovers time travel.'),
    ('Monster', 'Naoki Urasawa', 8.9, 'monster.webp', 2004, 'A surgeon hunts the killer whose life he once saved.'),
    ('Vinland Saga', 'Makoto Yukimura', 8.8, 'vinland_saga.webp', 2019, 'A young warrior seeks revenge in Viking-age Europe.'),
    ('Death Note', 'Tsugumi Ohba', 8.6, 'death_note.jpg', 2006, 'A student finds a notebook that kills anyone whose name is written in it.'),
    ('Your Name', 'Makoto Shinkai', 8.8, 'your_name.webp', 2016, 'Two teenagers mysteriously swap bodies.'),
    ('Koe no Katachi', 'Yoshitoki Oima', 8.9, 'koe_no_katachi.webp', 2016, 'A former bully seeks redemption.'),
    ('Jujutsu Kaisen', 'Gege Akutami', 8.6, 'jujutsu_kaisen.webp', 2020, 'A student joins a secret organization of sorcerers.'),
    ('Chainsaw Man', 'Tatsuki Fujimoto', 8.5, 'chainsaw_man.webp', 2022, 'A devil hunter merges with his chainsaw devil.'),
    ('Ping Pong the Animation', 'Taiyo Matsumoto', 8.6, 'ping_pong.webp', 2014, 'Two friends and their paths in table tennis.'),
    ('Psycho-Pass', 'Gen Urobuchi', 8.3, 'psycho-pass.webp', 2012, 'Police in a future where crime is predicted.'),
    ('Cyberpunk: Edgerunners', 'Studio Trigger', 8.6, 'cyberpunk_edgerunners.webp', 2022, 'A street kid becomes an edgerunner in Night City.'),
    ('Tokyo Ghoul', 'Sui Ishida', 7.8, 'tokyo_ghoul.webp', 2014, 'A student becomes half-ghoul after an attack.'),
    ('Blue Lock', 'Muneyuki Kaneshiro', 8.2, 'blue_lock.webp', 2022, 'Strikers compete to become Japan''s best.'),
    ('Your Lie in April', 'Naoshi Arakawa', 8.7, 'your_april_lie.webp', 2014, 'A pianist rediscovers music through a violinist.'),
    ('March Comes in Like a Lion', 'Chica Umino', 8.4, 'march_lion.webp', 2016, 'A young shogi player struggles with loneliness.'),
    ('Parasyte: The Maxim', 'Hitoshi Iwaaki', 8.3, 'kiseijuu_sei_no_kakuritsu.webp', 2014, 'A teenager shares his body with a parasite.'),
    ('Great Teacher Onizuka', 'Toru Fujisawa', 8.7, 'great_teacher_onizuka.webp', 1999, 'An ex-biker becomes a teacher.'),
    ('Suzume', 'Makoto Shinkai', 7.9, 'suzume_no_tojimari.webp', 2022, 'A girl closes doors that unleash disasters.'),
    ('The First Slam Dunk', 'Takehiko Inoue', 8.5, 'first_slam_dunk.webp', 2022, 'Shohoku faces Sannoh in an intense match.');

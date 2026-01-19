CREATE DATABASE IF NOT EXISTS jdbc;
USE jdbc;

CREATE TABLE IF NOT EXISTS users (
                                     user_id INT AUTO_INCREMENT PRIMARY KEY,
                                     username VARCHAR(50) NOT NULL,
    email VARCHAR(100) NOT NULL,
    password VARCHAR(50) NOT NULL,
    cellphone INT,
    fullname VARCHAR(100)
    );

CREATE TABLE IF NOT EXISTS posts (
                                     post_id INT AUTO_INCREMENT PRIMARY KEY,
                                     user_id INT,
                                     content TEXT,
                                     FOREIGN KEY (user_id) REFERENCES users(user_id)
    );

CREATE TABLE IF NOT EXISTS comments (
                                        comment_id INT AUTO_INCREMENT PRIMARY KEY,
                                        post_id INT,
                                        user_id INT,
                                        content TEXT,
                                        FOREIGN KEY (post_id) REFERENCES posts(post_id),
    FOREIGN KEY (user_id) REFERENCES users(user_id)
    );

CREATE TABLE IF NOT EXISTS reply (
                                     reply_id INT AUTO_INCREMENT PRIMARY KEY,
                                     comment_id INT,
                                     user_id INT,
                                     content TEXT,
                                     FOREIGN KEY (comment_id) REFERENCES comments(comment_id),
    FOREIGN KEY (user_id) REFERENCES users(user_id)
    );

-- 5. Insert Personalized Sample User Records
INSERT INTO users (username, email, password, cellphone, fullname) VALUES
                                                                       ('wetsho', 'wetsho@student.com', '12345678', 71234567, 'Wetsho Student'),
                                                                       ('loago_m', 'l.mosito@gmail.com', 'loago99', 72445122, 'Loago Mosito'),
                                                                       ('ayanda_maj', 'ayanda.m@outlook.com', 'majaha2024', 75001234, 'Ayanda Majaha'),
                                                                       ('mosa_s', 'mosa.seeletso@yahoo.com', 'mosa77', 74998211, 'Mosa Seeletso'),
                                                                       ('thuso_m', 'thuso.moyo@protonmail.com', 'thuso123', 71223344, 'Thuso Moyo'),
                                                                       ('leon_mo', 'moatshe.l@work.co.bw', 'leonpass', 78112233, 'Leon Moatshe'),
                                                                       ('caleb_murph', 'murphy.caleb@school.edu', 'caleb88', 73556677, 'Caleb Murphy'),
                                                                       ('j_test', 'johnny.test@cartoon.com', 'blingbling', 76110099, 'Johnny Test'),
                                                                       ('leo_messi', 'l.messi@miami.com', 'goat10', 72884455, 'Lionel Messi'),
                                                                       ('steph_30', 's.curry@warriors.com', 'chef30', 75332211, 'Stephen Curry');
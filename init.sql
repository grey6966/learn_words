CREATE DATABASE IF NOT EXISTS learn_words CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE learn_words;

CREATE TABLE IF NOT EXISTS words (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    word VARCHAR(255) NOT NULL UNIQUE,
    phonetic VARCHAR(255),
    meaning TEXT NOT NULL,
    example_sentence TEXT,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS word_progress (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    word_id BIGINT NOT NULL,
    status ENUM('UNKNOWN', 'KNOW', 'MASTERED') DEFAULT 'UNKNOWN',
    review_count INT DEFAULT 0,
    wrong_count INT DEFAULT 0,
    last_review_at DATETIME,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (word_id) REFERENCES words(id) ON DELETE CASCADE,
    UNIQUE KEY uk_word_id (word_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

INSERT INTO words (word, phonetic, meaning, example_sentence) VALUES
('apple', '/ˈæpl/', 'n. 苹果', 'I like to eat apples.'),
('banana', '/bəˈnænə/', 'n. 香蕉', 'Bananas are rich in potassium.'),
('cat', '/kæt/', 'n. 猫', 'The cat is sleeping on the sofa.'),
('dog', '/dɔːɡ/', 'n. 狗', 'Dogs are humans best friends.'),
('elephant', '/ˈelɪfənt/', 'n. 大象', 'The elephant is the largest land animal.'),
('flower', '/ˈflaʊər/', 'n. 花', 'This flower is very beautiful.'),
('garden', '/ˈɡɑːrdn/', 'n. 花园', 'She is working in the garden.'),
('house', '/haʊs/', 'n. 房子', 'They bought a new house last year.'),
('ice', '/aɪs/', 'n. 冰', 'The lake is covered with ice.'),
('juice', '/dʒuːs/', 'n. 果汁', 'Would you like some orange juice?'),
('kite', '/kaɪt/', 'n. 风筝', 'Lets fly a kite in the park.'),
('lion', '/ˈlaɪən/', 'n. 狮子', 'The lion is called the king of the jungle.'),
('moon', '/muːn/', 'n. 月亮', 'The moon is shining brightly.'),
('night', '/naɪt/', 'n. 夜晚', 'Stars come out at night.'),
('orange', '/ˈɔːrɪndʒ/', 'n. 橙子; adj. 橙色的', 'Orange is my favorite color.'),
('pen', '/pen/', 'n. 钢笔', 'Can I borrow your pen?'),
('queen', '/kwiːn/', 'n. 女王', 'The queen lives in the palace.'),
('rabbit', '/ˈræbɪt/', 'n. 兔子', 'The rabbit has long ears.'),
('sun', '/sʌn/', 'n. 太阳', 'The sun rises in the east.'),
('tree', '/triː/', 'n. 树', 'There is a big tree in our yard.');

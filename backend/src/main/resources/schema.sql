CREATE DATABASE IF NOT EXISTS learn_words DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE learn_words;

DROP TABLE IF EXISTS error_words;
DROP TABLE IF EXISTS study_records;
DROP TABLE IF EXISTS words;

CREATE TABLE words (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '单词ID',
    word VARCHAR(100) NOT NULL UNIQUE COMMENT '英文单词',
    phonetic VARCHAR(200) COMMENT '音标',
    meaning TEXT NOT NULL COMMENT '中文释义',
    example_sentence TEXT COMMENT '例句',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='单词表';

CREATE TABLE study_records (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '记录ID',
    word_id BIGINT NOT NULL COMMENT '单词ID',
    user_id VARCHAR(50) DEFAULT 'default' COMMENT '用户ID',
    status TINYINT NOT NULL COMMENT '学习状态：0=未学习，1=认识，2=不认识',
    study_count INT DEFAULT 0 COMMENT '学习次数',
    correct_count INT DEFAULT 0 COMMENT '答对次数',
    last_study_time TIMESTAMP NULL COMMENT '上次学习时间',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (word_id) REFERENCES words(id) ON DELETE CASCADE,
    UNIQUE KEY uk_word_user (word_id, user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='学习记录表';

CREATE TABLE error_words (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT 'ID',
    word_id BIGINT NOT NULL COMMENT '单词ID',
    user_id VARCHAR(50) DEFAULT 'default' COMMENT '用户ID',
    error_count INT DEFAULT 1 COMMENT '答错次数',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (word_id) REFERENCES words(id) ON DELETE CASCADE,
    UNIQUE KEY uk_word_user (word_id, user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='错词本表';

INSERT INTO words (word, phonetic, meaning, example_sentence) VALUES
('abandon', '/əˈbændən/', 'v. 放弃，抛弃；n. 放弃，放纵', 'He had to abandon the plan due to lack of funds.'),
('ability', '/əˈbɪləti/', 'n. 能力，才能；本领', 'She has the ability to solve complex problems quickly.'),
('abroad', '/əˈbrɔːd/', 'adv. 在国外，到国外；广泛流传', 'Many students choose to study abroad for better education.'),
('accept', '/əkˈsept/', 'v. 接受，认可；同意，承认', 'I accept your apology and hope we can move forward.'),
('accident', '/ˈæksɪdənt/', 'n. 事故，意外；偶然事件', 'The car accident caused heavy traffic on the highway.'),
('accomplish', '/əˈkʌmplɪʃ/', 'v. 完成，实现；达到', 'Working together, we can accomplish great things.'),
('account', '/əˈkaʊnt/', 'n. 账户，账目；说明；v. 解释，占比', 'Please check your bank account balance regularly.'),
('accurate', '/ˈækjərət/', 'adj. 准确的，精确的', 'The weather forecast was surprisingly accurate today.'),
('achieve', '/əˈtʃiːv/', 'v. 达到，完成；获得，实现', 'You can achieve your dreams with hard work and dedication.'),
('acquire', '/əˈkwaɪər/', 'v. 获得，取得；学到，习得', 'Children acquire language skills at an amazing rate.'),
('action', '/ˈækʃn/', 'n. 行动，行为；作用，活动', 'Actions speak louder than words in difficult situations.'),
('active', '/ˈæktɪv/', 'adj. 积极的，活跃的；主动的', 'Regular exercise keeps you healthy and active.'),
('adapt', '/əˈdæpt/', 'v. 适应，改编；调整', 'Animals can adapt to changes in their environment.'),
('address', '/əˈdres/', 'n. 地址；演讲；v. 处理，演说', 'Please write your full name and address on the form.'),
('adequate', '/ˈædɪkwət/', 'adj. 足够的，适当的；合格的', 'We need adequate time to prepare for the exam.'),
('advance', '/ədˈvɑːns/', 'v. 前进，进步；提前；n. 进展', 'Scientists have made significant advances in medical research.'),
('advantage', '/ədˈvɑːntɪdʒ/', 'n. 优势，有利条件；好处', 'Speaking multiple languages is a great advantage in business.'),
('adventure', '/ədˈventʃər/', 'n. 冒险，奇遇；v. 冒险', 'The trip through the jungle was an exciting adventure.'),
('advice', '/ədˈvaɪs/', 'n. 忠告，建议，劝告', 'Thank you for your helpful advice on this matter.'),
('affect', '/əˈfekt/', 'v. 影响，感动；作用于', 'Climate change affects every living creature on Earth.'),
('afford', '/əˈfɔːrd/', 'v. 买得起，负担得起；提供', 'We cannot afford to make any more mistakes.'),
('afraid', '/əˈfreɪd/', 'adj. 害怕的，担心的；恐怕', 'She was afraid to speak in front of a large audience.'),
('against', '/əˈɡenst/', 'prep. 反对，违背；倚靠，对抗', 'We must fight against injustice wherever we find it.'),
('age', '/eɪdʒ/', 'n. 年龄，时代；v. 变老，成熟', 'With age comes wisdom and life experience.'),
('agency', '/ˈeɪdʒənsi/', 'n. 代理，机构，办事处', 'The travel agency booked our vacation to Japan.'),
('agenda', '/əˈdʒendə/', 'n. 议程，日程安排', 'Let me send you the meeting agenda for tomorrow.'),
('goal', '/ɡoʊl/', 'n. 目标，目的；球门，得分', 'Our primary goal is to provide excellent customer service.'),
('graduate', '/ˈɡrædʒueɪt/', 'v. 毕业；n. 毕业生，研究生', 'She will graduate from university next summer.'),
('grant', '/ɡrænt/', 'v. 授予，同意；n. 补助金，拨款', 'The government granted funds for scientific research.'),
('gratitude', '/ˈɡrætɪtuːd/', 'n. 感激，感谢，感恩', 'I want to express my gratitude for all your support.'),
('great', '/ɡreɪt/', 'adj. 伟大的，极好的；重大的', 'This is a great opportunity to learn something new.');

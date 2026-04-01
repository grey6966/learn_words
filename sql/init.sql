-- 创建数据库
CREATE DATABASE IF NOT EXISTS learn_words DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE learn_words;

-- 单词表
CREATE TABLE IF NOT EXISTS word (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '单词ID',
    word VARCHAR(100) NOT NULL UNIQUE COMMENT '单词',
    phonetic VARCHAR(200) COMMENT '音标',
    definition TEXT NOT NULL COMMENT '释义',
    example TEXT COMMENT '例句',
    created_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_word (word)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='单词表';

-- 学习记录表
CREATE TABLE IF NOT EXISTS learning_record (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '记录ID',
    word_id BIGINT NOT NULL COMMENT '单词ID',
    is_known TINYINT(1) NOT NULL COMMENT '是否认识 0-不认识 1-认识',
    review_count INT DEFAULT 0 COMMENT '复习次数',
    last_review_time DATETIME COMMENT '最后复习时间',
    created_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (word_id) REFERENCES word(id) ON DELETE CASCADE,
    INDEX idx_word_id (word_id),
    INDEX idx_last_review_time (last_review_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='学习记录表';

-- 错词本表
CREATE TABLE IF NOT EXISTS wrong_word (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT 'ID',
    word_id BIGINT NOT NULL UNIQUE COMMENT '单词ID',
    wrong_count INT DEFAULT 1 COMMENT '错误次数',
    added_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '加入时间',
    last_wrong_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '最后错误时间',
    FOREIGN KEY (word_id) REFERENCES word(id) ON DELETE CASCADE,
    INDEX idx_word_id (word_id),
    INDEX idx_added_time (added_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='错词本表';

-- 插入示例单词数据
INSERT INTO word (word, phonetic, definition, example) VALUES
('abandon', '/əˈbændən/', 'v. 抛弃，放弃；n. 放任，放纵', 'She decided to abandon the project.'),
('ability', '/əˈbɪləti/', 'n. 能力，才能；本领', 'He has the ability to solve complex problems.'),
('abroad', '/əˈbrɔːd/', 'adv. 在国外，海外；广泛', 'They went abroad for vacation.'),
('accept', '/əkˈsept/', 'v. 接受，承认；同意', 'I accept your apology.'),
('access', '/ˈækses/', 'n. 通道，进入；使用权 v. 访问', 'You need a password to access the system.'),
('accident', '/ˈæksɪdənt/', 'n. 事故，意外；机遇', 'The accident happened on the highway.'),
('accompany', '/əˈkʌmpəni/', 'v. 陪伴，伴随；伴奏', 'She accompanied me to the doctor.'),
('accomplish', '/əˈkʌmplɪʃ/', 'v. 完成，实现，达到', 'We accomplished our goal ahead of schedule.'),
('account', '/əˈkaʊnt/', 'n. 账户，账目；说明 v. 解释', 'Please open a bank account.'),
('accurate', '/ˈækjərət/', 'adj. 准确的，精确的', 'The data is very accurate.'),
('achieve', '/əˈtʃiːv/', 'v. 达到，实现；获得', 'She achieved great success.'),
('acknowledge', '/əkˈnɒlɪdʒ/', 'v. 承认，确认；致谢', 'He acknowledged his mistake.'),
('acquire', '/əˈkwaɪər/', 'v. 获得，取得；学到', 'Children acquire language quickly.'),
('action', '/ˈækʃn/', 'n. 行动，行为；作用', 'Actions speak louder than words.'),
('active', '/ˈæktɪv/', 'adj. 积极的，活跃的；主动的', 'She is an active member of the club.'),
('actual', '/ˈæktʃuəl/', 'adj. 实际的，真实的', 'What is the actual cost?'),
('adapt', '/əˈdæpt/', 'v. 适应，改编；使适合', 'Animals adapt to their environment.'),
('add', '/æd/', 'v. 添加，增加；补充说', 'Please add sugar to the coffee.'),
('address', '/əˈdres/', 'n. 地址；演讲 v. 处理；致辞', 'What is your home address?'),
('adequate', '/ˈædɪkwət/', 'adj. 足够的，适当的', 'We have adequate supplies.'),
('adjust', '/əˈdʒʌst/', 'v. 调整，调节；适应', 'Adjust the temperature please.'),
('administration', '/ədˌmɪnɪˈstreɪʃn/', 'n. 管理，行政；政府', 'The administration approved the plan.'),
('admire', '/ədˈmaɪər/', 'v. 钦佩，羡慕；赞美', 'I admire your courage.'),
('admit', '/ədˈmɪt/', 'v. 承认，接纳；准许进入', 'He admitted breaking the window.'),
('adopt', '/əˈdɒpt/', 'v. 采用，收养；接受', 'They decided to adopt a child.'),
('advance', '/ədˈvɑːns/', 'v. 前进，推进；促进 n. 进步', 'Science continues to advance.'),
('advantage', '/ədˈvɑːntɪdʒ/', 'n. 优势，有利条件；好处', 'This is our main advantage.'),
('adventure', '/ədˈventʃər/', 'n. 冒险，奇遇 v. 冒险', 'Life is an adventure.'),
('advertise', '/ˈædvətaɪz/', 'v. 做广告，宣传；通知', 'We need to advertise our product.'),
('advice', '/ədˈvaɪs/', 'n. 建议，忠告，劝告', 'Thank you for your advice.'),
('affect', '/əˈfekt/', 'v. 影响，感动；作用于', 'The weather affects my mood.'),
('afford', '/əˈfɔːrd/', 'v. 买得起，承担得起；提供', 'I can afford a new car.'),
('afraid', '/əˈfreɪd/', 'adj. 害怕的，担心的', 'Don\'t be afraid of failure.'),
('afternoon', '/ˌɑːftəˈnuːn/', 'n. 下午，午后', 'Let\'s meet this afternoon.'),
('again', '/əˈɡen/', 'adv. 再，又，再次', 'Try again, don\'t give up.'),
('against', '/əˈɡenst/', 'prep. 反对，违反；靠着', 'We are against discrimination.'),
('age', '/eɪdʒ/', 'n. 年龄；时代 v. 变老', 'Age is just a number.'),
('agency', '/ˈeɪdʒənsi/', 'n. 代理，机构；力量', 'The travel agency booked our trip.'),
('agenda', '/əˈdʒendə/', 'n. 议程，日程表', 'What\'s on the agenda today?'),
('agent', '/ˈeɪdʒənt/', 'n. 代理人，代理商；特工', 'He works as a real estate agent.');

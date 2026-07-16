-- Sample categories
INSERT INTO categories (name, description, sort_order) VALUES
('玄幻奇幻', '玄幻、奇幻类小说', 1),
('武侠仙侠', '武侠、仙侠类小说', 2),
('都市言情', '都市、言情类小说', 3),
('历史军事', '历史、军事类小说', 4),
('科幻末世', '科幻、末世类小说', 5),
('悬疑推理', '悬疑、推理类小说', 6);

-- Sample users
INSERT INTO users (username, password, nickname) VALUES
('reader1', '123456', '读者小明'),
('reader2', '123456', '读者小红');

-- Sample novels
INSERT INTO novels (title, author, description, category_id, status, word_count, chapter_count) VALUES
('星辰变', '我吃西红柿', '一名修真少年的传奇之旅', 1, 'COMPLETED', 3200000, 36),
('斗破苍穹', '天蚕土豆', '斗气大陆的强者之路', 1, 'COMPLETED', 5300000, 55),
('仙逆', '耳根', '一念可成仙，一念可成魔', 2, 'COMPLETED', 4800000, 42),
('全职高手', '蝴蝶蓝', '电竞之神的荣耀之路', 3, 'COMPLETED', 5400000, 50),
('三体', '刘慈欣', '地球文明与三体文明的宇宙博弈', 5, 'COMPLETED', 4200000, 33);

-- Sample chapters for 星辰变
INSERT INTO chapters (novel_id, title, chapter_number, content) VALUES
(1, '第一章 流星', 1, '星空之下，一道流星划过天际...'),
(1, '第二章 奇遇', 2, '少年秦羽在流星坠落之处发现了一枚奇特的戒指...'),
(1, '第三章 修炼', 3, '借助戒指的力量，秦羽开始了一段不平凡的修炼之路...'),
(1, '第四章 初露锋芒', 4, '宗门大比之上，秦羽以惊人的实力震撼全场...'),
(1, '第五章 星辰之力', 5, '领悟星辰之力的奥秘，秦羽的实力突飞猛进...');

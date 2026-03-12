INSERT INTO countries (name, continent)
VALUES
    ('United Kingdom', 'Europe'),
    ('United States', 'North America'),
    ('France', 'Europe'),
    ('Germany', 'Europe'),
    ('Macedonia', 'Europe');

INSERT INTO authors (created_at, updated_at, name, surname, country_id)
VALUES
    (NOW(), NOW(), 'J.K.', 'Rowling', 1),
    (NOW(), NOW(), 'George', 'Orwell', 1),
    (NOW(), NOW(), 'Victor', 'Hugo', 3),
    (NOW(), NOW(), 'Johann', 'Goethe', 4),
    (NOW(), NOW(), 'Petre', 'M. Andreevski', 5);

INSERT INTO books (created_at, updated_at, name, category, author_id, state, available_copies, deleted)
VALUES
    (NOW(), NOW(), 'Harry Potter and the Philosopher''s Stone', 'FANTASY', 1, 'GOOD', 5, FALSE),
    (NOW(), NOW(), '1984', 'NOVEL', 2, 'GOOD', 3, FALSE),
    (NOW(), NOW(), 'Les Miserables', 'CLASSICS', 3, 'GOOD', 4, FALSE),
    (NOW(), NOW(), 'Faust', 'DRAMA', 4, 'BAD', 1, FALSE),
    (NOW(), NOW(), 'Pirej', 'NOVEL', 5, 'GOOD', 2, FALSE);
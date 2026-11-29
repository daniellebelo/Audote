-- Pets de exemplo: só são inseridos quando a tabela está vazia
INSERT INTO pet(nome, especie, descricao, idade_numero, idade_unidade, porte, temperamento, estado, cidade, foto, selo, selo_cor, novo)
SELECT * FROM (VALUES
    ('Caramelo', 'CAO', 'Cão • Vira-lata caramelo', 8, 'MESES', 'Médio • 12kg', 'Dócil', 'SP', 'São Paulo', '/img/pets/caramelo.jpg', 'Filhote', 'amarelo', false),
    ('Luna', 'GATO', 'Gata • Siamês mix', 2, 'ANOS', 'Pequena • 3kg', 'Dócil', 'SP', 'São Paulo', '/img/pets/luna.jpg', 'Calma', 'azul', true),
    ('Thor', 'CAO', 'Cão • Porte grande', 1, 'ANOS', 'Grande • 28kg', 'Dócil', 'SP', 'São Paulo', '/img/pets/thor.jpg', 'Energético', 'verde', false),
    ('Mia & Tom', 'GATO', 'Gatos • Frajolinhas', 4, 'MESES', 'Pequenos', 'Dócil', 'SP', 'São Paulo', '/img/pets/mia-tom.jpg', 'Dupla', 'rosa', false),
    ('Paçoca', 'CAO', 'Cadela • Adulta dócil', 6, 'ANOS', 'Média • 14kg', 'Dócil', 'SP', 'São Paulo', '/img/pets/pacoca.jpg', 'Dócil', 'lilas', false),
    ('Simba', 'GATO', 'Gato • Laranja', 6, 'MESES', 'Pequeno • 2kg', 'Dócil', 'SP', 'São Paulo', '/img/pets/simba.jpg', 'Brincalhão', 'creme', false)
) AS exemplos
WHERE NOT EXISTS (SELECT 1 FROM pet);

-- Contato fictício dos pets de exemplo
UPDATE pet SET contato_email = 'contato@exemplo.com', contato_telefone = '(13) 90000-0000'
WHERE contato_email IS NULL AND foto IN ('/img/pets/caramelo.jpg', '/img/pets/luna.jpg',
    '/img/pets/thor.jpg', '/img/pets/mia-tom.jpg', '/img/pets/pacoca.jpg', '/img/pets/simba.jpg');

-- Fotos enviadas em versões anteriores mudaram de pasta
UPDATE pet SET foto = REPLACE(foto, '/uploads/', '/img/pets/') WHERE foto LIKE '/uploads/%';

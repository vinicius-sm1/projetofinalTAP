
INSERT INTO TBL_USUARIO (nome) VALUES ('José');
INSERT INTO TBL_USUARIO (nome) VALUES ('Maria');
INSERT INTO TBL_USUARIO (nome) VALUES ('Carlos');


INSERT INTO TBL_PADRAO (nome, papel, contracao, margem, usuario_id) VALUES ('Padrão ABNT', 'A4', 1, 3, 1);
INSERT INTO TBL_PADRAO (nome, papel, contracao, margem, usuario_id) VALUES ('Padrão Impressora X', 'A5', 2, 2, 2);
INSERT INTO TBL_PADRAO (nome, papel, contracao, margem, usuario_id) VALUES ('Padrão Ofício', 'Ofício', 1, 4, 3);


INSERT INTO TBL_TEXTO (nome, linhas, colunas, usuario_id) VALUES ('Apostila', 40, 80, 1);
INSERT INTO TBL_TEXTO (nome, linhas, colunas, usuario_id) VALUES ('Artigo Científico', 60, 100, 2);
INSERT INTO TBL_TEXTO (nome, linhas, colunas, usuario_id) VALUES ('Manual do Usuário', 50, 90, 3);


INSERT INTO TBL_CALCULO (quantidade_pags, usuario_id, texto_id, padrao_id) VALUES (12, 1, 1, 1);
INSERT INTO TBL_CALCULO (quantidade_pags, usuario_id, texto_id, padrao_id) VALUES (25, 2, 2, 2);
INSERT INTO TBL_CALCULO (quantidade_pags, usuario_id, texto_id, padrao_id) VALUES (8, 3, 3, 3);
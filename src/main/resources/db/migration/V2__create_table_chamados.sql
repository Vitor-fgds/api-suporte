CREATE TABLE chamados(
    id BIGSERIAL PRIMARY KEY,
    titulo VARCHAR(150) not null,
    descricao TEXT not null,
    status varchar(20) NOT NULL,
    prioridade varchar(20) not null,
    usuario_id UUID NOT NULL references usuarios(id),
    responsavel_id UUID references usuarios(id),
    data_abertura timestamp not null,
    data_fechamento timestamp
);
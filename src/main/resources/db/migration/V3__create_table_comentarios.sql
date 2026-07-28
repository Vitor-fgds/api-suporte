CREATE TABLE comentarios(
    id BIGSERIAL primary key ,
    texto text not null,
    data_criacao timestamp not null,
    chamado_id BIGINT NOT NULL references chamados(id),
    autor_id UUID NOT NULL references usuarios(id)
);
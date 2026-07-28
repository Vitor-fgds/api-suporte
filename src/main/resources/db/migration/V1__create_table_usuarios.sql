CREATE TABLE usuarios(
    id UUID primary key,
    nome varchar(150) NOT NULL,
    email varchar(150) unique not null,
    senha varchar(255) not null,
    role varchar(20) not null
);
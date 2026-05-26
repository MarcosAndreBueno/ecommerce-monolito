-- ============================================================
-- Produto / Categoria
-- ============================================================
create table if not exists categoria (
    id          integer      not null primary key,
    nome        varchar(255),
    descricao   varchar(255)
);

create table if not exists produto (
    id                    integer        not null primary key,
    nome                  varchar(255),
    descricao             varchar(255),
    quantidade_disponivel integer,
    preco                 numeric(38, 2),
    categoria_id          integer constraint fk_produto_categoria references categoria
);

create sequence if not exists categoria_seq increment by 50;
create sequence if not exists produto_seq    increment by 50;

-- ============================================================
-- Pedido / PedidoItem
-- ============================================================
create table if not exists pedido (
    id                      integer        not null primary key,
    referencias             varchar(255)   not null unique,
    valor_total             numeric(38, 2),
    metodo_pagamento        varchar(50),
    cliente_id              varchar(255),
    data_criacao            timestamp      not null,
    data_ultima_modificacao timestamp
);

create table if not exists pedido_item (
    id         integer        not null primary key,
    pedido_id  integer        constraint fk_pedido_item_pedido references pedido,
    produto_id integer,
    quantidade integer,
    preco      numeric(38, 2)
);

create sequence if not exists pedido_seq      increment by 50;
create sequence if not exists pedido_item_seq increment by 50;

-- ============================================================
-- Pagamento
-- ============================================================
create table if not exists pagamento (
    id                      integer        not null primary key,
    valor_total             numeric(38, 2),
    metodo_pagamento        varchar(50),
    pedido_id               integer,
    data_criacao            timestamp      not null,
    data_ultima_modificacao timestamp
);

create sequence if not exists pagamento_seq increment by 50;

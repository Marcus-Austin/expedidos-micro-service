//olhe o product do outro 
CREATE TABLE pedido(
    id BIGSERIAL PRIMARY KEY,
    products_id BIGINT NOT NULL,
    quantidade INT NOT NULL,
    valor_total DECIMAL(10,2) NOT NULL,
);

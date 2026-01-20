ALTER TABLE cerveja DROP COLUMN teor_alcoolico;
ALTER TABLE cerveja DROP COLUMN commisao;
ALTER TABLE cerveja ADD teor_alcoolico DECIMAL(10,2) NOT NULL;

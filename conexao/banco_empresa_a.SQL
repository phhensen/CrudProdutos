-- Banco de dados com CRUD da Empresa a --
Create database IF NOT exists Empresa_a;
Use Empresa_a;
Create Table If not Exists produto (
	id		int		Not Null 	auto_increment,
    codigo	varchar(10)		Not Null,
	descricao  varchar(100)  Not Null,
    preco  decimal(10,2)  Not Null,
    estoque  int  Not Null,
    Primary key (id),
    Unique (codigo)
);
Insert into produto (codigo, descricao, preco, estoque) Values
('PRD-001', 'Engrenagem helicoidal Z20', 37.50, 120),
('PRD-002', 'Eixo de transmissão 40 mm', 89.90, 35),
('PRD-003', 'Rolamento 6205', 18.90, 300),
('PRD-004', 'Correia em V A-42', 24.00, 80);

SELECT * FROM produto;
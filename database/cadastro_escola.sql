create database Cad_cli;
use Cad_cli;

create table Cliente (
id int primary key auto_increment not null,
nome varchar(100) not null,
sobrenome varchar(100) not null,
nome_mae varchar(100) not null,
nome_pai varchar(100),
cpf varchar(14) not null,
data_de_nascimento date not null,
endereco varchar(100) not null,
cep varchar(10) not null
);
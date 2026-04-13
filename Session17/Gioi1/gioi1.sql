create database library_db;

create table books (
    id serial primary key,
    title varchar(255) not null,
    author varchar(255) not null,
    published_year int not null,
    price numeric(10,2) not null
);
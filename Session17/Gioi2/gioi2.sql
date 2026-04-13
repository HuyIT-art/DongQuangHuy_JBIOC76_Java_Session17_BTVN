create database shop_db;


-- product
create table products (
    id serial primary key,
    name varchar(255) not null unique,
    price numeric(10,2) not null
);

-- customer
create table customers (
    id serial primary key,
    name varchar(255) not null,
    email varchar(255) unique
);

-- orders
create table orders (
    id serial primary key,
    customer_id int references customers(id),
    order_date date not null,
    total_amount numeric(10,2) not null
);
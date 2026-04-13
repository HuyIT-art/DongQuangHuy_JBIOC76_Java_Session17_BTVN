create database movie_db;
create table movies (
    id serial primary key,
    title varchar(255) not null,
    director varchar(255) not null,
    year int not null
);

create or replace procedure add_movie(
    p_title varchar,
    p_director varchar,
    p_year int
)
language plpgsql
as $$
begin
    insert into movies(title, director, year)
    values (p_title, p_director, p_year);
end;
$$;

create or replace function list_movies()
returns table(id int, title varchar, director varchar, year int)
language plpgsql
as $$
begin
    return query select * from movies;
end;
$$;

create or replace procedure delete_movie(
    p_id int
)
language plpgsql
as $$
begin
    delete from movies where id = p_id;
end;
$$;
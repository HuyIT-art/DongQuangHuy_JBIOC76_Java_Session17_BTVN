create database todo_db;


create table tasks (
    id serial primary key,
    task_name varchar(255) not null,
    status varchar(50) not null
);

create or replace procedure add_task(
    p_name varchar,
    p_status varchar
)
language plpgsql
as $$
begin
    insert into tasks(task_name, status)
    values (p_name, p_status);
end;
$$;

create or replace function list_tasks()
returns table(id int, task_name varchar, status varchar)
language plpgsql
as $$
begin
    return query select * from tasks;
end;
$$;

create or replace procedure update_task_status(
    p_id int,
    p_status varchar
)
language plpgsql
as $$
begin
    update tasks
    set status = p_status
    where id = p_id;
end;
$$;

create or replace function search_task_by_name(
    p_name varchar
)
returns table(id int, task_name varchar, status varchar)
language plpgsql
as $$
begin
    return query 
    select * from tasks 
    where task_name ilike '%' || p_name || '%';
end;
$$;

create or replace function task_statistics()
returns table(status varchar, total int)
language plpgsql
as $$
begin
    return query
    select status, count(*) from tasks group by status;
end;
$$;
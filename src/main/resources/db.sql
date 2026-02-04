CREATE TABLE tasks (   id serial primary key ,
                       title character varying(100) not null,
                       description character varying(150),
                       priority integer not null (priority between 1 and 5),
                       completed boolean default false
);
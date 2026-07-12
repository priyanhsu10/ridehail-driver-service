

create table drivers ( driver_id bigint generated ALWAYS AS IDENTITY , name varchar(50), vehicle_plate varchar(30), rating numeric(2,1), status int, created_AT timestamptz default now());

create index idx_driver_rating on drivers (driver_id,rating);


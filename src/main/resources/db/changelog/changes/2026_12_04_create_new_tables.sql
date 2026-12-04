CREATE TABLE IF NOT EXISTS users
(
    id        SERIAL PRIMARY KEY,
    full_name varchar(100),
    email     varchar(100),
    password  varchar
);

CREATE TABLE IF NOT EXISTS permissions
(
    id        SERIAL PRIMARY KEY,
    role varchar(100)
);

CREATE TABLE IF NOT EXISTS users_permission
(
  user_id int,
    permission_id int
);

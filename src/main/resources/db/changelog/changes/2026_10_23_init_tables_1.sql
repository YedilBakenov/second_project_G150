CREATE TABLE if not exists cities(
    id SERIAL PRIMARY KEY,
    city_name varchar(100),
    code varchar(10),
    count_people int,
    rating numeric
);

CREATE TABLE if not exists student_profiles(
    id SERIAL PRIMARY KEY,
    address varchar(200),
    passport_number varchar(255),
    phone varchar(100),
    student_id int
);

CREATE TABLE if not exists students(
    id SERIAL PRIMARY KEY,
    full_name varchar(100),
    gpa numeric,
    iin varchar,
    student_profile_id int,
    city_id int
);

CREATE TABLE if not exists students_subjects(
    student_id int,
    subjects_id int
);

CREATE TABLE if not exists subjects(
    id SERIAL PRIMARY KEY,
    cabinet int,
    hours_in_month int,
    name_subject varchar(50),
    strategy_stories boolean
);
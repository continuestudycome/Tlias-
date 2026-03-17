create table if not exists dept
(
    id          int primary key auto_increment,
    name        varchar(50) not null,
    create_time datetime    not null,
    update_time datetime    not null
) engine = InnoDB
  default charset = utf8mb4;

create table if not exists emp
(
    id          int primary key auto_increment,
    username    varchar(50)  not null unique,
    password    varchar(100) not null,
    name        varchar(50)  not null,
    gender      tinyint      not null,
    image       varchar(255) null,
    job         tinyint      null,
    entry_date  date         null,
    dept_id     int          null,
    phone       varchar(20)  null,
    salary      int          null,
    create_time datetime     not null,
    update_time datetime     not null,
    index idx_emp_dept_id (dept_id)
) engine = InnoDB
  default charset = utf8mb4;

create table if not exists emp_expr
(
    id      int primary key auto_increment,
    emp_id  int          not null,
    begin   date         null,
    end     date         null,
    company varchar(100) null,
    job     varchar(50)  null,
    index idx_emp_expr_emp_id (emp_id)
) engine = InnoDB
  default charset = utf8mb4;

create table if not exists clazz
(
    id          int primary key auto_increment,
    name        varchar(100) not null,
    room        varchar(50)  null,
    begin_date  date         null,
    end_date    date         null,
    master_id   int          null,
    subject     tinyint      null,
    create_time datetime     not null,
    update_time datetime     not null,
    index idx_clazz_master_id (master_id)
) engine = InnoDB
  default charset = utf8mb4;

create table if not exists student
(
    id              int primary key auto_increment,
    name            varchar(50)  not null,
    no              varchar(50)  not null unique,
    gender          tinyint      not null,
    phone           varchar(20)  null,
    degree          tinyint      null,
    id_card         varchar(30)  null,
    is_college      tinyint      null,
    address         varchar(255) null,
    graduation_date date         null,
    violation_count int          not null default 0,
    violation_score int          not null default 0,
    clazz_id        int          null,
    create_time     datetime     not null,
    update_time     datetime     not null,
    index idx_student_clazz_id (clazz_id)
) engine = InnoDB
  default charset = utf8mb4;

create table if not exists operate_log
(
    id              int primary key auto_increment,
    operate_emp_id  int          null,
    operate_emp_name varchar(50) null,
    operate_time    datetime     not null,
    class_name      varchar(200) not null,
    method_name     varchar(100) not null,
    method_params   text         null,
    return_value    text         null,
    cost_time       bigint       not null
) engine = InnoDB
  default charset = utf8mb4;


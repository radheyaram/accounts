CREATE TABLE IF NOT EXISTS customers(
    customer_id BIGSERIAL PRIMARY KEY,
   name varchar(100) NOT NULL ,
    email varchar(100) NOT NULL,
    mobile_number varchar(20) NOT NULL,
    created_at date NOT NULL,
    created_by varchar(30) NOT NULL,
    update_at date DEFAULT NULL,
    update_by varchar(30) DEFAULT NULL);

CREATE TABLE IF NOT EXISTS ACCOUNTS(
    customer_id int NOT NULL,
    account_number BIGSERIAL  PRIMARY KEY,
    account_type varchar(100) NOT NULL,
    branch_address varchar(200) NOT NULL,
    created_at date NOT NULL,
    created_by varchar(30) NOT NULL,
    updated_at date DEFAULT NULL,
    updated_by varchar(20) DEFAULT NULL);
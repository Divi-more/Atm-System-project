show databases;
use atm_db;
show tables;

CREATE TABLE login (
    cardno VARCHAR(20) PRIMARY KEY,
    pin VARCHAR(10),
    formno VARCHAR(20)
);


CREATE TABLE signup (
    formno VARCHAR(20) PRIMARY KEY,
    name VARCHAR(100),
    fname VARCHAR(100),
    dob VARCHAR(20),
    gender VARCHAR(10),
    email VARCHAR(100),
    marital VARCHAR(20),
    address VARCHAR(255),
    city VARCHAR(50),
    pincode VARCHAR(10),
    state VARCHAR(50)
);

CREATE TABLE signup2 (
    formno VARCHAR(20) PRIMARY KEY,
    religion VARCHAR(50),
    category VARCHAR(50),
    income VARCHAR(50),
    education VARCHAR(50),
    occupation VARCHAR(50),
    pan VARCHAR(20),
    aadhar VARCHAR(20),
    scitizen VARCHAR(5),
    eaccount VARCHAR(5)
);

CREATE TABLE signup3 (
    formno VARCHAR(20) PRIMARY KEY,
    account_type VARCHAR(50),
    cardno VARCHAR(20),
    pin VARCHAR(10),
    facility VARCHAR(255)
);

CREATE TABLE bank (
    id INT AUTO_INCREMENT PRIMARY KEY,
    card_number VARCHAR(20),
    date DATETIME,
    type VARCHAR(20),
    amount DECIMAL(10,2)
);

CREATE TABLE security_questions (
    cardno VARCHAR(20) PRIMARY KEY,
    question VARCHAR(255),
    answer VARCHAR(255)
);


ALTER TABLE bank ADD pin VARCHAR(10);
ALTER TABLE bank MODIFY pin VARCHAR(20);

describe login;
select * from login;
select * from signup;
select * from signup2;
select * from signup3;
select * from bank;
select * from security_questions;

truncate table login;
truncate table signup;
truncate table signup2;
truncate table signup3;
truncate table bank;
truncate table security_questions;

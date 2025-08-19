-- Insert authorities
INSERT INTO authorities (name) VALUES ('ADMIN');
INSERT INTO authorities (name) VALUES ('CLIENT');

INSERT INTO users (email, password, authority_id) VALUES ('admin', '123', 1);
INSERT INTO users (email, password, authority_id) VALUES ('user', '123', 2);


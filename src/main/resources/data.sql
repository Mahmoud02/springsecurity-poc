-- Insert authorities
INSERT INTO authorities (name) VALUES ('read');
INSERT INTO authorities (name) VALUES ('write');

INSERT INTO users (email, password, authority_id) VALUES ('mahmoud', '123', 1);


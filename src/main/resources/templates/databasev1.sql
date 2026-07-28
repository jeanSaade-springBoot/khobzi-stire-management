CREATE DATABASE khobzi_chat
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

-- Create user
CREATE USER 'khobzi_user'@'localhost'
IDENTIFIED BY 'Khobzi@2026';

-- Grant privileges
GRANT ALL PRIVILEGES
ON khobzi_chat.*
TO 'khobzi_user'@'localhost';

FLUSH PRIVILEGES;
CREATE TABLE IF NOT EXISTS movietbl (
    m_code INTEGER NOT NULL AUTO_INCREMENT PRIMARY KEY,
    m_name VARCHAR(255),
    m_director VARCHAR(255),
    m_nation VARCHAR(255),
    m_genre VARCHAR(255),
    m_actor VARCHAR(255),
    m_open VARCHAR(255),
    m_synopsis TEXT,
    p_sysname VARCHAR(255)
);

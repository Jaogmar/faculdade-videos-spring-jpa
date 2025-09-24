CREATE DATABASE botuber;
USE botuber;

CREATE TABLE usuario (
    id  INT AUTO_INCREMENT,
    nome  VARCHAR(255) NOT NULL,
    email  VARCHAR(255) NOT NULL,
    senha  VARCHAR(255) NOT NULL,
    data_cadastro  DATETIME NOT NULL,
    CONSTRAINT pk_usuario PRIMARY KEY (id)
);

CREATE TABLE categoria (
    id  INT AUTO_INCREMENT,
    nome  VARCHAR(255) NOT NULL,
    CONSTRAINT pk_categoria PRIMARY KEY (id)
);

CREATE TABLE video (
    id  INT AUTO_INCREMENT,
    titulo  VARCHAR(255) NOT NULL,
    descricao  VARCHAR(1000),
    duracao  INT NOT NULL,
    categoria_id  INT NOT NULL,
    CONSTRAINT pk_video PRIMARY KEY (id),
    CONSTRAINT fk_video__categoria FOREIGN KEY (categoria_id) REFERENCES categoria (id)
);

CREATE TABLE perfil (
    id  INT AUTO_INCREMENT,
    nome_perfil  VARCHAR(255) NOT NULL,
    usuario_id  INT NOT NULL,
    CONSTRAINT pk_perfil PRIMARY KEY (id),
    CONSTRAINT fk_perfil__usuario FOREIGN KEY (usuario_id) REFERENCES usuario (id)
);

CREATE TABLE visualizacao (
    id  INT AUTO_INCREMENT,
    perfil_id  INT NOT NULL,
    video_id  INT NOT NULL,
    data_hora  DATETIME NOT NULL,
    progresso  INT NOT NULL,
    CONSTRAINT pk_visualizacao PRIMARY KEY (id),
    CONSTRAINT fk_visualizacao__perfil FOREIGN KEY (perfil_id) REFERENCES perfil (id),
    CONSTRAINT fk_visualizacao__video  FOREIGN KEY (video_id)  REFERENCES video (id)
);

CREATE TABLE avaliacao (
    id  INT AUTO_INCREMENT,
    perfil_id  INT NOT NULL,
    video_id  INT NOT NULL,
    nota  INT NOT NULL,
    comentario  TEXT,
    CONSTRAINT pk_avaliacao PRIMARY KEY (id),
    CONSTRAINT fk_avaliacao__perfil FOREIGN KEY (perfil_id) REFERENCES perfil (id),
    CONSTRAINT fk_avaliacao__video  FOREIGN KEY (video_id)  REFERENCES video (id)
);
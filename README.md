# Botuber API 🎥

## Descrição 📖

O projeto **Botuber API** é uma aplicação desenvolvida em Java utilizando o framework Spring Boot. Ele fornece uma API RESTful para gerenciar usuários e vídeos, com funcionalidades como busca, listagem e análise de dados.

## Como executar o projeto 🚀

1. Certifique-se de ter o Java 17+ e o Maven instalados.
2. Clone o repositório:
   ```bash
   git clone https://github.com/Jaogmar/faculdade-videos-spring-jpa.git
   ```
3. Navegue até o diretório do projeto:
   ```bash
   cd faculdade-videos-spring-jpa
   ```
4. Execute o comando para iniciar a aplicação:
   ```bash
   ./mvnw spring-boot:run
   ```
5. A aplicação estará disponível em `http://localhost:8080`.

## Rotas disponíveis 🌐

### Usuários 👤

#### Buscar usuário mais ativo
- **GET** `/api/usuarios/mais-ativo`
- **Descrição:** Retorna o usuário mais ativo.

#### Buscar top 10 usuários mais ativos
- **GET** `/api/usuarios/mais-ativos/top-10`
- **Descrição:** Retorna os 10 usuários mais ativos.

#### Buscar top 5 usuários mais ativos
- **GET** `/api/usuarios/mais-ativos/top-5`
- **Descrição:** Retorna os 5 usuários mais ativos.

#### Buscar usuários mais ativos com limite
- **GET** `/api/usuarios/mais-ativos/top/{limite}`
- **Descrição:** Retorna os usuários mais ativos com base no limite especificado.
- **Parâmetros:**
  - `limite` (int): Número máximo de usuários a serem retornados (1 a 100).

### Vídeos 🎬

#### Buscar vídeos por título
- **GET** `/api/videos/buscar`
- **Descrição:** Retorna vídeos que correspondem ao título fornecido.
- **Parâmetros:**
  - `titulo` (String): Título do vídeo.

#### Buscar vídeos por categoria
- **GET** `/api/videos/categoria/{categoriaId}`
- **Descrição:** Retorna vídeos pertencentes a uma categoria específica.
- **Parâmetros:**
  - `categoriaId` (Integer): ID da categoria.

#### Buscar top 10 vídeos mais bem avaliados
- **GET** `/api/videos/mais-bem-avaliados`
- **Descrição:** Retorna os 10 vídeos mais bem avaliados.

#### Buscar top 10 vídeos mais assistidos
- **GET** `/api/videos/mais-assistidos`
- **Descrição:** Retorna os 10 vídeos mais assistidos.

#### Buscar vídeos mais bem avaliados com limite
- **GET** `/api/videos/mais-bem-avaliados/{limite}`
- **Descrição:** Retorna os vídeos mais bem avaliados com base no limite especificado.
- **Parâmetros:**
  - `limite` (int): Número máximo de vídeos a serem retornados (1 a 100).

## Observações 📝
- Certifique-se de que o banco de dados esteja configurado corretamente no arquivo `application.properties`.
- Scripts de migração do banco de dados estão disponíveis no diretório `src/main/resources/migrations/`.

---

Desenvolvido como parte de um projeto acadêmico. 🎓
# 🎮 Loja de Games API

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.0-brightgreen)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue)
![Status](https://img.shields.io/badge/Status-Finalizado-success)



## 📌 Sobre o Projeto
Este projeto é uma **API RESTful** desenvolvida em **Spring Boot** para gerenciar uma loja de games.  
Permite cadastrar **categorias** e **produtos**, realizar operações de **CRUD** e aplicar filtros de preço.



---

## 🚀 Tecnologias Utilizadas
- **Java 17**

- **Spring Boot 3**

- **Spring Data JPA**

- **MySQL**

- **Insomnia** para testes

  

---

## 📂 Estrutura do Projeto
- `Categoria` → representa os tipos de jogos (Ex: RPG, FPS, Simulação, etc.)

- `Produto` → representa os jogos cadastrados, vinculados a uma categoria

  

---

## 🔧 Endpoints Principais



### 📂 Categoria
- `POST /categoria` → Cadastrar Nova Categoria  

- `GET /categoria` → Listar Todas as Categorias  

- `GET /categoria/{id}` → Buscar Categoria por ID  

- `PUT /categoria/{id}` → Atualizar Categoria  

- `DELETE /categoria/{id}` → Remover Categoria por ID  

- `DELETE /categoria` → Remover Todas as Categorias  

  

### 📂 Produto
- `POST /produto` → Cadastrar Novo Produto  

- `POST /produto/lista` → Cadastrar Vários Produtos de Uma Vez  

- `GET /produto` → Listar Todos os Produtos  

- `GET /produto/{id}` → Buscar Produto por ID  

- `PUT /produto/{id}` → Atualizar Produto  

- `DELETE /produto/{id}` → Remover Produto por ID  

- `DELETE /produto` → Remover Todos os Produtos  

  

### 📂 Filtros de Preço
- `GET /produto/menor-preco` → Listar Produtos por Menor Preço  

- `GET /produto/maior-preco` → Listar Produtos por Maior Preço  

  

---

## 📊 Exemplo de JSON

### ➕ Cadastro de Produto
```json
{
  "nome": "God of War",
  "preco": 349.90,
  "categoria": {
    "id": 3
  }
}
```



## 🗂 Categorias Criadas

1. Esportes → FIFA 23
2. Corrida → Gran Turismo
3. Ação/Aventura → God of War, Spider-Man, Tomb Raider
4. FPS → Halo, Valorant
5. Terror → Resident Evil, Returnal
6. RPG/Fantasia → Hogwarts Legacy, Kena
7. Simulação → Flight Simulator

## 🛠 Como Rodar o Projeto

1. Clone o repositório:



​	  git clone https://github.com/kauedota/LojaGames.git



2. Configure o banco de dados MySQL no `application.properties`:

   
```json
   spring.datasource.url=jdbc:mysql://localhost:3306/db_lojagames
   spring.datasource.username=root
   spring.datasource.password=suasenha
   spring.jpa.hibernate.ddl-auto=update
```

   

3. Rode o projeto:

   
```json
   mvn spring-boot:run
```


4. Teste os endpoints no **Insomnia/Postman**.



## 📌 Status

✅ CRUD funcionando 

✅ Filtros de preço implementados 

✅ Cadastro em massa de produtos 

⬜ Autenticação e segurança (em breve)



## 👨‍💻 Autor

Projeto desenvolvido por **Kauê Dota**🚀

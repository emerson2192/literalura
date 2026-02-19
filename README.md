📚 Literalura

Projeto desenvolvido em Java com Spring Boot que consome a API pública Gutendex para buscar informações sobre livros e autores, persistindo os dados em banco de dados PostgreSQL com JPA/Hibernate.

🚀 Objetivo do Projeto

O sistema permite:

Buscar livros por autor via API

Salvar livros e autores no banco de dados

Listar livros e autores registrados

Buscar autores vivos em determinado ano

Listar livros por idioma

Exibir o Top 10 livros mais baixados

Gerar estatísticas de downloads

🧱 Estrutura do Projeto

O projeto foi organizado em pacotes seguindo uma separação de responsabilidades.

📦 service

Responsável pelo consumo da API e conversão dos dados.

ConsumoAPI

Utiliza HttpClient, HttpRequest e HttpResponse

Envia requisições para a API

Recebe os dados em formato JSON

ConverteDados

Utiliza ObjectMapper (Jackson)

Converte o JSON recebido em objetos Java (DTOs)

📦 dto

Contém as classes que servem como espelho da resposta da API:

DadosAutor

DadosLivros

DadosResposta

Essas classes são utilizadas pelo Jackson para mapear automaticamente o JSON para objetos Java.

📦 model

Contém as entidades que representam as tabelas do banco de dados:

Autor

Livro

Essas classes utilizam anotações JPA para:

Mapear tabelas

Definir relacionamentos (@ManyToMany)

Mapear coleções (@ElementCollection)

📦 repository

Contém as interfaces:

AutorRepositorio

LivroRepositorio

Essas interfaces estendem JpaRepository, permitindo:

Consultas automáticas

Criação de métodos personalizados

Integração com o Hibernate

📦 principal

Contém a classe Principal, responsável por:

Exibir o menu interativo

Receber entrada do usuário

Chamar os métodos necessários

Orquestrar a execução da aplicação

Essa classe é gerenciada pelo Spring através da anotação @Component.

🏁 Classe Principal da Aplicação

A classe LiteraluraApplication contém o método main e implementa CommandLineRunner, permitindo que o menu seja iniciado automaticamente quando a aplicação é executada.

🗄️ Modelagem do Banco

O projeto utiliza:

Relacionamento Many-to-Many entre Livro e Autor

Tabela intermediária livro_autor

Tabelas auxiliares para:

Idiomas (livro_languages)

Formatos (livro_formats)

🛠 Tecnologias Utilizadas

Java 17+

Spring Boot

Spring Data JPA

Hibernate

PostgreSQL

Jackson

API Gutendex
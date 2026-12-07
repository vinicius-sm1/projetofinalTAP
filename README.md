# Projeto integrador

O nosso projeto integrador consiste em uma calculadora para estimar antes de uma impressão braille a quantidade de páginas que serão usadas. 

Requisitos do projeto
* Anexar arquivo\
  Permitir que o usuário envie um arquivo de texto por seleção na janela de diálogo ou arrastando e soltando na área de envio. 
* Digitar texto\
  Permitir que o usuário escreva ou cole texto diretamente na caixa de texto da interface (seja como entrada principal ou para complementar/ajustar um conteúdo carregado).
* Calcular páginas\
  Calcular a estimativa de páginas com o texto e parâmetros selecionados
* Configurar parâmetros\
  Permitir que o usuário selecione e altere os parâmetros que influenciam a estimativa, seja tipo de papel, grau de contração (Grau 1 ou Grau 2) e tamanho da margem, salvando e aplicando as alterações para os cálculos atuais e futuros.

Integrantes:
* José Paulo
* Maycon Eduardo
* Murilo Reis
* Vinícius Simões

# Instruções para executar

É necessário ter o visual studio code instalado e uma ferramenta para usar a API.

1- No visual studio code baixe as extensões Spring boot extension pack e extension pack for java\
2- Abra a pasta extraída do repositório dentro do visual studio code\
3- Selecione o arquivo AtividadeApplication.java dentro de "src\main\java\com\projetointegrador\atividade"\
4- Clique em "run" localizado em cima de public static void main\
5- Use sua ferramenta de API no seguinte endereço: "http://localhost:8080", e escolha um dos endpoints disponíveis para as requisições.

* /calculos
* /padroes
* /textos
* /usuarios

# Configuração do banco
Arquivo application.properties:
~~~text
spring.application.name=atividade
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.username=sa
spring.datasource.password=

spring.jpa.defer-datasource-initialization=true
spring.sql.init.encoding=UTF-8
~~~

O banco de dados fica disponível em "http://localhost:8080/h2-console/"
Use as informações abaixo 
~~~text
JBDC URL:jdbc:h2:mem:testdb
User Name:sa\
Deixar o campo password em branco
~~~

# Diagrama de relacionamentos

<img width="594" height="730" alt="Conceitual_1" src="https://github.com/user-attachments/assets/3501c861-d45b-4a62-9cc3-3775655e617b" />


 # Exemplo de requisições
 Disponíveis no arquivo [requisicoes.md](requisicoes.md).

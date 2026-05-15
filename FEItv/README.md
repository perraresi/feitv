# FEItv

## O que é o FEITtv: É um sistema de Streaming Desktop em Java, desenvolvido como projeto para nossa aula de Arquitetura de Software e POO

### Desenvolvido por:

* Pedro Henrique Ferraresi de Oliveira
* Matheus Fleming Rossi

---

# Sobre o Projeto

O FEItv é um sistema desktop desenvolvido em Java utilizando interface gráfica Swing e integração com banco de dados PostgreSQL.

O objetivo do projeto foi criar uma plataforma de streaming simulando funcionalidades presentes em sistemas reais como Netflix e YouTube permitindo gerenciamento de usuários, vídeos, listas personalizadas, favoritos e funcionalidades administrativas.

O projeto foi desenvolvido aplicando conceitos de programação orientada a objetos, arquitetura MVC, integração com banco de dados e manipulação de interfaces gráficas.

---

# Tecnologias Utilizadas

## Linguagem

* Java

## Interface gráfica

* Java Swing

## Banco de dados

* PostgreSQL

## Integração com banco

* JDBC

## IDE utilizada

* NetBeans

## Arquitetura

* MVC
* DAO

---

# Estrutura do Projeto

O projeto foi organizado em pacotes para facilitar a manutenção e organização de todo o código.

## Pacote connection

Responsável pela conexão com o banco de dados FEItv (Backup do banco em anexo).

### Classe principal

* ConnectionFactory

Função:

* abrir conexão com PostgreSQL

---

## Pacote model

Responsável pelas classes do sistema.

### Classes:

* Usuario
* Video
* Filme
* Serie
* ListaReproducao

Função:

* representar os objetos do sistema

---

## Pacote dao

Responsável por intermediar o acesso ao banco de dados.

### Classes:

* UsuarioDAO
* VideoDAO
* ListaDAO

Função:

* executa comandos SQL
* salva dados
* busca informações
* atualiza registros
* exclui registros

---

## Pacote controller

Responsável pelas regras de negócio.

### Classes:

* LoginController
* VideoController
* ListaController

Função:

* intermedia parte da comunicação entre View e DAO

---

## Pacote view

Responsável pelas telas do sistema.

### Principais telas:

* TelaLogin
* TelaCadastro
* TelaPrincipal
* TelaBuscarVideo
* TelaFavoritos
* TelaListas
* TelaEditarLista
* TelaSelecionarVideoLista
* TelaPrincipalAdmin
* TelaCadastrarVideoAdmin
* TelaExcluirVideoAdmin
* TelaConsultarUsuariosAdmin
* TelaEstatisticasAdmin

---

# Funcionalidades do Sistema

## Funcionalidades do Usuário

### Cadastro de usuário

O sistema permite que novos usuários sejam cadastrados armazenando nome, email e senha no banco de dados.

### Login

O usuário pode acessar o sistema através de autenticação utilizando email e senha.

### Busca de vídeos

Os vídeos podem ser pesquisados pelo nome.

### Curtir e descurtir vídeos

Os usuários podem adicionar ou remover curtidas dos vídeos.

### Favoritos

Os vídeos podem ser adicionados aos favoritos do usuário.

### Listas personalizadas

O usuário pode:

* criar listas
* editar listas
* adicionar vídeos
* remover vídeos
* excluir listas

### Tela principal

Exibe os vídeos mais curtidos do sistema.

---

# Funcionalidades do Administrador

## Cadastro de vídeos

O administrador pode cadastrar novos vídeos informando:

* nome
* descrição
* tipo

## Exclusão de vídeos

O administrador pode excluir vídeos do sistema.

## Consulta de usuários

Exibe:

* tabela de usuários cadastrados
* quantidade total de usuários

## Estatísticas

Exibe:

* total de usuários
* total de vídeos
* ranking dos vídeos mais curtidos

---

# Banco de Dados

O sistema utiliza PostgreSQL para armazenamento das informações.

## Principais tabelas

### usuario

Armazena:

* id
* nome
* email
* senha
* administrador

### video

Armazena:

* id
* nome
* descrição
* tipo
* curtidas

### favorito

Relaciona usuários e vídeos favoritos.

### lista

Armazena listas criadas pelos usuários.

### lista_video

Relaciona listas e vídeos.

---

# Programação Orientada a Objetos

Durante o desenvolvimento foram aplicados conceitos importantes de orientação a objetos.

## Encapsulamento

Os atributos das classes foram privados utilizando getters e setters para acesso controlado.

## Herança

As classes Filme e Serie herdam da classe abstrata Video.

## Abstração

A classe Video foi criada como abstrata servindo como base para diferentes tipos de vídeos.

## Reutilização de código

Os métodos e estruturas foram reaproveitados em diferentes partes do sistema.

---

# Padrões de Projeto Utilizados

## MVC

O sistema foi separado em:

* Model
* View
* Controller

Essa separação facilitou:

* organização
* manutenção
* reutilização de código

---

## DAO Pattern

Foi utilizado DAO para separar os comandos SQL da interface gráfica.

Isso permitiu:

* maior organização
* melhor manutenção
* código mais limpo

---

# Integração com Banco de Dados

A conexão com PostgreSQL foi realizada utilizando JDBC.

A classe ConnectionFactory foi criada para centralizar e facilitar a conexão com o banco de dados.

---

# Interface Gráfica

Toda a interface foi desenvolvida utilizando Java Swing no NetBeans.

Foram utilizadas:

* tabelas
* botões
* labels
* textfields
* combobox
* joptionpane

---

# Dificuldades Encontradas

Durante o desenvolvimento tivemos dificuldades principalmente em:

* integração com PostgreSQL
* manipulação de tabelas Swing
* gerenciamento de telas
* organização do projeto em MVC
* controle das listas e favoritos


---

# Aprendizados

O projeto possibilitou maior entendimento sobre:

* programação orientada a objetos
* arquitetura MVC
* banco de dados
* integração Java com PostgreSQL
* desenvolvimento desktop
* organização de código
* manipulação de interface gráfica

---

# Conclusão

O desenvolvimento do FEItv nos permitiu aplicar diversos conceitos importantes estudados durante a matéria, e nos deixou bem mais seguros para afirmar que possuímos
o conhecimento para iniciar no mundo da programação orientada a objetos.

O projeto foi importante para aprofundar conhecimentos em Java e principalmente em banco de dados, orientação a objetos, arquitetura de software e desenvolvimento de sistemas desktop completos e funcionais. Foi muito desafiador, porém gratificante ter de fato a prática na construção de um sistema utilizando interface gráfica, persistência de dados e separação de responsabilidades através das arquiteturas MVC e DAO.

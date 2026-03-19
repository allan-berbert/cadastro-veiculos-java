# Sistema de Cadastro de Veículos

Projeto desenvolvido em Java utilizando JavaFX e PostgreSQL.

## Funcionalidades
- Login com perfil de administrador e usuário
- Cadastro de veículos
- Consulta com filtros
- Edição e exclusão de veículos

## Tecnologias utilizadas
- Java
- JavaFX
- PostgreSQL

Atualização (explicativo)

## Banco de Dados

O sistema utiliza PostgreSQL com a tabela:

vehicle (
  id,
  marca,
  modelo,
  ano,
  cor,
  preco,
  quilometragem,
  status
)

## Perfis de acesso

- Administrador:
  - Pode cadastrar, editar e excluir veículos

- Usuário:
  - Pode apenas consultar veículos

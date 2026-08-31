# AtleticaHub

API REST feita em Spring Boot para gerenciar o calendário de eventos de uma atlética universitária — festas, campeonatos, resenhas e vaquinhas. O sistema permite cadastrar organizadores, criar e editar eventos, e consultar quais rolês ainda estão por vir.

Projeto criado como exercício prático de CRUD com Spring Data JPA, explorando relacionamentos entre entidades (`@ManyToOne`), enums mapeados no banco e separação em camadas (Controller, Service, Repository).

##Visualização
Foi feito um pequeno html para visualização e manipulação do CRUD

<img width="1888" height="901" alt="image" src="https://github.com/user-attachments/assets/ccad8f09-ef69-473c-bd8b-fbaa44b0de2e" />
<img width="1865" height="897" alt="image" src="https://github.com/user-attachments/assets/d922a628-1c42-4aba-bbbf-4cad34b7a668" />


## Modelo de dados

**Role** (evento/rolê)
- `title`, `description`, `type` (FESTA, CAMPEONATO, RESENHA, VAQUINHA, OUTRO)
- `local`, `dateTime`
- relacionado a um `Organizer`

**Organizer**
- `name`, `atletica`, `email`

## Endpoints

### Rolês (`/roles`)

| Método | Rota           | Descrição                              |
|--------|----------------|-----------------------------------------|
| POST   | `/roles`       | Cria um novo rolê                       |
| GET    | `/roles/next`  | Lista os rolês que ainda vão acontecer  |
| GET    | `/roles/{id}`  | Busca um rolê pelo id                   |
| PUT    | `/roles/{id}`  | Atualiza um rolê existente              |
| DELETE | `/roles/{id}`  | Remove um rolê                          |

### Organizadores (`/organizer`)

| Método | Rota               | Descrição                        |
|--------|--------------------|-----------------------------------|
| POST   | `/organizer`       | Cria um novo organizador          |
| GET    | `/organizer`       | Lista todos os organizadores      |
| GET    | `/organizer/{id}`  | Busca um organizador pelo id      |
| PUT    | `/organizer/{id}`  | Atualiza um organizador existente |
| DELETE | `/organizer/{id}`  | Remove um organizador             |

## Exemplo de requisição

**Criar organizador**
```json
POST /organizer
{
  "name": "Lucas Ferreira",
  "atletica": "Atlética Github",
  "email": "lucas.ferreira@atletica.com"
}
```

**Criar rolê**
```json
POST /roles
{
  "title": "Calourada 2026",
  "description": "Festa de recepção dos calouros com open bar e DJ",
  "type": "FESTA",
  "local": "Quadra Poliesportiva ",
  "dateTime": "2026-09-15T22:00:00",
  "organizer": {
    "id": 1
  }
}
```

## Como rodar o projeto

```bash
git clone https://github.com/matheushmendes/atleticahub.git
cd atleticahub
mvn spring-boot:run
```

A aplicação sobe em `http://localhost:8081`. O banco H2 é em memória, então os dados resetam a cada reinicialização.



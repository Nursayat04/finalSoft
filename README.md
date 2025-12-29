# MangaLib Final Project (Spring Boot)

Средний, но хороший проект по критериям финального: Spring Boot + JPA + DTO + MapStruct + Security (RBAC) + Liquibase + Unit Tests + Postman.

## Roles
- ROLE_ADMIN
- ROLE_USER
- ROLE_EDITOR

## Main Entities (8)
User, Role, Manga, Chapter, Genre, Comment, Rating, Favorite.

## How to run
1) Start PostgreSQL
```bash
docker compose up -d
```
2) Run application
```bash
./gradlew bootRun
```
3) Default admin:
- username: `admin`
- password: `admin`

## Main endpoints
- `POST /api/auth/register`
- `GET /api/manga`
- `POST /api/manga` (EDITOR/ADMIN)
- `POST /api/manga/{id}/rating` (USER)
- `POST /api/manga/{id}/favorite` (USER)
- `GET /api/users/me/favorites` (USER)
- Admin: `/admin/**`

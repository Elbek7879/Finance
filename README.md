# Finance API

Foydalanuvchilar va ularning balansini boshqarish uchun REST API.
Balans tranzaksiyalar (DEPOSIT / WITHDRAWAL) orqali o'zgartiriladi.

## Texnologiyalar

- Java 17
- Spring Boot 3.3
- Spring Data JPA (Hibernate)
- Spring Security + JWT
- PostgreSQL
- Flyway (DB migratsiya)
- Maven
- Docker / Docker Compose

## Loyihani ishga tushirish (Docker orqali — tavsiya etiladi)

Talab qilinadi: Docker Desktop o'rnatilgan bo'lishi kerak.

1. Repozitoriyni klonlang:
```bash
git clone <repo-url>
cd finance-api
```

2. Loyihani ishga tushiring:
```bash
docker-compose up --build
```

3. Ilova tayyor: `http://localhost:8080`

PostgreSQL konteyneri va ilova konteyneri avtomatik ishga tushadi,
jadvallar va mock ma'lumotlar Flyway orqali avtomatik yaratiladi.

To'xtatish uchun:
```bash
docker-compose down
```

Ma'lumotlar bazasini ham tozalab to'xtatish uchun:
```bash
docker-compose down -v
```

## Loyihani lokal ishga tushirish (Docker'siz)

1. PostgreSQL o'rnatilgan va ishga tushirilgan bo'lishi kerak
2. `finance_db` nomli baza yarating:
```sql
CREATE DATABASE finance_db;
```
3. `src/main/resources/application.yml` faylida ulanish ma'lumotlarini tekshiring
4. Loyihani ishga tushiring:
```bash
mvn spring-boot:run
```

## SQL jadvallarni yaratish buyruqlari

Jadvallar Flyway orqali avtomatik yaratiladi
(`src/main/resources/db/migration/` papkasidagi fayllar), lekin qo'lda yaratish kerak bo'lsa:

```sql
CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    full_name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    balance NUMERIC(19, 2) NOT NULL DEFAULT 0.00,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE transactions (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL,
    amount NUMERIC(19, 2) NOT NULL,
    type VARCHAR(20) NOT NULL CHECK (type IN ('DEPOSIT', 'WITHDRAWAL')),
    description VARCHAR(500),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_transactions_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);
```

## Autentifikatsiya

Barcha `/api/users/**` va `/api/transactions/**` endpointlar JWT token talab qiladi.
Avval login qiling, keyin har bir so'rovga tokenni qo'shing.

### Login
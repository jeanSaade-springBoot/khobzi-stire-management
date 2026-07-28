# Khobzi Chat

A mobile-first Spring Boot application for tracking the full cost of a kaak and manoushe store.

## Modules

- Daily purchases with generic units
- Employees
- Monthly salaries
- Other store expenses
- Dashboard: purchases + net salaries + expenses
- Responsive Thymeleaf UI
- MySQL automatic table creation

## Requirements

- Java 17
- Eclipse IDE
- MySQL 8+
- Maven support

## MySQL

The default connection is:

- Database: `khobzi_chat`
- Username: `root`
- Password: `root`

You can create it manually:

```sql
CREATE DATABASE khobzi_chat
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;
```

Or MySQL will create it automatically when the configured user has permission.

Change the values in `src/main/resources/application.yml`, or set:

- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`

## Eclipse import

1. Extract the ZIP.
2. Eclipse: **File > Import**.
3. Choose **Maven > Existing Maven Projects**.
4. Select the extracted `khobzi-chat` directory.
5. Click **Finish**.
6. Right-click the project: **Maven > Update Project**.
7. Run `KhobziChatApplication.java` as **Spring Boot App**.

Open:

`http://localhost:8080`

## Tables created automatically

- categories
- items
- suppliers
- purchases
- employees
- monthly_salaries
- store_expenses

## Cost formula

`Total Store Cost = Purchases + Net Salaries + Other Expenses`

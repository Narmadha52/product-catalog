# Product Catalog (Spring Boot + Thymeleaf + JPA + H2)

## How to Run (Step-by-Step)
1) Make sure Java **17** is installed.
2) Open this folder in **IntelliJ IDEA** (File → Open).
3) Set **Project SDK = 17** (File → Project Structure).
4) Right-click `ProductCatalogApplication` → **Run** (or `mvn spring-boot:run`).
5) Open your browser: **http://localhost:8081** (we set 8081 in application.properties).
6) Click **Add Product** to create new products.
7) Click **Display Products** to view/filter products. Use the category filter box.
8) H2 Console (optional): **http://localhost:8081/h2-console**, JDBC URL = `jdbc:h2:mem:productsdb`, user `sa`, password empty.

## Project Structure
- `/src/main/java/com/example/catalog` – Java source
- `/src/main/resources/templates` – Thymeleaf pages
- `/src/main/resources/application.properties` – Config (port 8081, H2, JPA)

## Notes
- Repository method `findByCategoryIgnoreCase` lets you filter by category.
- Sample data is auto-inserted at startup via `CommandLineRunner`.

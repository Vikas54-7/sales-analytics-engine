\# Sales Analytics Engine



> \*\*Production-grade data processing with Apache Spark and Spring Boot\*\*



\## 📊 Project Overview



Built a sales analytics platform demonstrating distributed data processing with Apache Spark and RESTful API development with Spring Boot. Processes 99K+ e-commerce orders with complex transformations and serves analytics through optimized SQL queries.



\## 🎯 Key Features



\- \*\*Apache Spark Processing\*\*: Window functions, complex aggregations, performance optimization

\- \*\*Spring Boot REST API\*\*: Java 17 backend with PostgreSQL integration

\- \*\*SQL Optimization\*\*: Custom queries with indexes and execution plans

\- \*\*Docker Deployment\*\*: Containerized PostgreSQL database

\- \*\*Data Quality\*\*: Automated validation and cleaning



\## 📈 Technical Metrics



| Metric | Value |

|--------|-------|

| \*\*Orders Processed\*\* | 99,441 |

| \*\*Processing Engine\*\* | Apache Spark 3.5.0 |

| \*\*API Response Time\*\* | < 100ms |

| \*\*Database\*\* | PostgreSQL 15 |

| \*\*Language\*\* | Java 17 + Python 3.11 |



\## 🛠️ Technology Stack



\*\*Data Processing:\*\*

\- Apache Spark (PySpark)

\- Python 3.11

\- Google Colab



\*\*Backend:\*\*

\- Spring Boot 3.5.10

\- Java 17

\- PostgreSQL 15

\- Hibernate/JPA



\*\*DevOps:\*\*

\- Docker \& Docker Compose

\- Maven

\- Git



\## 🏗️ Architecture

```

E-Commerce Data (CSV)

&#x20;       ↓

Apache Spark Processing

&#x20; - Window Functions

&#x20; - Aggregations

&#x20; - SQL Optimization

&#x20;       ↓

PostgreSQL Database

&#x20;       ↓

Spring Boot REST API

&#x20; - 7 Endpoints

&#x20; - JPA Repositories

&#x20; - Custom SQL

&#x20;       ↓

JSON Responses

```



\## 🚀 Quick Start



\### Prerequisites

\- Java 17

\- Docker

\- Maven



\### Run the Application



\*\*1. Start PostgreSQL:\*\*

```bash

docker-compose up -d

```



\*\*2. Run Spring Boot:\*\*

```bash

./mvnw spring-boot:run

```



\*\*3. Test API:\*\*

```bash

curl http://localhost:8080/api/sales/health

```



\## 📡 API Endpoints

```

✅ GET  /api/sales/health              - Health check

✅ POST /api/sales/orders              - Create order

✅ GET  /api/sales/orders              - Get all orders

✅ GET  /api/sales/orders/customer/{id} - Get customer orders

✅ GET  /api/sales/summary             - Summary statistics

✅ GET  /api/sales/top-customers       - Top 10 customers

✅ GET  /api/sales/stats-by-status     - Stats by order status

```



\## 💻 Skills Demonstrated



\### Apache Spark

\- Distributed data processing

\- Window functions (running totals, rankings)

\- Complex aggregations (multi-level grouping)

\- Spark SQL (CTEs, subqueries)

\- Performance optimization (caching, partitioning)



\### Spring Boot

\- RESTful API design

\- JPA/Hibernate ORM

\- Custom SQL queries

\- Database indexing

\- Error handling

\- CORS configuration



\### SQL Optimization

\- Index strategy

\- Query execution plans

\- Complex joins

\- Aggregate functions

\- Performance tuning



\## 📊 Spark Processing Highlights

```python

\# Window Functions - Running Totals

window\_spec = Window.partitionBy("customer\_id").orderBy("order\_id")

df\_with\_windows = df.withColumn(

&#x20;   "order\_number\_for\_customer",

&#x20;   F.row\_number().over(window\_spec)

)



\# Complex Aggregations

customer\_stats = df.groupBy("customer\_id").agg(

&#x20;   F.count("\*").alias("total\_orders"),

&#x20;   F.sum("order\_amount").alias("total\_spent"),

&#x20;   F.avg("order\_amount").alias("avg\_order\_value")

)



\# Spark SQL

top\_customers = spark.sql("""

&#x20;   SELECT customer\_id, COUNT(\*) as order\_count

&#x20;   FROM orders

&#x20;   GROUP BY customer\_id

&#x20;   HAVING COUNT(\*) >= 2

&#x20;   ORDER BY order\_count DESC

&#x20;   LIMIT 20

""")

```



\## 🔧 Configuration



\*\*Database Connection:\*\*

```properties

spring.datasource.url=jdbc:postgresql://localhost:5432/sales\_analytics

spring.datasource.username=postgres

spring.datasource.password=postgres

```



\## 📁 Project Structure

```

sales-analytics/

├── src/

│   └── main/

│       ├── java/com/vikas/sales\_analytics/

│       │   ├── controller/     # REST endpoints

│       │   ├── service/        # Business logic

│       │   ├── repository/     # Data access

│       │   └── model/          # Entity classes

│       └── resources/

│           └── application.properties

├── docker-compose.yml

├── pom.xml

└── README.md

```



\## 🎓 Learning Outcomes



\- Designed and implemented distributed data processing pipelines

\- Built production-grade REST APIs with Spring Boot

\- Optimized SQL queries for large datasets

\- Deployed applications using Docker

\- Integrated multiple technologies in a cohesive system



\- GitHub: \[@Vikas54-7](https://github.com/Vikas54-7)

\- LinkedIn: \[Vikas Pabba](https://www.linkedin.com/in/pabbavikas/)




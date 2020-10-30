# payroll-legacy-api

Backend service for calculating employee salary, lembur, BPJS, and PPh 21 tax withholding for HR system.

### Requirements
- Java 11 LTS
- PostgreSQL 12

### How to run
Build jar file with maven:
```bash
mvn clean package
java -jar target/payroll-legacy-api-0.0.1-SNAPSHOT.jar
```

Make sure application.properties database credential is configured properly before running.

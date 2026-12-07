# Build Tools Task

Multi-module project with `builders`, `admin`, `services`, `utils`, and `web`.

## Build with Maven

```bash
cd builders
mvn clean package
```

Artifacts generated:
- `admin/target/admin-1.0-SNAPSHOT.jar`
- `web/target/web-1.0-SNAPSHOT.war`

Run tests with Maven:
```bash
cd builders
mvn test
```

## Build with Gradle

```bash
cd builders
gradle clean build
```

Artifacts generated:
- `admin/build/libs/admin-1.0-SNAPSHOT.jar`
- `web/build/libs/web-1.0-SNAPSHOT.war`

Run tests with Gradle:
```bash
cd builders
gradle test
```

## Build with Ant

```bash
cd builders
ant clean package
```

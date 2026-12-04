# 🚀 Running the backend

## Prerequisites

- **Java 17 or newer** - https://adoptium.net/temurin/releases/
- **Maven** - not required if you use the included wrapper (`mvnw` / `mvnw.cmd`)

Check your Java version:

```cmd
java -version
```

## Option 1: Maven wrapper (recommended)

From the `univerzitet-backend` folder:

```cmd
mvnw.cmd test
mvnw.cmd spring-boot:run
```

On macOS/Linux:

```bash
./mvnw test
./mvnw spring-boot:run
```

The first run downloads Maven and the project dependencies (2-5 minutes).

## Option 2: Installed Maven

```cmd
mvn clean install
mvn spring-boot:run
```

## Option 3: IntelliJ IDEA

1. File → Open → select the `univerzitet-backend` folder
2. Wait for Maven to load the dependencies
3. Right-click `UniverzitetApplication.java` → Run

## Option 4: Eclipse

1. File → Import → Maven → Existing Maven Projects
2. Select the `univerzitet-backend` folder
3. Right-click the project → Run As → Spring Boot App

## Option 5: VS Code

1. Install "Extension Pack for Java" and "Spring Boot Extension Pack"
2. Open the `univerzitet-backend` folder
3. Run `UniverzitetApplication.java`

## Verifying it works

- http://localhost:8080/api/studenti returns JSON with six students
- http://localhost:8080/h2-console opens the database console

## Running the tests

```cmd
mvnw.cmd test
```

Reports are written to `target/surefire-reports/`.

## Troubleshooting

### "java is not recognized"
Install Java 17 and add it to `PATH`, then reopen the terminal.

### "mvnw.cmd is not recognized"
Run it from the `univerzitet-backend` folder, or use `mvn` if Maven is installed.

### Port 8080 is already in use
Change the port in `src/main/resources/application.properties`:

```properties
server.port=8081
```

Then update `API_URL` in `univerzitet-frontend/script.js`.

### The application starts but the tables are empty
The H2 database is in-memory: data is recreated by `DataLoader` on every start. If you see no data, check the console log for the seed message and any startup errors.

### Tests fail on an old JDK
The project targets Java 17. Run `java -version`; if it shows 11 or older, install a newer JDK.

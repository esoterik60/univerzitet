# AGENTS.md

Rules for anyone working in this repository (human or AI).

## Commits

- Write commit messages in English.
- No AI attribution: no "Generated with ..." lines, no `Co-Authored-By` trailers, no bot signatures.
- Keep the repository owner as the only author and contributor - do not add co-authors, collaborators or other accounts.

## Tests

- Run the backend test suite with:

  ```bash
  cd univerzitet-backend
  ./mvnw test        # Windows: mvnw.cmd test
  ```

- All 51 tests must pass before pushing.

## CI and badge

- `.github/workflows/tests.yml` runs `mvn -B test` on every push and pull request.
- The badge at the top of `README.md` must point to that same workflow file. If one changes, update the other.

## Layout

- `univerzitet-backend` - Spring Boot REST API (Java 17, H2, Maven wrapper)
- `univerzitet-frontend` - static HTML/CSS/JavaScript portal
- `TESTING.md` - test coverage and the manual QA checklist

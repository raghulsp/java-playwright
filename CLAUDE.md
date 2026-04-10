# CLAUDE.md — playwright-java-framework

Project context and conventions for Claude Code sessions.

---

## Stack

| Tool | Version |
|------|---------|
| Java | 17 |
| Maven | 3.x |
| Playwright | 1.44.0 |
| TestNG | 7.9.0 |
| Jackson Databind | 2.17.0 |
| SLF4J Simple | 2.0.9 |
| dotenv-java | 3.0.0 |

---

## Project Structure

```
playwright-java-framework/
├── pom.xml
├── testng.xml
├── checkstyle.xml
├── .editorconfig
├── .gitignore
├── CLAUDE.md
│
├── src/main/java/com/automation/
│   ├── config/
│   │   ├── FrameworkConfig.java        # Singleton config loader (reads ENV → .properties)
│   │   ├── BrowserManager.java         # ThreadLocal Playwright/Browser/Context/Page lifecycle
│   │   └── GlobalSetupListener.java    # TestNG ITestListener — logging + failure screenshots
│   │
│   ├── ui/pages/
│   │   ├── BasePage.java               # Common navigation, click, fill, getText helpers
│   │   ├── LoginPage.java              # /login
│   │   ├── SecureAreaPage.java         # /secure
│   │   ├── CheckboxesPage.java         # /checkboxes
│   │   └── DropdownPage.java           # /dropdown
│   │
│   ├── api/
│   │   ├── clients/
│   │   │   ├── BaseApiClient.java      # Generic GET/POST/PUT/DELETE + JSON parse helpers
│   │   │   └── PostsApiClient.java     # CRUD for /posts (JSONPlaceholder)
│   │   └── models/
│   │       └── Post.java               # Jackson POJO for /posts resource
│   │
│   └── utils/
│       ├── auth/
│       │   └── AuthHelper.java         # Bearer + Basic auth header builders
│       └── helpers/
│           ├── WaitHelper.java         # waitForVisible, waitForHidden, waitForUrlContains
│           └── ScreenshotHelper.java   # Full-page screenshots → target/screenshots/
│
├── src/main/resources/
│   ├── config/
│   │   ├── dev.properties              # gitignored — local dev values
│   │   ├── staging.properties          # gitignored — staging values
│   │   └── example.properties          # safe to commit — empty keys as template
│   └── log4j2.xml
│
├── src/test/java/com/automation/
│   ├── ui/tests/
│   │   ├── BaseUITest.java             # @BeforeMethod/@AfterMethod browser lifecycle
│   │   ├── LoginTest.java
│   │   ├── CheckboxesTest.java
│   │   └── DropdownTest.java
│   └── api/tests/
│       ├── BaseApiTest.java            # @BeforeMethod/@AfterMethod APIRequestContext lifecycle
│       └── PostsApiTest.java
│
└── src/test/resources/
    └── testdata/
        └── users.json
```

---

## Architecture Decisions

### Thread Safety
`BrowserManager` uses `ThreadLocal` for every Playwright object. With `parallel="methods"` in
`testng.xml` each test method thread gets its own isolated Playwright, Browser, BrowserContext,
and Page. Never access `BrowserManager` objects across threads.

### Config Loading
`FrameworkConfig` is a double-checked singleton. It reads the `ENV` system property (default: `dev`)
and loads `src/main/resources/config/<env>.properties` from the classpath at startup.
Pass `-DENV=staging` to switch environments.

### Base Test Classes
- `BaseUITest` — browser is created and destroyed **per test method** via `@BeforeMethod` / `@AfterMethod`.
- `BaseApiTest` — `APIRequestContext` is created and destroyed **per test method** for thread safety.
  Each subclass `@BeforeMethod` must call `super.setUpApiContext()` first.

### Page Objects
All page objects extend `BasePage`, which pulls the thread-local `Page` from `BrowserManager`.
Never pass `Page` as a constructor argument — always let `BasePage` fetch it from `BrowserManager`.

### Failure Screenshots
`GlobalSetupListener.onTestFailure` calls `ScreenshotHelper.captureFailureScreenshot`.
Screenshots land in `target/screenshots/` with the pattern `FAIL_<testName>_<timestamp>.png`.

---

## Build & Run Commands

```bash
# Compile and package (skip tests)
mvn clean install -DskipTests

# Run all tests
mvn test

# Run only UI tests
mvn test -Dgroups=ui

# Run only API tests
mvn test -Dgroups=api

# Run against staging environment
mvn test -DENV=staging

# Run against staging, UI tests only
mvn test -DENV=staging -Dgroups=ui

# Generate Surefire HTML report
mvn surefire-report:report

# Resolve and verify dependencies
mvn dependency:resolve
```

---

## Environment Config Keys

| Key | Description |
|-----|-------------|
| `BASE_URL` | Base URL for UI tests |
| `API_BASE_URL` | Base URL for API tests |
| `API_USERNAME` | API basic-auth username |
| `API_PASSWORD` | API basic-auth password |
| `AUTH_TOKEN` | Bearer token for authenticated API calls |
| `BROWSER` | `chromium` / `firefox` / `webkit` |
| `HEADLESS` | `true` / `false` |

Copy `example.properties` to `dev.properties` or `staging.properties` and fill in values.
Neither `dev.properties` nor `staging.properties` is committed to git.

---

## Coding Conventions

- **Indentation**: 4 spaces (enforced by `.editorconfig` and `checkstyle.xml`)
- **Line length**: max 120 characters
- **Imports**: no wildcard imports
- **Javadoc**: required on all `public` methods and classes
- **Logging**: use the `log` field from `BasePage` / `BaseUITest` / `BaseApiTest` (SLF4J)
- **Assertions**: TestNG `Assert.*` only — no JUnit imports

### Adding a New Page Object
1. Create `src/main/java/com/automation/ui/pages/MyPage.java` extending `BasePage`.
2. Define locators as `private final Locator` fields in the constructor.
3. Expose public methods — no raw Playwright calls outside the page class.

### Adding a New API Client
1. Create `src/main/java/com/automation/api/clients/MyClient.java` extending `BaseApiClient`.
2. Use the inherited `get()`, `post()`, `put()`, `delete()`, and `parseResponse()` helpers.
3. Add a matching model POJO under `com/automation/api/models/` if needed.

### Adding a New Test Class
- UI: extend `BaseUITest`, annotate methods with `@Test(groups = "ui")`.
- API: extend `BaseApiTest`, override `setUpApiContext()` with `@BeforeMethod` calling `super`, annotate methods with `@Test(groups = "api")`.

---

## Target Applications

| Layer | URL |
|-------|-----|
| UI | https://the-internet.herokuapp.com |
| API | https://jsonplaceholder.typicode.com |

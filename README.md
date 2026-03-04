# e2e-test-automation-framework

> End-to-end BDD test automation framework built with Selenium 4, Cucumber 7, and Java — validated against the full shopping journey on an e-commerce website (BestBuy.com)

---

## ⚙️ Tech Stack

| Technology | Version | Role |
|---|---|---|
| Java | 11+ | Core language |
| Selenium WebDriver | 4.12.1 | Browser automation |
| Cucumber | 7.14.0 | BDD / Gherkin |
| WebDriverManager | 5.5.3 | Auto driver management |
| JUnit | 4.13.2 | Test runner |
| TestNG | 7.8.0 | Assertions |
| ExtentReports | 5.0.9 | HTML reporting |
| Maven | 3.x | Build & dependencies |

---

## 📁 Project Structure

```
e2e-test-automation-framework/
├── src/test/
│   ├── java/
│   │   ├── BrowserSetup/     # Multi-browser WebDriver init
│   │   ├── config/           # ConfigReader, ExtentManager
│   │   ├── pages/            # Page Object Model classes
│   │   ├── stepDefinitions/  # Cucumber step defs + Hooks
│   │   └── runner/           # TestRunner
│   └── resources/
│       ├── config.properties
│       └── Features/         # Gherkin feature files
└── pom.xml
```

---

## 🔧 Configuration

Edit `src/test/resources/config.properties`:

```properties
browser=chrome          # chrome | firefox | edge
environment=prod
prod.url=https://www.bestbuy.com
implicit.wait=10
page.load.timeout=30
```

---

## ▶️ Running Tests

```bash
# Full suite
mvn test

# Override browser
mvn test -Dbrowser=firefox

# Filter by tag
mvn test -Dcucumber.filter.tags="@Smoke"

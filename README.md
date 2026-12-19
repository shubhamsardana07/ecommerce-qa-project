# E-Commerce Application – Manual & Automation Testing

![CI](https://github.com/shubhamsardana07/ecommerce-qa-project/actions/workflows/ci.yml/badge.svg)

End-to-end QA project covering **manual, UI automation, API and database testing** for an e-commerce flow (login → products → cart → checkout).

| Layer | What is tested | Tools |
|---|---|---|
| Manual | 35+ test cases, test plan, traceability matrix, bug reports | Markdown / Excel |
| UI automation | Login, products & sorting, cart, checkout on [SauceDemo](https://www.saucedemo.com) | Java 17, Selenium WebDriver, TestNG, Maven, Page Object Model |
| API | Product and order (cart) operations on [DummyJSON](https://dummyjson.com) | REST Assured, Postman |
| Database | Orphan records, duplicate emails, totals vs line items, stock rules | SQL, JDBC, H2 |
| Reporting | Surefire/TestNG reports, screenshot on failure, GitHub Actions CI | Maven Surefire, GitHub Actions |

## Project structure
```
ecommerce-qa-project/
├── pom.xml                      Maven dependencies and plugins
├── testng.xml                   Suite: UI + API + DB tests
├── src/test/java/com/qa/ecommerce/
│   ├── base/        BaseTest, DriverManager      (browser setup/teardown)
│   ├── config/      ConfigReader                 (config.properties + -D overrides)
│   ├── pages/       LoginPage, ProductsPage, CartPage, CheckoutPage   (Page Object Model)
│   ├── tests/ui/    LoginTest, ProductsTest, CartTest, CheckoutTest
│   ├── tests/api/   ProductApiTest, OrderApiTest
│   ├── tests/db/    DatabaseValidationTest
│   └── utils/       TestListener, ScreenshotUtil, DbUtil
├── src/test/resources/          config.properties, db/schema.sql, db/seed.sql
├── sql/validation_queries.sql   Reusable data-validation and reporting queries
├── postman/                     Postman collection with test scripts
├── docs/                        Test plan, test cases, traceability matrix, bug reports
├── reports/screenshots/         Failure + bug screenshots
└── .github/workflows/ci.yml     Runs the suite on every push
```

## Prerequisites
- Java 17+
- Maven 3.9+
- Google Chrome (Selenium Manager downloads the matching driver automatically)

## How to run
```bash
# everything (UI + API + DB), visible browser
mvn test

# headless (what CI uses)
mvn test -Dheadless=true

# a single class
mvn test -Dtest=LoginTest

# generate an HTML report from the results
mvn surefire-report:report      # open target/site/surefire-report.html
```
Reports: `target/surefire-reports/` (TestNG + Surefire). Screenshots of failed UI tests: `reports/screenshots/`.

### Postman
Import `postman/ecommerce-api.postman_collection.json`, then run the collection (Runner). Each request has test scripts.

### SQL
`sql/validation_queries.sql` can be run on any SQL database that has the schema in `src/test/resources/db/schema.sql`. Checks 1–8 should return zero rows on healthy data.

## Test design highlights
- **Page Object Model** keeps locators out of tests; explicit waits, no `Thread.sleep`.
- **Data-driven** negative login tests via TestNG `@DataProvider`.
- **Screenshot on failure** through a TestNG listener.
- **DB tests run in a transaction that is rolled back**, so tests never affect each other.
- **Traceability:** every requirement maps to manual and automated cases (`docs/traceability-matrix.md`).

## Notes
- DummyJSON simulates writes: POST/PUT/DELETE return realistic responses but nothing is stored, so those tests verify the response only.
- The database is an in-memory H2 database modelling a typical shop, so the project runs with zero setup. To use MySQL/PostgreSQL, change the connection settings in `DbUtil`.
- The bug reports in `docs/bug-reports` describe SauceDemo's intentionally faulty `problem_user`. Re-verify them and add your own screenshots.

## Author
Shubham Sardana · QA Engineer · [LinkedIn](https://www.linkedin.com/in/shubham-sardana07/)

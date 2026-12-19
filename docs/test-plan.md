# Test Plan – E-Commerce Application

| Field | Detail |
|---|---|
| Project | E-Commerce Application – Manual & Automation Testing |
| Application under test (UI) | https://www.saucedemo.com (public practice site) |
| Application under test (API) | https://dummyjson.com (public practice API) |
| Database | Sample e-commerce schema (users, products, orders, order_items) on H2 |
| Prepared by | Shubham Sardana |

## 1. Objective
Verify that the core shopping journey – login, browse products, manage cart, checkout – works correctly through the UI, the API and the database.

## 2. Scope
**In scope:** Login/logout, product listing and sorting, cart add/remove, checkout form validation and order totals, product and order REST operations, order/stock data integrity.
**Out of scope:** Performance, security/penetration, payment gateway, cross-browser (Chrome only), mobile.

## 3. Test types and tools
| Type | Approach | Tool |
|---|---|---|
| Manual functional | Test cases in `docs/test-cases` | Browser, Excel/Markdown |
| UI automation | Page Object Model, data-driven | Java, Selenium WebDriver, TestNG, Maven |
| API | Automated + manual collection | REST Assured, Postman |
| Database | Data integrity & business-rule checks | SQL, JDBC |
| Defect tracking | Bug reports in `docs/bug-reports` | Markdown (Jira-style) |

## 4. Test environment
Windows/macOS/Linux, Chrome (latest), Java 17, Maven 3.9+.

## 5. Entry / exit criteria
- **Entry:** Application reachable, test data/credentials available, framework builds.
- **Exit:** All planned test cases executed, no open Critical/High defects, pass rate ≥ 95%.

## 6. Defect severity
| Severity | Meaning |
|---|---|
| Critical | Core flow blocked (cannot log in / cannot buy) |
| High | Major feature broken, no workaround |
| Medium | Feature impaired, workaround exists |
| Low | Cosmetic / minor |

## 7. Deliverables
Test plan, test cases, automation framework, Postman collection, SQL scripts, bug reports, execution reports (`target/surefire-reports`), failure screenshots (`reports/screenshots`).

## 8. Risks
Third-party sites may change or be unavailable; DummyJSON simulates writes (changes are not persisted), so create/update/delete are verified by response only.

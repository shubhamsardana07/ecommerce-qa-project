# Requirements Traceability Matrix

| Req ID | Requirement | Manual test cases | Automated test (class.method) |
|---|---|---|---|
| REQ-01 | User can log in with valid credentials | TC_LOGIN_001 | LoginTest.validLoginShowsProductsPage |
| REQ-02 | Invalid/locked users are rejected with a clear message | TC_LOGIN_002–006 | LoginTest.lockedOutUserSeesError, invalidCredentialsShowError |
| REQ-03 | User can log out | TC_LOGIN_007 | LoginTest.logoutReturnsToLoginPage |
| REQ-04 | Products are listed and sortable | TC_PROD_001–005 | ProductsTest.* |
| REQ-05 | User can add and remove cart items | TC_CART_001–004 | CartTest.* |
| REQ-06 | User can complete checkout | TC_CHK_001 | CheckoutTest.completePurchaseEndToEnd |
| REQ-07 | Checkout validates required fields | TC_CHK_003–005 | CheckoutTest.firstNameIsRequired, lastNameIsRequired, postalCodeIsRequired |
| REQ-08 | Order totals are calculated correctly | TC_CHK_002 | CheckoutTest.orderTotalIsItemTotalPlusTax |
| REQ-09 | Product data available through API | TC_API_001–007 | ProductApiTest.* |
| REQ-10 | Orders can be created/read/updated/cancelled through API | TC_API_101–105 | OrderApiTest.* |
| REQ-11 | Order data is stored consistently | TC_DB_001–009 | DatabaseValidationTest.* |

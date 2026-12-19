# BUG-003 – Last Name field does not accept input on checkout (problem_user)

> **Note:** Observed with SauceDemo's intentionally faulty `problem_user`. Re-verify and attach your own screenshot.

| Field | Value |
|---|---|
| Module | Checkout |
| Severity | Critical |
| Priority | P1 |
| Status | Open |
| Environment | Chrome (latest), https://www.saucedemo.com |

## Steps to reproduce
1. Log in as `problem_user` / `secret_sauce`
2. Add any product and open the cart, click Checkout
3. Type "Test" in First Name, "User" in Last Name, "142001" in Postal Code
4. Click Continue

## Expected result
All three fields keep what was typed and the user reaches the overview page.

## Actual result
Text typed into Last Name ends up in the wrong field or is lost, and checkout shows "Last Name is required", so the order cannot be completed.

## Attachments
`reports/screenshots/BUG-003.png` (add your screenshot)

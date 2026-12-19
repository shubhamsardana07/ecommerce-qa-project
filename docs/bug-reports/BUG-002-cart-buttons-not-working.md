# BUG-002 – "Add to cart"/"Remove" does not work for some products (problem_user)

> **Note:** Observed with SauceDemo's intentionally faulty `problem_user`. Re-verify and attach your own screenshot.

| Field | Value |
|---|---|
| Module | Cart |
| Severity | High |
| Priority | P1 |
| Status | Open |
| Environment | Chrome (latest), https://www.saucedemo.com |

## Steps to reproduce
1. Log in as `problem_user` / `secret_sauce`
2. Click "Add to cart" on several different products
3. Click "Remove" on the added products
4. Check the cart badge and button labels

## Expected result
Every product can be added and removed; the badge and button text update correctly.

## Actual result
For some products the button does not change state and/or the item cannot be removed, so the badge count is wrong.

## Attachments
`reports/screenshots/BUG-002.png` (add your screenshot)

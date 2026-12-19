# BUG-001 – All product images show the same wrong picture for problem_user

> **Note:** The practice site SauceDemo ships with intentionally faulty accounts. This report documents behaviour seen with `problem_user`. Re-verify it yourself and attach your own screenshot before publishing.

| Field | Value |
|---|---|
| Module | Products |
| Severity | Medium |
| Priority | P2 |
| Status | Open |
| Environment | Chrome (latest), https://www.saucedemo.com |

## Steps to reproduce
1. Open https://www.saucedemo.com
2. Log in as `problem_user` / `secret_sauce`
3. Look at the product images on the Products page

## Expected result
Each product shows its own image (backpack, bike light, etc.).

## Actual result
Products show an incorrect, identical image instead of their own.

## Attachments
`reports/screenshots/BUG-001.png` (add your screenshot)

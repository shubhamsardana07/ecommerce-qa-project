# Manual Test Cases – Checkout

**Pre-condition (all):** Logged in as `standard_user`, at least one item in the cart, on the cart page.

| ID | Title | Steps | Test data | Expected result | Priority | Automated |
|---|---|---|---|---|---|---|
| TC_CHK_001 | Complete purchase | Checkout → enter details → Continue → Finish | Test / User / 142001 | "Thank you for your order!" displayed | High | Yes |
| TC_CHK_002 | Totals calculation | Add Backpack + Bike Light, proceed to overview | Test / User / 142001 | Item total $39.98; Total = Item total + Tax | High | Yes |
| TC_CHK_003 | First name required | Leave first name blank, Continue | "" / User / 142001 | "Error: First Name is required" | High | Yes |
| TC_CHK_004 | Last name required | Leave last name blank, Continue | Test / "" / 142001 | "Error: Last Name is required" | High | Yes |
| TC_CHK_005 | Postal code required | Leave postal code blank, Continue | Test / User / "" | "Error: Postal Code is required" | High | Yes |
| TC_CHK_006 | Cancel on information page | Click Cancel | – | Returns to cart, items intact | Medium | No |
| TC_CHK_007 | Cancel on overview page | Click Cancel | – | Returns to Products page | Low | No |
| TC_CHK_008 | Cart cleared after order | Complete order, then open cart | – | Cart is empty | High | No |
| TC_CHK_009 | Special characters in fields | Enter `<script>` / symbols in name fields | – | Handled gracefully, no script executes | Medium | No |
| TC_CHK_010 | Overview lists correct items | Reach overview | – | Items, quantities and prices match the cart | High | No |

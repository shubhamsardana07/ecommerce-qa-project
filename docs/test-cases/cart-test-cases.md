# Manual Test Cases – Cart

**Pre-condition (all):** Logged in as `standard_user` with an empty cart.

| ID | Title | Steps | Expected result | Priority | Automated |
|---|---|---|---|---|---|
| TC_CART_001 | Add one item | Click "Add to cart" on Sauce Labs Backpack | Button changes to "Remove"; cart badge shows 1 | High | Yes |
| TC_CART_002 | Add multiple items | Add Backpack and Bike Light, open cart | Badge shows 2; both items listed | High | Yes |
| TC_CART_003 | Remove from cart page | Add 2 items, open cart, remove Backpack | Only Bike Light remains | High | Yes |
| TC_CART_004 | Empty cart | Open cart with nothing added | No items, no badge | Medium | Yes |
| TC_CART_005 | Remove from product page | Add item, click "Remove" on Products page | Badge disappears | Medium | No |
| TC_CART_006 | Cart persists across pages | Add item, go to a product detail page and back | Badge still shows 1 | Medium | No |
| TC_CART_007 | Continue shopping | In cart click "Continue Shopping" | Products page shown, cart contents unchanged | Low | No |

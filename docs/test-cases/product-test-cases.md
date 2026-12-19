# Manual Test Cases – Products

**Pre-condition (all):** Logged in as `standard_user`.

| ID | Title | Steps | Expected result | Priority | Automated |
|---|---|---|---|---|---|
| TC_PROD_001 | Product list | Open Products page | 6 products shown, each with name, description, price, image, button | High | Yes |
| TC_PROD_002 | Sort A–Z | Choose "Name (A to Z)" | Products ordered alphabetically | Medium | Yes |
| TC_PROD_003 | Sort Z–A | Choose "Name (Z to A)" | Products in reverse alphabetical order | Medium | Yes |
| TC_PROD_004 | Sort price low→high | Choose "Price (low to high)" | Prices ascending | Medium | Yes |
| TC_PROD_005 | Sort price high→low | Choose "Price (high to low)" | Prices descending | Medium | Yes |
| TC_PROD_006 | Product details | Click a product name | Detail page shows the same name, description and price | High | No |
| TC_PROD_007 | Back to products | On detail page click "Back to products" | Product list shown | Low | No |
| TC_PROD_008 | Images match products | Inspect each product image | Each image matches its product | Medium | No |

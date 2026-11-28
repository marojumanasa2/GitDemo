Feature: Search and place the order for products

@PlaceOrder
Scenario Outline: Search experience for product search in both and offers page

Given User is on Greenkart landing page
When User searched with Shortname <name> and extracted the actual name of product
And  Added "3" items of selected product to cart
Then User proceeds to checkout and validate the <name> items in checkout page
And Verify user has ability to enter promo code and place the order

Examples:
| name |
| Tom  |
| Beet |
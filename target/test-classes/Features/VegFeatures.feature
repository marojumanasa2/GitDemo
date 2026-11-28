Feature: Search and place the order for products

@OffersPage
Scenario Outline: Search experience for product search in both and offers page

Given User is on Greenkart landing page
When User searched with Shortname <name> and extracted the actual name of product
Then User searched for same Shortname <name> in offers page
And Validate product name in offers page matches with Landing page

Examples:
| name |
| tom  |
| beet |
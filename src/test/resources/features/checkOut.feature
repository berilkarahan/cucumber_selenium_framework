Feature:Place the order for Products

  @checkOut
  Scenario Outline: Search Experience for product search in both home and Offers Page
    Given User is on GreenCard Landing page
    When User searched with shortname <landingPageShortName> and extracted actual name of product
    And Added "3" items of the selected product to card
    Then User proceeds  to Checkout and validate the <name> items in checkout page
    And verify user has ability to enter promo code and place the order


    Examples:
      | landingPageShortName | name |
      | Tom                  | Tom  |

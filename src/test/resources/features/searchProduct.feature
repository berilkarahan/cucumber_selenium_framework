Feature: Search and Place the order for Products

  Scenario Outline: Search Experience for product search in both home and Offers Page
    Given User is on GreenCard Landing page
    When User searched with shortname <landingPageShortName> and extracted actual name of product
    Then User searched for <offersPageShortName>  shortname in offers page
    And validate product name in offers page matches with landing page

    Examples:
      | landingPageShortName | offersPageShortName |
      | Tom                  | Tom                 |
      | Pot                  | Pot                 |


Feature: validate BestBuy homepage

Background: user lands on homepage
  Given user calls BestBuy homepage
	When user selects "United States"
	Then user lands on homepage

Scenario: to validate Gift idea
	And validate Gift idea link
	
	
Scenario Outline: to validate product search
	Then user search for "<product>"
	And validates the search result as "<product>"
	Examples:
	|product|country|
	|shirts|united states|
	#|jeans|united states|
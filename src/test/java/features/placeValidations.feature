Feature: Validating Place API's

Scenario: Verify if place is being successfully added using AddPlaceAPI
	Given Add Place Playload
	When user calls "addPlaceAPI" with Post https method
	Then the API call got success with the status code 200
	And "status" in response body is "OK"
	And "scope" in response body is "APP"
	  
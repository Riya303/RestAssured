Feature: Validating place APIs

  @AddPlace @Regression
  Scenario Outline: Verify if place is successfully added using Addplace API
    Given Add place Payload with "<name>", "<language>" and "<address>"
    When User calls "AddPlaceAPI" with "Post" http request
    Then the API call is success with status code 200
    And "status" in response body is "OK"
    And "scope" in response body is "APP"
    And verify place_id created maps to "<name>" using "getPlaceAPI"

    Examples:
      | name  | language | address      |  |
      | Neel  | French   | PujaNavratna |  |
      | Punit | Hindi    | Jhansi       |  |

@DeletePlace
    Scenario: Verify deletePlace functionality is working
      Given DeletePlace payload
      When User calls "deletePlaceAPI" with "Delete" http request
      Then the API call is success with status code 200
      And "status" in response body is "OK"
      And verify place_id not present using "getPlaceAPI"

@Oauth2.0
  Scenario: Validate oauth2 token
    Given User extracts code through selenium
    When user calls getAccessToken with "Post" http request
    When user calls actual request
    Then user is authenticated
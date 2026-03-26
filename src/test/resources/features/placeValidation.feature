Feature: Validating Place API's


@AddPlace
Scenario Outline: Verify if Place is bring Succesfullu added using AddPlaceAPI

Given Add Place Payload "<name>" "<language>" "<address>"
When user calls "AddPlaceAPI" with "Post" http request
Then the API call got success with status code 200
And "status" in response body id "OK"
And "scope" in response body id "APP"
And  verify place_Id created maps to "<name>" using "GetPlaceAPI"

Examples: 
  |name    | language    | address |
  |AAhouse | English-IND | Paradavillage |
  #|BBhouse | Pakisthan-Paack| Hyderabad-Hyd |
  
  @DeletePlace
  Scenario: Verify if Delete Place functionality is working
  
  Given DeletePlace payload
  When user calls "deletePlaceAPI" with "POST" http request 
  Then the API call got success with status code 200
  And "status" in response body id "OK"
  
  




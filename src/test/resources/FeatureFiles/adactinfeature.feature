Feature: Adactin Hotel Booking
@smoke
Scenario: Login to the application
  Given User launch the application using given URL
  When user enters the username And user enters the password
  And user clicks the login button
  Then home page is displayed



  When user selects the location
  And user selects the hotel
  And user selects the room type
  And user selects the number of rooms
  And user selects the check-in date
  And user selects the check-out date
  And user selects the adults count
  And user selects the child count
  Then user clicks the search button



  When user clicks the checkbox
  Then user clicks continue

  When user enters first name
  And user enters last name
  And user enters address
  And user enters credit card number
  And user enters the credit card type
  And user enters credit card expiry month
  And user enters credit card expiry year
  And user enters credit card CVV
  Then user clicks the book now button



  Then user clicks My Itinerary

  Then user clicks logout
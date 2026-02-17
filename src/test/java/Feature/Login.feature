Feature:
  RhaulShetty Academy website practice

  Scenario:
    Login in RaulShetty Academy website

    Given User should navigate to the URL
    And User enters username"leo" and password"rahulshettyacademy"
    And User check two checkboxes
    When user clicks sign in
    Then Login successfull

  Scenario:
  Failure Login in RaulShetty Academy website

    Given User should navigate to the URL
    And User enters username"leo" and password"lol"
    And User check two checkboxes
    When user clicks sign in
    Then Login failed

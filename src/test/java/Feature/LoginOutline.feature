Feature:
  Rahulshettylogin practice with Sceanrio outline


  Scenario Outline:
    Rahulshetty login

    Given User should navigate to the URL
    And User enters username"<username>" and password"<password>"
    And User check two checkboxes
    When user clicks sign in
    Then Login successfull

    Examples:
    | username | password           |
    | Leo      | rahulshettyacademy |
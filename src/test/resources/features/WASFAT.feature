Feature: WASFAT Login and Basic Functionality

  @WS001
  Scenario Outline:TestCase Id "<TCID>" Login into WASFAT with valid user credentials
    Given Open WASFAT application on suitable platform
    When User enter "<username>" and "<password>" and click on Login
    Then User should successfully login into WASFAT

    Examples:
      | TCID  | username | password   |
      | TC001 | Soumya   | Krishna_05 |

  #@AB1
 # Scenario Outline:TestCase:"<TCID>"Test Newtour website with Multiple credenetials
  #  Given Open the browser and open application
  #  When user enter "<username>" and "<password>"
  #  Then user should be successfully login into Application

  #  Examples:
  #    | TCID | username | password |
  #    | TC1  | mercury  | mercury  |
   #   | TC2  | mercury  | mercury  |
  #    | TC3  | mercury | mercury  |
      #| TC4  | mercury  | mercury |


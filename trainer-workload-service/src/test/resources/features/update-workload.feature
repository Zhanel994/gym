Feature: Update trainer workload

  Scenario: Increase trainer workload after receiving training
    Given trainer "Michael.Jordan" has no workload
    When training workload message is received with duration 60
    Then trainer workload should be 60

  Scenario: Add multiple trainings to trainer workload
    Given trainer "Michael.Jordan" has workload 60
    When training workload message is received with duration 30
    Then trainer workload should be 90

  Scenario: Remove workload after deleting training
    Given trainer "Michael.Jordan" has workload 60
    When delete workload message is received with duration 60
    Then trainer workload should be 0

  Scenario: Workload cannot become negative
    Given trainer "Michael.Jordan" has workload 30
    When delete workload message is received with duration 60
    Then trainer workload should be 0
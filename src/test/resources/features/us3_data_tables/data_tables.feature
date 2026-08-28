@Epic:3-DataHandling @US:3_DataTables
Feature: US3_DataTables

  @TC:30
  Scenario: US3_DataTables - Verify the table columns
    Given the user is on the data tables page
    Then the table columns are:
      | Name | Position | Office | Age | Start date | Salary |

  @TC:31
  Scenario: US3_DataTables - Filter the table and verify the results
    Given the user is on the data tables page
    When the user filters the table by "Software"
    Then the table shows 6 rows
    And the table columns are:
      | Name | Position | Office | Age | Start date | Salary |
    And every row contains the word "Software"
    And the Age column is right aligned

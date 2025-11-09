Feature: Validate OpenLibrary Author API

  Scenario: Fetch author details and validate fields
    Given the OpenLibrary API endpoint
    When I send a GET request to "/authors/OL1A.json"
    Then the response should contain "personal_name" as "Sachi Rautroy"
    And the response should contain "alternate_names" with "Yugashrashta Sachi Routray"

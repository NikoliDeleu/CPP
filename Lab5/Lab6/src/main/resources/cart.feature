Feature: Gestionarea coșului de cumpărături

  Scenario: Adăugarea unui produs în coș
    Given browserul este deschis
    When deschid pagina "womens"
    And selectez primul produs
    And adaug produsul în coș
    Then cantitatea din coș crește la 1

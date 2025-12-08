Feature: Women Page

  Scenario: Verificarea produselor din pagina Women
    Given browserul este deschis
    When deschid pagina Women
    Then sunt afisate minim 1 produs

  Scenario: Navigare la pagina unui produs
    Given browserul este deschis
    When deschid pagina Women
    And selectez primul produs
    Then pagina produsului este afisata

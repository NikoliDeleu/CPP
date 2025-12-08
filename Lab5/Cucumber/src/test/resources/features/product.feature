Feature: Product Page

  Scenario: Verificarea informatiilor unui produs
    Given browserul este deschis
    When deschid pagina Women
    And selectez primul produs
    Then numele produsului este afisat
    And pretul produsului este afisat
    And butonul Add to Cart este afisat

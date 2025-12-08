Feature: Verificarea homepage-ului pentru produse

  Scenario: Afișarea produselor pe pagina Womens
    Given browserul este deschis
    When deschid pagina "womens"
    Then produsele sunt afișate pe homepage

  Scenario: Afișarea produselor pe pagina Mens
    Given browserul este deschis
    When deschid pagina "mens"
    Then produsele sunt afișate pe homepage

  Scenario: Navigare la pagina Contact din meniul de sus
    Given browserul este deschis
    When deschid pagina "womens"
    And navighez la pagina "Contact"
    Then pagina Contact este deschisă

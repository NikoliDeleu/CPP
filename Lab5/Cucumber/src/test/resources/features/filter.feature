Feature: Product Filtering

  Scenario: Filtrare produse dupa categorie
    Given browserul este deschis
    When deschid pagina Women
    And selectez categoria "Shoes"
    Then toate produsele afisate sunt din categoria "Shoes"

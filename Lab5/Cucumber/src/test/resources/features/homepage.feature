Feature: Home Page

  Scenario: Verificarea titlului paginii Home
    Given browserul este deschis
    When deschid pagina principala
    Then titlul paginii este "Home"

  Scenario: Verificarea butoanelor din meniu
    Given browserul este deschis
    When deschid pagina principala
    Then meniul contine optiunea "Women"
    And meniul contine optiunea "Men"
    And meniul contine optiunea "Contact"

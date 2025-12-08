Feature: Responsive Menu

  Scenario: Afisarea meniului pe ecrane mici
    Given browserul este deschis
    When redimensionez fereastra la 400x800
    Then meniul mobil este afisat

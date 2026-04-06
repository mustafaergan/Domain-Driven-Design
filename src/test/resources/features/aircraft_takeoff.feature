Feature: Aircraft kalkis kurallari
  Ucagin guvenli sekilde kalkis yapmasi icin is kurallari uygulanir

  Scenario: Tum sartlar saglandiginda kalkis basarili olur
    Given yakit seviyesi 70
    And kapilar kapali
    And hava durumu uygun
    When ucak kalkis yapmayi dener
    Then kalkis basarili olmali

  Scenario: Yakit yetersiz oldugunda kalkis engellenir
    Given yakit seviyesi 40
    And kapilar kapali
    And hava durumu uygun
    When ucak kalkis yapmayi dener
    Then kalkis engellenmeli

  Scenario: Kapilar acik oldugunda kalkis engellenir
    Given yakit seviyesi 70
    And kapilar acik
    And hava durumu uygun
    When ucak kalkis yapmayi dener
    Then kalkis engellenmeli

  Scenario: Hava durumu uygun olmadiginda kalkis engellenir
    Given yakit seviyesi 70
    And kapilar kapali
    And hava durumu uygun degil
    When ucak kalkis yapmayi dener
    Then kalkis engellenmeli

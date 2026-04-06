# DDD Havacilik Sistemi

Bu proje Domain-Driven Design yaklasimi ile ucagin kalkis kurallarini domain katmaninda yonetmek icin duzenlendi.

## 1) Domain Modeli (Kisa Aciklama)

- Aggregate Root: Aircraft
	- Kalkis kararini veren ana entity'dir.
	- Is kurallari Aircraft.takeOff() icinde calisir.
- Value Object: Fuel, DoorStatus, Weather
	- Fuel: yakit seviyesi ve minimum kalkis kontrolu.
	- DoorStatus: kapi acik/kapali bilgisi.
	- Weather: hava durumunun kalkisa uygunlugu.
- Domain Exception:
	- DomainValidationException: girdi dogrulama hatalari.
	- TakeOffNotAllowedException: kalkis kurali ihlallerinde firlatilir.
- Application Layer:
	- AircraftApplicationService: use-case akisini basitce yonetir ve domain davranisini tetikler.

## 2) Kod Yapisi

### Domain Layer

- Aggregate Root:
	- src/main/java/com/example/ddd/domain/model/Aircraft.java
- Value Object'ler:
	- src/main/java/com/example/ddd/domain/model/Fuel.java
	- src/main/java/com/example/ddd/domain/model/DoorStatus.java
	- src/main/java/com/example/ddd/domain/model/Weather.java
- Durum modeli:
	- src/main/java/com/example/ddd/domain/model/AircraftStatus.java
- Exception'lar:
	- src/main/java/com/example/ddd/domain/exception/DomainValidationException.java
	- src/main/java/com/example/ddd/domain/exception/TakeOffNotAllowedException.java

### Application Layer

- src/main/java/com/example/ddd/application/AircraftApplicationService.java

### Uygulama Giris Sinifi

- src/main/java/com/example/ddd/DddApplication.java

## 3) Is Kurallari

- Yakit seviyesi minimum 50 olmali
- Kapilar kapali olmali
- Hava durumu uygun olmali
- Kurallardan biri saglanmazsa kalkis engellenir ve anlamli exception firlatilir

## 4) Kalite ve Guvenlik Notlari

- Null kontrolu: Objects.requireNonNull ve constructor validasyonlari kullanildi.
- Magic number: minimum yakit sabiti Fuel.MIN_TAKE_OFF_LEVEL ile tanimlandi.
- Immutable Value Object: Fuel, DoorStatus, Weather final ve degistirilemez tasarlandi.
- Anlamli exception mesajlari: domain ihlali nedenleri acik metinle doner.

## 5) Testler

- Domain testi:
	- src/test/java/com/example/ddd/domain/model/AircraftDomainTest.java
- Application testi:
	- src/test/java/com/example/ddd/application/AircraftApplicationServiceTest.java

Test komutu:

		mvn test

## Kisa Ozet

Proje DDD yapisina cevrildi, tum isimlendirme com.example.ddd olacak sekilde duzenlendi ve kalkis kurallari anemic modelden cikarilarak dogrudan Aircraft aggregate root icine tasindi.

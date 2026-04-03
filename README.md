# Sistem Gestiune Spital (JavaFX, Hibernate ORM & HikariCP)

O aplicație simplă pentru administrarea secțiilor și a pacienților dintr-un spital, dezvoltată în **JavaFX**, care utilizează **Hibernate ORM** pentru persistența datelor și **HikariCP** pentru gestionarea eficientă a conexiunilor la baza de date.

---

## 1. Arhitectura și Tehnologii Folosite

* **Interfață Grafică:** JavaFX (cu FXML)
* **ORM (Object-Relational Mapping):** Hibernate Core 6.4
* **Connection Pool:** HikariCP
* **Bază de date:** PostgreSQL

Față de versiunea anterioară (care folosea JDBC pur), această aplicație mapează direct clasele Java (`Sectie`, `Pacient`) la tabelele din baza de date și folosește un grup de conexiuni (pool) pentru a reduce latența la interogări.

---

## 2. Cum se configurează baza de date

Datorită Hibernate, **nu mai este nevoie să rulați scripturi SQL manuale** pentru crearea tabelelor. ORM-ul este configurat să le genereze automat pe baza entităților Java.

1.  Deschideți **pgAdmin** (sau orice alt client PostgreSQL).
2.  Creați o bază de date nouă, complet goală, numită exact: `Spital`.

---

## 3. Cum se configurează conexiunea

Credențialele nu mai sunt hardcodate în codul sursă. Toate setările bazei de date și ale Connection Pool-ului se află într-un singur fișier de configurare.

1.  În proiectul dumneavoastră, navigați la `src/main/resources/hibernate.cfg.xml`.
2.  Găsiți și modificați următoarele proprietăți cu numele de utilizator și parola serverului local PostgreSQL:

```xml
<property name="connection.username">postgres</property>
<property name="connection.password">parola_ta_aici</property>
```
---

## 4. Cum se rulează aplicația (din IntelliJ IDEA)

Proiectul folosește **Gradle** pentru managementul dependențelor.

1.  **Deschiderea proiectului:** Din IntelliJ, alegeți `File -> Open` și selectați folderul principal al proiectului (cel care conține `build.gradle`).
2.  **Sincronizarea Gradle:** Permiteți IDE-ului să descarce bibliotecile necesare (Hibernate, PostgreSQL, JavaFX). Verificați că aveți un **JDK** setat din `File -> Project Structure`.
3.  **Pornirea aplicației:**
    * Navigați în structura proiectului la `src/main/java/org/Main.java`.
    * Faceți click-dreapta pe fișier și selectați **Run 'Main.main()'**.

La prima rulare, Hibernate va detecta baza de date goală și va crea automat tabelele `Sectii` și `Pacienti` (datorită proprietății `hbm2ddl.auto=update`). După ce interfața grafică pornește, puteți începe să adăugați date.
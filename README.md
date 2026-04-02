# Sistem Gestiune Spital (JavaFX)

O aplicație simplă pentru administrarea secțiilor și a pacienților dintr-un spital, dezvoltată în JavaFX și conectată la o bază de date PostgreSQL.

---

##  1. Cum se configurează baza de date

Aplicația folosește **PostgreSQL**. Urmați acești pași pentru a pregăti mediul:

1. Deschideți **pgAdmin** (sau orice alt utilitar pentru PostgreSQL).
2. Creați o bază de date nouă numită `Spital`.
3. Deschideți un **Query Tool** pe baza de date nou creată și rulați următorul script pentru a genera tabelele:

```sql
CREATE TABLE Sectii (
    id SERIAL PRIMARY KEY,
    nume VARCHAR(100) NOT NULL,
    capacitate INTEGER NOT NULL
);

CREATE TABLE Pacienti (
    id SERIAL PRIMARY KEY,
    nume VARCHAR(100) NOT NULL,
    varsta INTEGER,
    data_internarii DATE DEFAULT CURRENT_DATE,
    id_sectie INTEGER REFERENCES Sectii(id) ON DELETE CASCADE
);
```

---

## 2. Cum se configurează conexiunea la baza de date

Conexiunea la baza de date este realizată direct în cod, în fișierul `HospitalController.java`. 

1. Deschideți clasa `HospitalController` în editorul dumneavoastră.
2. Căutați linia unde este inițializat obiectul `HospitalDAO` (de obicei la nivelul clasei, printre atribute).
3. Modificați parametrii pentru utilizator (`postgres`) și parolă (`parola_ta`) cu datele de conectare de pe sistemul local:

```java
HospitalDAO dao = new HospitalDAO("jdbc:postgresql://localhost:5432/Spital", "postgres", "parola_ta");
```

---

## 3. Cum se rulează aplicația (din IntelliJ IDEA)

Deoarece proiectul folosește **Gradle**, procesul de configurare este automatizat. Urmați acești pași:

1. **Deschiderea proiectului:** Din IntelliJ, alegeți `File -> Open` și selectați folderul proiectului (cel care conține fișierul `build.gradle`).
2. **Sincronizarea Gradle:** * IntelliJ va detecta automat fișierul `build.gradle` și va începe să descarce dependențele necesare.
3. **Setarea JDK-ului:** Navigați la `File -> Project Structure -> Project` și asigurați-vă că este selectat un **JDK**.
4. **Pornirea aplicației:** 
    * Localizați clasa `Main` în structura proiectului (`src/main/java/org/Main.java`).
    * Faceți click dreapta pe ea și selectați **Run 'Main.main()'**.
    * *Alternativ:* Din panoul Gradle (dreapta), navigați la `Tasks -> application -> run` și dați dublu-click.ick dreapta pe numele clasei sau pe metoda `main` și selectați **Run**.
# QVIZ – Adatvezérelt JavaFX Kvízalkalmazás

A **QVIZ** egy JavaFX és MySQL alapú asztali kvízalkalmazás, amely kategóriákba rendezett kérdésekkel, időzített játékmóddal, toplistával, beállításokkal és beépített adminisztrátori felülettel rendelkezik.

---

## Főbb funkciók

- **Főmenü:** Profil- és kategóriaválasztás (vagy *Összes kategória* mód).
- **Játéktér:** Visszaszámláló időzítő, valós idejű pontszámítás, azonnali visszajelzés a válaszokra.
- **Toplista:** A legjobb elért pontszámok megjelenítése az adatbázisból.
- **Beállítások:** Nehézségi szint, kérdésszám, hangerő és sötét mód konfigurálása.
- **Adminisztrátori felület:** Új kategóriák felvétele, kérdések hozzáadása és törlése ID alapján.

---

## Követelmények

- **Java JDK:** OpenJDK23
- **Apache Maven:** 3.8+ 
- **MySQL szerver:** XAMPP vagy MySQL Server 8.0+

---

## Adatbázis beállítása

1. Indítsd el a helyi MySQL szervert (pl. XAMPP Control Panelben a **MySQL** modult).
2. Nyisd meg a phpMyAdmin vagy MySQL Workbench felületet.
3. Hozd létre a `quiz_db` adatbázist, majd importáld a repó gyökerében található `quiz_db.sql` fájlt.
4. Szükség esetén ellenőrizd a kapcsolati adatokat a következő fájlban:
   `qvizMainProject/src/main/java/org/nye/qvizmainproject/database/DatabaseConnection.java`
   - **URL:** `jdbc:mysql://localhost:3306/quiz_db`
   - **Felhasználó:** `root`
   - **Jelszó:** `""` *(XAMPP alapértelmezés szerint üres)*

---

## Telepítés és futtatás

### 1. Futtatás parancssorból (Maven Wrapperrel)

Lépj be a Maven projekt mappájába, majd indítsd el a JavaFX plugint:

**Windows (PowerShell / CMD):**
```bash
cd qvizMainProject
.\mvnw.cmd clean javafx:run

-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Gép: 127.0.0.1
-- Létrehozás ideje: 2026. Dec 10. 11:18
-- Kiszolgáló verziója: 10.4.32-MariaDB
-- PHP verzió: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Adatbázis: `quiz_db`
--

-- --------------------------------------------------------

--
-- Tábla szerkezet ehhez a táblához `categories`
--

CREATE TABLE `categories` (
  `id` int(11) NOT NULL,
  `name` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_hungarian_ci;

--
-- A tábla adatainak kiíratása `categories`
--

INSERT INTO `categories` (`id`, `name`) VALUES
(4, 'Biológia'),
(2, 'Informatika'),
(3, 'Matematika'),
(1, 'Történelem');

-- --------------------------------------------------------

--
-- Tábla szerkezet ehhez a táblához `game_records`
--

CREATE TABLE `game_records` (
  `id` int(11) NOT NULL,
  `profile_id` int(11) NOT NULL,
  `category_id` int(11) DEFAULT NULL,
  `score` int(11) NOT NULL,
  `timer_mode` varchar(30) NOT NULL,
  `duration_seconds` int(11) NOT NULL DEFAULT 0,
  `played_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_hungarian_ci;

--
-- A tábla adatainak kiíratása `game_records`
--

INSERT INTO `game_records` (`id`, `profile_id`, `category_id`, `score`, `timer_mode`, `duration_seconds`, `played_at`) VALUES
(1, 2, 1, 800, 'PER_QUESTION', 42, '2026-12-02 19:33:28'),
(2, 2, 2, 1450, 'PER_QUESTION', 35, '2026-12-02 19:33:28'),
(3, 3, NULL, 3, 'STANDARD', 15, '2026-12-10 10:08:41');

-- --------------------------------------------------------

--
-- Tábla szerkezet ehhez a táblához `profiles`
--

CREATE TABLE `profiles` (
  `id` int(11) NOT NULL,
  `username` varchar(50) NOT NULL,
  `password` varchar(100) NOT NULL,
  `is_admin` tinyint(1) NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_hungarian_ci;

--
-- A tábla adatainak kiíratása `profiles`
--

INSERT INTO `profiles` (`id`, `username`, `password`, `is_admin`) VALUES
(1, 'admin', '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9', 1),
(2, 'teszt_jatekos', '03ac674216f3e15c761ee1a5e255f067953623c8b388b4459e13f978d7c846f4', 0),
(3, 'Marijo', '03ac674216f3e15c761ee1a5e255f067953623c8b388b4459e13f978d7c846f4', 0);

-- --------------------------------------------------------

--
-- Tábla szerkezet ehhez a táblához `profile_settings`
--

CREATE TABLE `profile_settings` (
  `profile_id` int(11) NOT NULL,
  `font_size` varchar(20) NOT NULL DEFAULT 'NORMAL',
  `default_timer_mode` varchar(30) NOT NULL DEFAULT 'PER_QUESTION'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_hungarian_ci;

--
-- A tábla adatainak kiíratása `profile_settings`
--

INSERT INTO `profile_settings` (`profile_id`, `font_size`, `default_timer_mode`) VALUES
(1, 'NORMAL', 'PER_QUESTION'),
(2, 'NORMAL', 'PER_QUESTION');

-- --------------------------------------------------------

--
-- Tábla szerkezet ehhez a táblához `questions`
--

CREATE TABLE `questions` (
  `id` int(11) NOT NULL,
  `category_id` int(11) NOT NULL,
  `question_text` varchar(255) NOT NULL,
  `answer_a` varchar(150) NOT NULL,
  `answer_b` varchar(150) NOT NULL,
  `answer_c` varchar(150) NOT NULL,
  `answer_d` varchar(150) NOT NULL,
  `correct_index` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_hungarian_ci;

--
-- A tábla adatainak kiíratása `questions`
--

INSERT INTO `questions` (`id`, `category_id`, `question_text`, `answer_a`, `answer_b`, `answer_c`, `answer_d`, `correct_index`) VALUES
(1, 1, 'Melyik évben süllyedt el a Titanic?', '1910', '1912', '1914', '1920', 1),
(2, 2, 'Mit jelent a GUI rövidítés?', 'General Utility Interface', 'Graphical User Interface', 'Global User Integration', 'Graphics Unit Identifier', 1),
(3, 3, 'Mit jelent geometriailag és algebrai szempontból, hogy egy négyzetes A mátrix determinánsa nulla (\\det(A) = 0)?', 'A leképezés „összenyomja” a teret (csökkenti a dimenziót), és nem invertálható.', 'A leképezés kizárólag $90^\\circ$-os forgatást végez, és megtartja a térfogatot.', 'A mátrixhoz tartozó egyenletrendszernek mindig pontosan egy megoldása van.', 'A mátrix összes eleme nulla, ezért a rangja is nulla.', 0),
(4, 3, 'Miért nem elég önmagában a $f\'(x_0) = 0$ feltétel ahhoz, hogy $x_0$ lokális szélsőérték legyen?', 'Mert a derivált csak zárt intervallumon értelmezhető.', 'Mert $f\'(x_0) = 0$ mellett lehet ott inflexiós pont is (például $f(x) = x^3$ esetén $x = 0$-nál).', 'Mert szélsőérték csak ott lehet, ahol a függvény nem folytonos.', 'Mert a második derivált nulla értéke mindig lokális maximumot jelent.', 1),
(5, 3, 'Miért nem jelenti két valószínűségi változó korrelálatlansága automatikusan a függetlenségüket?', 'Mert a korreláció csak a lineáris kapcsolatot méri, nemlineáris kapcsolat fennállhat.', 'Mert a független változók korrelációja mindig 1.', 'Mert korrelálatlanság csak folytonos eloszlásoknál létezik.', 'Mert a korreláció csak a várható értékek összegét vizsgálja.', 0),
(6, 3, 'Mikor hamis a matematikai logikában az A \\Rightarrow B (ha A, akkor B) implikáció?', 'Csak akkor, ha $A$ igaz és $B$ hamis.', 'Mindig, ha $A$ hamis és $B$ igaz.', 'Akkor, ha $A$ és $B$ is hamis.', 'Csak akkor, ha $A$ és $B$ is igaz.', 0),
(7, 3, 'Mely tulajdonságok teljesülése szükséges és elégséges ahhoz, hogy egy halmazbeli reláció ekvivalenciareláció legyen?', 'Reflexivitás, szimmetria, tranzitivitás.', 'Reflexivitás, antiszimmetria, tranzitivitás.', 'Szimmetria, irreflexivitás, totalitás.', 'Tranzitivitás, szurjektivitás, injektivitás.', 0),
(9, 1, 'Melyik évben volt a mohácsi csata?', '1241', '1456', '1526', '1686', 2),
(10, 1, 'Ki volt Magyarország első királya?', 'Szent László', 'Szent István', 'Könyves Kálmán', 'Géza fejedelem', 1),
(11, 1, 'Melyik napon tört ki a pesti forradalom 1848-ban?', 'március 15.', 'október 6.', 'augusztus 20.', 'október 23.', 0),
(12, 1, 'Ki volt az Amerikai Egyesült Államok első elnöke?', 'Thomas Jefferson', 'Abraham Lincoln', 'John Adams', 'George Washington', 3),
(13, 1, 'Melyik évben ért véget a második világháború Európában?', '1918', '1939', '1945', '1956', 2),
(14, 1, 'Melyik évben omlott le a berlini fal?', '1961', '1989', '1991', '1975', 1),
(15, 1, 'Ki érte el Amerika partjait 1492-ben?', 'Kolumbusz Kristóf', 'Vasco da Gama', 'Magellán Ferdinánd', 'Amerigo Vespucci', 0),
(16, 1, 'Melyik városban áll a Colosseum?', 'Athén', 'Karthágó', 'Róma', 'Alexandria', 2),
(17, 1, 'Melyik békeszerződés zárta le Magyarország számára az első világháborút?', 'versailles-i', 'párizsi', 'westfáliai', 'trianoni', 3),
(18, 1, 'Melyik magyar király nevéhez fűződik a fekete sereg?', 'Hunyadi Mátyás', 'IV. Béla', 'Nagy Lajos', 'Károly Róbert', 0),
(19, 2, 'Mit jelent a CPU rövidítés?', 'Central Processing Unit', 'Computer Personal Unit', 'Central Program Utility', 'Core Power Unit', 0),
(20, 2, 'Hány bitből áll egy bájt?', '4', '8', '16', '32', 1),
(21, 2, 'Melyik NEM programozási nyelv?', 'Java', 'Python', 'HTML', 'C#', 2),
(22, 2, 'Mennyi a kettes számrendszerbeli 1010 értéke tízes számrendszerben?', '8', '12', '5', '10', 3),
(23, 2, 'Melyik adatszerkezet működik LIFO (utolsóként be, elsőként ki) elven?', 'sor', 'verem', 'láncolt lista', 'hasítótábla', 1),
(24, 2, 'Mit jelent az SQL rövidítés?', 'Simple Query Logic', 'Structured Query Language', 'System Quality Layer', 'Sequential Query List', 1),
(25, 2, 'Melyik protokollal töltődnek be titkosítva a weboldalak?', 'FTP', 'SMTP', 'HTTPS', 'Telnet', 2),
(26, 2, 'Mennyi a bináris keresés időbonyolultsága rendezett tömbben?', 'O(n)', 'O(n²)', 'O(1)', 'O(log n)', 3),
(27, 2, 'Melyik OOP alapelv jelenti az adatok elrejtését a külvilág elől?', 'Egységbezárás', 'Öröklődés', 'Polimorfizmus', 'Absztrakció', 0),
(28, 2, 'Melyik JavaFX osztály jelöli az alkalmazás ablakát?', 'Scene', 'Node', 'Pane', 'Stage', 3),
(29, 3, 'Mennyi 7 · 8?', '54', '56', '63', '48', 1),
(30, 3, 'Mennyi a 144 négyzetgyöke?', '12', '14', '11', '16', 0),
(31, 3, 'Hány fok egy háromszög belső szögeinek összege?', '90°', '360°', '180°', '270°', 2),
(32, 3, 'Mennyi 2 a 10. hatványon?', '512', '1000', '2048', '1024', 3),
(33, 3, 'Melyik szám prím?', '21', '27', '29', '33', 2),
(34, 3, 'Mennyi a π értéke két tizedesjegyre kerekítve?', '3,14', '3,41', '3,12', '3,16', 0),
(35, 3, 'Mennyi x értéke, ha 3x + 5 = 20?', '3', '5', '15', '25/3', 1),
(36, 3, 'Mekkora egy 5 cm oldalú négyzet területe?', '20 cm²', '10 cm²', '25 cm²', '15 cm²', 2),
(37, 3, 'Mi az f(x) = x² függvény deriváltja?', 'x', 'x²/2', '2', '2x', 3),
(38, 3, 'Hány éle van egy kockának?', '12', '6', '8', '24', 0),
(39, 4, 'Melyik sejtalkotót nevezik a sejt erőművének?', 'sejtmag', 'riboszóma', 'mitokondrium', 'Golgi-készülék', 2),
(40, 4, 'Hány kromoszóma van egy egészséges ember testi sejtjében?', '46', '23', '48', '44', 0),
(41, 4, 'Melyik szerv termeli az inzulint?', 'máj', 'hasnyálmirigy', 'vese', 'pajzsmirigy', 1),
(42, 4, 'Melyik gáz szabadul fel a fotoszintézis során?', 'szén-dioxid', 'nitrogén', 'hidrogén', 'oxigén', 3),
(43, 4, 'Melyik vércsoport az általános véradó?', 'AB Rh+', 'A Rh-', '0 Rh-', 'B Rh+', 2),
(44, 4, 'Melyik bázis NEM fordul elő a DNS-ben?', 'adenin', 'uracil', 'guanin', 'timin', 1),
(45, 4, 'Hány üregből áll az emberi szív?', '4', '2', '3', '6', 0),
(46, 4, 'Ki dolgozta ki a természetes szelekción alapuló evolúcióelméletet?', 'Gregor Mendel', 'Louis Pasteur', 'Carl Linné', 'Charles Darwin', 3),
(47, 4, 'Melyik az emberi test legnagyobb szerve?', 'máj', 'bőr', 'tüdő', 'agy', 1),
(48, 4, 'Melyik állat emlős?', 'delfin', 'cápa', 'pingvin', 'krokodil', 0);

--
-- Indexek a kiírt táblákhoz
--

--
-- A tábla indexei `categories`
--
ALTER TABLE `categories`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `name` (`name`);

--
-- A tábla indexei `game_records`
--
ALTER TABLE `game_records`
  ADD PRIMARY KEY (`id`),
  ADD KEY `fk_records_profile` (`profile_id`),
  ADD KEY `fk_records_category` (`category_id`);

--
-- A tábla indexei `profiles`
--
ALTER TABLE `profiles`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `username` (`username`);

--
-- A tábla indexei `profile_settings`
--
ALTER TABLE `profile_settings`
  ADD PRIMARY KEY (`profile_id`);

--
-- A tábla indexei `questions`
--
ALTER TABLE `questions`
  ADD PRIMARY KEY (`id`),
  ADD KEY `fk_questions_category` (`category_id`);

--
-- A kiírt táblák AUTO_INCREMENT értéke
--

--
-- AUTO_INCREMENT a táblához `categories`
--
ALTER TABLE `categories`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT a táblához `game_records`
--
ALTER TABLE `game_records`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT a táblához `profiles`
--
ALTER TABLE `profiles`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT a táblához `questions`
--
ALTER TABLE `questions`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=49;

--
-- Megkötések a kiírt táblákhoz
--

--
-- Megkötések a táblához `game_records`
--
ALTER TABLE `game_records`
  ADD CONSTRAINT `fk_records_category` FOREIGN KEY (`category_id`) REFERENCES `categories` (`id`) ON DELETE SET NULL,
  ADD CONSTRAINT `fk_records_profile` FOREIGN KEY (`profile_id`) REFERENCES `profiles` (`id`) ON DELETE CASCADE;

--
-- Megkötések a táblához `profile_settings`
--
ALTER TABLE `profile_settings`
  ADD CONSTRAINT `fk_settings_profile` FOREIGN KEY (`profile_id`) REFERENCES `profiles` (`id`) ON DELETE CASCADE;

--
-- Megkötések a táblához `questions`
--
ALTER TABLE `questions`
  ADD CONSTRAINT `fk_questions_category` FOREIGN KEY (`category_id`) REFERENCES `categories` (`id`) ON DELETE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;

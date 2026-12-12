INSERT INTO users (username, password, name, role) VALUES ('john1', '{bcrypt}$2a$10$GRLdNijSQMUvl/au9ofL.eDwmoohzzS7.rmNSJZ.0FxO/BTk76klW', 'John', 'USER');
INSERT INTO users (username, password, name, role) VALUES ('john2', '{bcrypt}$2a$10$GRLdNijSQMUvl/au9ofL.eDwmoohzzS7.rmNSJZ.0FxO/BTk76klW', 'John', 'USER');
INSERT INTO users (username, password, name, role) VALUES ('john3', '{bcrypt}$2a$10$GRLdNijSQMUvl/au9ofL.eDwmoohzzS7.rmNSJZ.0FxO/BTk76klW', 'John', 'USER');
INSERT INTO users (username, password, name, role) VALUES ('john4', '{bcrypt}$2a$10$GRLdNijSQMUvl/au9ofL.eDwmoohzzS7.rmNSJZ.0FxO/BTk76klW', 'John', 'USER');
INSERT INTO users (username, password, name, role) VALUES ('john5', '{bcrypt}$2a$10$GRLdNijSQMUvl/au9ofL.eDwmoohzzS7.rmNSJZ.0FxO/BTk76klW', 'John', 'USER');

INSERT INTO properties (
    name,
    description,
    equipment,
    cleaning_checklist,
    base_price,
    address,
    max_guests,
    room_count,
    active,
    min_nights,
    max_nights
) VALUES
      (
          'Apartament Stare Miasto',
          'Nowoczesny apartament w samym centrum Krakowa, kilka minut spacerem od Rynku Głównego. Idealny na pobyt turystyczny i biznesowy.',
          'Wi-Fi, klimatyzacja, telewizor, pralka, zmywarka, ekspres do kawy, w pełni wyposażona kuchnia',
          'Umyć naczynia, opróżnić lodówkę, wyrzucić śmieci, pozostawić klucze w sejfie.',
          280.00,
          'ul. Floriańska 12, Kraków',
          4,
          2,
          TRUE,
          2,
          30
      ),
      (
          'Górski Zakątek',
          'Przytulny domek z widokiem na Tatry. Doskonałe miejsce na odpoczynek z dala od miejskiego zgiełku.',
          'Wi-Fi, kominek, taras, grill, parking, aneks kuchenny, telewizor',
          'Wyczyścić kominek, umyć naczynia, wyrzucić śmieci, zamknąć okna.',
          450.00,
          'ul. Kościeliska 45, Zakopane',
          6,
          3,
          TRUE,
          2,
          14
      ),
      (
          'Nadmorska Przystań',
          'Jasny apartament blisko plaży, idealny dla rodzin z dziećmi. W pobliżu znajdują się restauracje i ścieżki rowerowe.',
          'Wi-Fi, balkon, telewizor, pralka, zmywarka, parking podziemny',
          'Umyć naczynia, wyrzucić śmieci, sprawdzić szafki, zamknąć balkon.',
          350.00,
          'ul. Piastowska 8, Gdańsk',
          4,
          2,
          TRUE,
          3,
          21
      ),
      (
          'Leśna Polana',
          'Drewniany domek położony w otoczeniu lasów i jezior. Idealny na weekendowy wypoczynek i rodzinne wakacje.',
          'Kominek, grill, miejsce na ognisko, lodówka, kuchenka, parking',
          'Wyczyścić grill, usunąć popiół z kominka, wyrzucić śmieci, umyć naczynia.',
          390.00,
          'ul. Jeziorna 7, Mikołajki',
          8,
          4,
          TRUE,
          2,
          30
      ),
      (
          'Warszawski Apartament Premium',
          'Elegancki apartament w nowoczesnym budynku. Świetna lokalizacja z szybkim dostępem do centrum biznesowego.',
          'Wi-Fi, klimatyzacja, smart TV, ekspres do kawy, zmywarka, pralka, garaż',
          'Umyć naczynia, opróżnić lodówkę, wyrzucić śmieci, pozostawić piloty na stole.',
          520.00,
          'ul. Grzybowska 20, Warszawa',
          3,
          2,
          TRUE,
          1,
          14
      ),
      (
          'Sudecka Chata',
          'Klimatyczny dom w górach z dużym tarasem i pięknym widokiem na okoliczne szczyty. Doskonały dla większych grup.',
          'Wi-Fi, sauna, kominek, grill, taras, pralka, zmywarka, parking',
          'Wyczyścić saunę, umyć naczynia, wyrzucić śmieci, wyłączyć urządzenia elektryczne.',
          600.00,
          'ul. Karkonoska 15, Karpacz',
          10,
          5,
          TRUE,
          3,
          21
      ),
      (
          'Apartament nad Jeziorem',
          'Komfortowy apartament z widokiem na jezioro. Do dyspozycji gości prywatny pomost i miejsce do grillowania.',
          'Wi-Fi, balkon, grill, kajak, telewizor, lodówka, ekspres do kawy',
          'Oczyścić sprzęt wodny, umyć naczynia, wyrzucić śmieci, zamknąć okna.',
          320.00,
          'ul. Wodna 3, Giżycko',
          5,
          2,
          TRUE,
          2,
          14
      ),
      (
          'Industrialny Loft',
          'Przestronny loft w odrestaurowanej kamienicy. Wnętrze łączy nowoczesny design z industrialnym charakterem.',
          'Wi-Fi, klimatyzacja, smart TV, ekspres do kawy, pralka, zmywarka',
          'Umyć naczynia, wyrzucić śmieci, wyłączyć klimatyzację, sprawdzić łazienkę.',
          260.00,
          'ul. Piotrkowska 102, Łódź',
          4,
          2,
          TRUE,
          1,
          30
      ),
      (
          'Mazurska Ostoja',
          'Duży dom wakacyjny z ogrodem, położony w spokojnej okolicy. Idealny na rodzinne wyjazdy i spotkania ze znajomymi.',
          'Wi-Fi, ogród, grill, sauna, kominek, plac zabaw, parking, zmywarka',
          'Wyczyścić grill, opróżnić lodówkę, wyrzucić śmieci, posprzątać taras.',
          750.00,
          'ul. Spacerowa 19, Ruciane-Nida',
          12,
          6,
          TRUE,
          3,
          30
      ),
      (
          'Nadwiślańska Przystań',
          'Kameralny apartament z widokiem na Wisłę. Blisko atrakcji turystycznych, restauracji i terenów spacerowych.',
          'Wi-Fi, balkon, klimatyzacja, telewizor, pralka, ekspres do kawy',
          'Umyć naczynia, wyrzucić śmieci, opróżnić lodówkę, zamknąć drzwi balkonowe.',
          310.00,
          'ul. Bulwarowa 6, Toruń',
          4,
          2,
          TRUE,
          1,
          NULL
      );



INSERT INTO reservations (
    user_id,
    property_id,
    begin_date,
    end_date,
    guest_count,
    status,
    price
) VALUES
      (1, 1, '2026-12-15', '2026-12-18', 2, 'CONFIRMED', 840.00),
      (2, 1, '2026-12-20', '2026-12-23', 4, 'PENDING', 840.00),
      (3, 2, '2026-12-10', '2026-12-14', 5, 'CONFIRMED', 1800.00),
      (4, 2, '2026-12-25', '2026-12-28', 6, 'CANCELLED', 1350.00),
      (5, 3, '2026-12-12', '2026-12-15', 3, 'COMPLETED', 1050.00),
      (1, 4, '2026-12-19', '2026-12-22', 6, 'PENDING', 1170.00),
      (2, 5, '2026-12-08', '2026-12-10', 2, 'COMPLETED', 1040.00),
      (3, 5, '2026-12-28', '2026-12-30', 3, 'CONFIRMED', 1040.00),
      (4, 6, '2026-12-21', '2026-12-25', 8, 'REJECTED', 2400.00),
      (5, 7, '2026-12-16', '2026-12-19', 4, 'CONFIRMED', 960.00),
      (1, 8, '2026-12-05', '2026-12-07', 2, 'COMPLETED', 520.00),
      (2, 8, '2026-12-26', '2026-12-29', 4, 'PENDING', 780.00),
      (3, 9, '2026-12-18', '2026-12-23', 10, 'CONFIRMED', 3750.00),
      (4, 10, '2026-12-11', '2026-12-13', 2, 'COMPLETED', 620.00),
      (5, 10, '2026-12-27', '2026-12-30', 3, 'PENDING', 930.00);

--insert tutorials
INSERT INTO tutorials (tutorial_id, title, description, video_url, theme)
VALUES ('00000000-0000-0000-0000-000000000001', 'Hoe maak ik een grasmaaier schoon?',
        'Leer snel en eenvoudig hoe je aan grasmaaier in jee eentje schoonmaak.',
        'https://www.youtube.com/watch?v=FXT7OGxWiCk', 'TUIN'),
       ('00000000-0000-0000-0000-000000000002', 'Hoe steek ik een kast in elkaar?',
        'Instructie video voor een ikea kast in elkaar te steken',
        'https://www.youtube.com/watch?v=kKUepgi9x3w', 'HUIS'),
       ('00000000-0000-0000-0000-000000000003', 'Hoe verwissel ik mijn auto wiel?',
        'Tutorial om je auto wiel te verwisselen bij een platte band',
        'https://www.youtube.com/watch?v=CTP07aNGne4', 'AUTO'),
       ('00000000-0000-0000-0000-000000000004', 'Hoe houd ik mijn vaatwasser goed schoon?',
        'Maakt je vaatwasser niet goed schoon? In deze video geeft Manon je 6 tips om je vaatwasser goed te onderhouden. Zo wordt ook je vaat goed schoon!',
        'https://www.youtube.com/watch?v=rJ9AETRbeYc', 'KEUKEN'),
       ('00000000-0000-0000-0000-000000000005', 'Stropdas Strikken Tutorial',
        'hoe je een stropdas kan strikken in slechts een minuut',
        'https://www.youtube.com/watch?v=cgEMcN-Mbgs', 'CREATIVITEIT'),
       ('00000000-0000-0000-0000-000000000006', 'Zo hang je een lamp op aan het plafond',
        'Lamp ophangen aan het plafond? Wij leggen je uit hoe je dat makkelijk doet. En laten je zien hoe je je lamp veilig aansluit.',
        'https://www.youtube.com/watch?v=NWfHCDWeeJ0', 'ELEKTRICITEIT'),
       ('00000000-0000-0000-0000-000000000007', 'Hoe start je een auto met startkabels',
        'Met dit video laat ik zien hoe je een auto kan starten met startkabels',
        'https://www.youtube.com/watch?v=F2Ma7hGxStg', 'AUTO'),
       ('00000000-0000-0000-0000-000000000008', 'Hoe herstel je een lekkend toilet?',
        'Hoe herstel je een doorlopend toilet? Roger overloopt de stappen die je thuis zelf kunt ondernemen.',
        'https://www.youtube.com/watch?v=hief5B_wZdQ', 'HUIS'),
       ('00000000-0000-0000-0000-000000000009', 'Hoe was je een auto?',
        'Deze Tip toont je waarop je moet letten als je de auto terug proper wilt hebben.',
        'https://www.youtube.com/watch?v=Q5FRHxmmlMU', 'AUTO'),
       ('00000000-0000-0000-0000-000000000010', 'Houten deur installeren',
        'In dit filmpje wordt getoond hoe je een houten Woodeko deur installeert.',
        'https://www.youtube.com/watch?v=LsFzTGQon04', 'HUIS'),
       ('00000000-0000-0000-0000-000000000011', 'Gaten vullen in de muur: zo doe je dat',
        'Wil je zelf aan de slag met het vullen van gaten in de muur? In dit stappenplan lees je hoe je dat aanpakt!',
        'https://www.youtube.com/watch?v=gdyFJTl4sMw', 'HUIS'),
       ('00000000-0000-0000-0000-000000000012', 'Koepeltent opzetten?',
        'Hoe zet je een koepeltent op? Wij leggen het je uit! De Wit Schijndel geeft handige tips met deze opzetinstructie!',
        'https://www.youtube.com/watch?v=hlhEQ7UBJT4', 'ANDERE');

--insert users (just for testing not in keycloak)
INSERT INTO users (id, email, first_name, last_name, profile_picture, username)
VALUES ('11111111-1111-1111-1111-000000000000', 'abir@gmail.com', 'abir', 'user',
        'https://t3.ftcdn.net/jpg/04/16/22/80/360_F_416228065_DiEbCnXVdExfMI8q6FfAmGqcHixYLHYP.jpg', 'UserAbir'),
       ('22222222-2222-2222-2222-000000000000', 'shaden@gmail.com', 'shaden', 'user',
        'https://t3.ftcdn.net/jpg/04/16/22/80/360_F_416228065_DiEbCnXVdExfMI8q6FfAmGqcHixYLHYP.jpg', 'UserShaden'),
       ('33333333-3333-3333-3333-000000000000', 'test@gmail.com', 'test', 'user',
        'https://t3.ftcdn.net/jpg/04/16/22/80/360_F_416228065_DiEbCnXVdExfMI8q6FfAmGqcHixYLHYP.jpg', 'test'),
       ('44444444-4444-4444-4444-000000000000', 'premium@gmail.com', 'test', 'Premium',
        'https://t3.ftcdn.net/jpg/04/16/22/80/360_F_416228065_DiEbCnXVdExfMI8q6FfAmGqcHixYLHYP.jpg', 'testPremium'),
       ('55555555-5555-5555-5555-000000000000', 'creator@student.kdg.be', 'test', 'creator',
        'https://t3.ftcdn.net/jpg/04/16/22/80/360_F_416228065_DiEbCnXVdExfMI8q6FfAmGqcHixYLHYP.jpg', 'testCreator'),
       ('66666666-6666-6666-6666-000000000000', 'admin@kdg.be', 'test', 'admin',
        'https://t3.ftcdn.net/jpg/04/16/22/80/360_F_416228065_DiEbCnXVdExfMI8q6FfAmGqcHixYLHYP.jpg', 'testAdmin');

INSERT INTO user_roles (user_id, role_name)
VALUES ('11111111-1111-1111-1111-000000000000', 'RegularUser'),
       ('22222222-2222-2222-2222-000000000000', 'RegularUser'),
       ('33333333-3333-3333-3333-000000000000', 'RegularUser'),
       ('44444444-4444-4444-4444-000000000000', 'PremiumUser'),
       ('55555555-5555-5555-5555-000000000000', 'Creator'),
       ('66666666-6666-6666-6666-000000000000', 'Admin');

-- -- insert playbacks
-- -- Seed playbacks for user Abir
-- INSERT INTO playbacks (id, user_id, tutorial_id, date, start_time, end_time)
-- VALUES
--     ('aaaaaaaa-0000-0000-0000-000000000001', '11111111-1111-1111-1111-000000000000', '00000000-0000-0000-0000-000000000001', CURRENT_DATE, '2026-02-22 09:00:00', '2026-02-22 09:10:00'),
--     ('aaaaaaaa-0000-0000-0000-000000000002', '11111111-1111-1111-1111-000000000000', '00000000-0000-0000-0000-000000000002', CURRENT_DATE, '2026-02-22 10:00:00', '2026-02-22 10:15:00'),
--     ('aaaaaaaa-0000-0000-0000-000000000003', '11111111-1111-1111-1111-000000000000', '00000000-0000-0000-0000-000000000003', CURRENT_DATE, '2026-02-22 11:00:00', NULL); -- still watching
--
-- -- Seed playbacks for user Shaden
-- INSERT INTO playbacks (id, user_id, tutorial_id, date, start_time, end_time)
-- VALUES
--     ('aaaaaaaa-0000-0000-0000-000000000004', '22222222-2222-2222-2222-000000000000', '00000000-0000-0000-0000-000000000001', CURRENT_DATE, '2026-02-22 09:30:00', '2026-02-22 09:45:00'),
--     ('aaaaaaaa-0000-0000-0000-000000000005', '22222222-2222-2222-2222-000000000000', '00000000-0000-0000-0000-000000000003', CURRENT_DATE, '2026-02-22 10:30:00', NULL);
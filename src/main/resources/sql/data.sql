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
        'https://www.youtube.com/watch?v=CTP07aNGne4', 'AUTO');

--insert users (just for testing not in keycloak)
INSERT INTO users (id, email, first_name, last_name, profile_picture, username)
VALUES ('11111111-1111-1111-1111-000000000000', 'abir@gmail.com', 'abir', 'user',
        'https://t3.ftcdn.net/jpg/04/16/22/80/360_F_416228065_DiEbCnXVdExfMI8q6FfAmGqcHixYLHYP.jpg', 'UserAbir'),
       ('22222222-2222-2222-2222-000000000000', 'shaden@gmail.com', 'shaden', 'user',
        'https://t3.ftcdn.net/jpg/04/16/22/80/360_F_416228065_DiEbCnXVdExfMI8q6FfAmGqcHixYLHYP.jpg', 'UserShaden'),
       ('33333333-3333-3333-3333-000000000000', 'premium@gmail.com', 'test', 'Premium',
        'https://t3.ftcdn.net/jpg/04/16/22/80/360_F_416228065_DiEbCnXVdExfMI8q6FfAmGqcHixYLHYP.jpg', 'testPremium');

INSERT INTO user_roles (user_id, role_name)
VALUES
    ('11111111-1111-1111-1111-000000000000', 'RegularUser'),
    ('22222222-2222-2222-2222-000000000000', 'RegularUser'),
    ('33333333-3333-3333-3333-000000000000', 'PremiumUser');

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
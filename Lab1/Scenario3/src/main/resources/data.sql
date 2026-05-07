INSERT INTO room (id, name, location, capacity) VALUES (1, 'Atlas', 'Building A, Floor 2', 10);
INSERT INTO room (id, name, location, capacity) VALUES (2, 'Beacon', 'Building A, Floor 3', 6);
INSERT INTO room (id, name, location, capacity) VALUES (3, 'Crest', 'Building B, Floor 1', 20);
INSERT INTO room (id, name, location, capacity) VALUES (4, 'Dune', 'Building B, Floor 2', 4);

INSERT INTO reservation (id, room_id, title, organizer, start_time, end_time)
VALUES (100, 1, 'Sprint Planning', 'alice@example.com', '2099-06-02 09:00:00', '2099-06-02 10:00:00');

INSERT INTO reservation (id, room_id, title, organizer, start_time, end_time)
VALUES (101, 1, 'Design Review', 'bob@example.com', '2099-06-02 10:00:00', '2099-06-02 11:00:00');

INSERT INTO reservation (id, room_id, title, organizer, start_time, end_time)
VALUES (102, 2, 'One-on-One', 'carol@example.com', '2099-06-02 09:30:00', '2099-06-02 10:00:00');

INSERT INTO reservation (id, room_id, title, organizer, start_time, end_time)
VALUES (103, 3, 'All Hands', 'dave@example.com', '2099-06-02 14:00:00', '2099-06-02 15:30:00');

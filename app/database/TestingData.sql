-- Phelim Hannon
-- Enters test data to easily test Double booking

USE phelimWork;

-- The hotel's very fabulous custoemrs who stay multiple times in 2 weeks
INSERT INTO customer (Surname, FirstName, Title, DOB, Telephone, Email)
    VALUES ("Stabilo", "Boss", "Mr", '1976-05-29', '0101453876', 'mrboss@stabilo.org');

INSERT INTO customer (Surname, FirstName, Title, DOB, Telephone, Email)
    VALUES ("Bic", "Pen", "Ms", "1980-07-15", "567425314", "pen@bic.co.uk");

INSERT INTO customer (Surname, FirstName, Title, DOB, Telephone, Email)
    VALUES ("Zero", "Coke", "Mr", "1969-01-01", "1100227733", "cokezero01@cocacola.com");

SELECT * FROM customer;

INSERT INTO booking (StartDate, EndDate, CustomerID)
    VALUES ("2025-06-30", "2025-06-04", 1);

INSERT INTO bookingAssign
    VALUES (1, 1);

INSERT INTO booking (StartDate, EndDate, CustomerID)
    VALUES ("2025-07-06", "2025-07-08", 2);

INSERT INTO bookingAssign
    VALUES (2, 1);

INSERT INTO booking (StartDate, EndDate, CustomerID)
    VALUES ("2025-07-03", "2025-07-06", 3);

INSERT INTO bookingAssign
    VALUES (3, 2);

INSERT INTO booking (StartDate, EndDate, CustomerID)
    VALUES ("2025-07-09", "2025-07-11", 3);

INSERT INTO bookingAssign
    VALUES (4,2);

INSERT INTO booking (StartDate, EndDate, CustomerID)
    VALUES ("2025-07-01", "2025-07-03",  1);

INSERT INTO bookingAssign
    VALUES (5, 3);

INSERT INTO booking (StartDate, EndDate, CustomerID)
    VALUES ("2025-07-10", "2025-07-12" , 2);

INSERT INTO bookingAssign
    VALUES (6, 3);

INSERT INTO booking (StartDate, EndDate, CustomerID)
    VALUES ("2025-07-05", "2025-07-09" , 1);

INSERT INTO bookingAssign
    VALUES (7, 4);

INSERT INTO booking (StartDate, EndDate, CustomerID)
    VALUES ("2025-07-02", "2025-07-04" , 2);

INSERT INTO bookingAssign
    VALUES (8,5);

INSERT INTO booking (StartDate, EndDate, CustomerID)
    VALUES ("2025-07-07", "2025-07-10" , 3);

INSERT INTO bookingAssign
    VALUES (9, 5);

-- Show all the bookings and their booking IDs

SELECT b.BookingID,
  b.StartDate,
  b.EndDate,
  b.CustomerID,
  ba.Room AS "Assgined Room"
  FROM booking AS b
  JOIN bookingAssign AS ba ON ba.BookingID = b.BookingID;
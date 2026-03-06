-- Phelim Hannon
-- Database constructor for Three Season Hotel - makes the tables and populates rooms.
-- Customer, bookind and booking assign are blank

USE tHS;

DROP TABLE IF EXISTS bookingAssign;
DROP TABLE IF EXISTS booking;
DROP TABLE IF EXISTS room;
DROP TABLE IF EXISTS roomType;
DROP TABLE IF EXISTS customer;

-- Creating table to hold customers
CREATE TABLE tHS.customer
(
    CustomerID INT NOT NULL AUTO_INCREMENT,
    Surname CHAR(30) NOT NULL,
    FirstName CHAR(30) NOT NULL,
    Title CHAR(10) NOT NULL,
    DOB DATE NOT NULL,
    Telephone CHAR(20) NOT NULL,
    Email CHAR(60) NOT NULL,
    PRIMARY KEY (CustomerID)
);

-- Room types to deal with 
CREATE TABLE tHS.roomType
(
      TypeRef INT NOT NULL AUTO_INCREMENT,
      Type CHAR(15) NOT NULL,
      Occupancy INT NOT NULL,
      PRIMARY KEY(TypeRef)
) ;

CREATE TABLE tHS.booking
(
      BookingID INT NOT NULL AUTO_INCREMENT,
      StartDate DATE NOT NULL,
      EndDate DATE NOT NULL,
      CustomerID INT NOT NULL,
      PRIMARY KEY(BookingID),
      FOREIGN KEY(CustomerID) REFERENCES tHS.customer(CustomerID)
) ;

CREATE TABLE tHS.room
(
      RoomNum INT NOT NULL,
      TypeRef INT NOT NULL,
      Floor INT NOT NULL,
      Cost INT NOT NULL,
      HasShower BOOLEAN NOT NULL,
      HasJacuzzi BOOLEAN NOT NULL,
      HasSeaView BOOLEAN NOT NULL,
      IsFamily BOOLEAN NOT NULL,
      IsHoneymoon BOOLEAN NOT NULL, 
      PRIMARY KEY (RoomNum),
      FOREIGN KEY(TypeRef) REFERENCES tHS.roomType(TypeRef)
) ;

-- Fixes Many to many relationship between bookings and rooms, not accessible in java objects.
CREATE TABLE tHS.bookingAssign
(
      BookingID INT NOT NULL,
      Room INT NOT NULL,
      PRIMARY KEY(BookingID, Room),
      FOREIGN KEY(BookingID) REFERENCES tHS.booking(BookingID),
      FOREIGN KEY(Room) REFERENCES tHS.room(RoomNum)
) ;

SHOW TABLES;

-- Fixed Tables - won't be updated in the system
INSERT INTO roomType (Type, Occupancy)
      VALUES  ('Single', 1), 
              ('Double', 2),
              ('Queen', 2),
              ('Twin', 2),
              ('Double / Single', 3),
              ('Triple' , 3),
              ('Double / Twin', 4) ;

INSERT INTO room
      VALUES (1, 4, 1, 110, 1, 0, 0, 0, 0),
            (2, 6, 1, 120, 0, 1, 0, 0, 0),
            (3, 2, 1, 100, 0, 1, 0, 1, 0),
            (4, 2, 1, 90, 1, 0, 0, 0, 0),
            (5, 3, 2, 210, 0, 1, 1, 0, 1) ;

-- End of fixed tables

SELECT * FROM room;
SELECT * FROM roomType;

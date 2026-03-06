-- Phelim Hannon
-- Statement to show the double booking - Copy and pasted into Java.

-- Sub Select was used as I found Joins really convoluted to use.
SELECT
  room.RoomNum AS "Free Room",
  roomType.Type,
  roomType.Occupancy,
  room.Floor,
  room.Cost,
  room.HasShower,
  room.HasJacuzzi,
  room.HasSeaView,
  room.IsFamily,
  room.IsHoneyMoon 
FROM
    room
JOIN roomType ON room.TypeRef = roomType.TypeRef
WHERE NOT EXISTS 
(
    SELECT 1    -- Found this somewhere to just return if it exists or not.
    FROM bookingAssign AS ba
    JOIN booking AS b ON b.BookingID = ba.BookingID
    WHERE ba.Room = room.RoomNum
      AND b.startDate < '2025-07-06' -- Checks the end date is after start date
      AND b.endDate > '2025-07-05' -- Checks the start date is after end date
);

# Write your MySQL query statement below
SELECT firstName, lastName, a.city, a.state from Person p 
LEFT OUTER JOIN Address a 
ON p.personId = a.personId;
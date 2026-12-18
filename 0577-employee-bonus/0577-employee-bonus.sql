# Write your MySQL query statement below
select e.name as name , b.bonus as bonus
from Employee as e left join Bonus as b
    on e.empId= b.empid
where b.bonus is null or b.bonus < 1000
# Write your MySQL query statement below

with cte as(
select
    departmentId,
    name,
    Salary,
    Dense_Rank() over (partition by departmentId order by Salary desc ) as rnk
from Employee
)

select 
    d.name as Department,
    c.name as Employee,
    c.Salary
from cte c join Department d on c.departmentId = d.id
where c.rnk <= 3

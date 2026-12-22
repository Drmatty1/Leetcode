# Write your MySQL query statement below

with cte as(
    select * from Employees
    union all
    select * from Salaries   
)

select employee_id
from cte
group by 1
having count(1)=1
order by 1
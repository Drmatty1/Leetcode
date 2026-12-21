# Write your MySQL query statement below

select employee_id, case when employee_id%2 = 1 and left(name,1) != 'M' then salary else 0 end as Bonus
from Employees
order by 1
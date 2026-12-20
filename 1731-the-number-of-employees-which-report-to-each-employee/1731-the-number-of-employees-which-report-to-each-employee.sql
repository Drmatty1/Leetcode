# Write your MySQL query statement below

select
    m.employee_id,
    m.name,
    count(*) as reports_count,
    round(avg(e.age),0) as average_age

from Employees e
    inner join Employees m 
    on e.reports_to=m.employee_id

group by 1
order by 1
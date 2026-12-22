# Write your MySQL query statement below

with cte as (select 
    id,
    num,
    lag(num,1,null) over (order by id) as prev,
    lead(num,1,null) over (order by id) as next
from Logs
)

select 
    distinct num as ConsecutiveNums 
from cte
where num = prev and num = next

-- select distinct(l1.num) as ConsecutiveNums 
-- from Logs l1
--     join Logs l2 on l2.id = l1.id+1 -- and l1.num = l2.num
--     join Logs l3 on l3.id = l2.id+1 -- and l2.num = l3.num
-- where l1.num = l2.num and l2.num = l3.num;
# Write your MySQL query statement below

select 
    user_id, 
    concat( left(upper(name),1),substring(lower(name),2) ) as name

from Users
order by user_id
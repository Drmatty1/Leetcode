# Write your MySQL query statement below

with cte as(
    select product_id,max(change_date) as d
    from Products
    where change_date<='2019-08-16'
    group by product_id
)

(select 
    product_id,new_price as price
from Products p
where (product_id, change_date) in (select product_id,d from cte)
)

union

(select 
    product_id,10 as price
from Products p
where product_id not in (select product_id from cte)
)
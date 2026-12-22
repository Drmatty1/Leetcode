# Write your MySQL query statement below

with cte as(
    select 
        buyer_id,
        count(*) as count
    from Orders
    where order_date < '2020-01-01' and order_date > '2018-12-31'
    group by 1
)

select
    u.user_id as buyer_id,
    u.join_date,
    if(c.count is null,0,c.count)
    as orders_in_2019

from Users u left join cte c on u.user_id=c.buyer_id

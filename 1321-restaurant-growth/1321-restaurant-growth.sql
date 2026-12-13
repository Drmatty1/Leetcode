# Write your MySQL query statement below

WITH daily AS (
    SELECT
        visited_on,
        SUM(amount) AS daily_amount
    FROM Customer
    GROUP BY visited_on
),
moving as (
    select 
        visited_on,
        SUM(daily_amount) over(order by visited_on
            rows between 6 preceding and current row )
         as amount,
        ROUND(
            AVG(daily_amount) over(order by visited_on 
            rows between 6 preceding and current row ),
            2
        ) as average_amount ,
        ROW_NUMBER() over(order by visited_on) as rn
    from daily
)

select 
    visited_on,
    amount,
    average_amount
from moving
where rn >= 7
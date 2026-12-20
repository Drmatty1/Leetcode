# Write your MySQL query statement below

WITH cte AS (
    SELECT *,
        SUM(weight) OVER (ORDER BY turn) AS total
    FROM Queue
)

SELECT person_name
FROM cte
WHERE total <= 1000
ORDER BY turn DESC
LIMIT 1;

-- with cte as (
--     select
--         *,
--         sum(weight) over (order by turn) as total
--     from Queue
-- ),

-- cte2 as (
--     select max(total) as max_sum
--     from cte
--     where total <= 1000
-- )

-- select person_name
-- from cte
-- where total in (select max_sum from cte2)

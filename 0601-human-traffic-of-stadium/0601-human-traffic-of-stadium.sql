# Write your MySQL query statement below

WITH streaks AS (
    SELECT
        id,
        visit_date,
        people,
        SUM(people >= 100) OVER (ORDER BY id ROWS BETWEEN 2 PRECEDING AND CURRENT ROW) AS back3,
        SUM(people >= 100) OVER (ORDER BY id ROWS BETWEEN 1 PRECEDING AND 1 FOLLOWING) AS mid3,
        SUM(people >= 100) OVER (ORDER BY id ROWS BETWEEN CURRENT ROW AND 2 FOLLOWING) AS fwd3
    FROM Stadium
)
SELECT id, visit_date, people
FROM streaks
WHERE back3 = 3 OR mid3 = 3 OR fwd3 = 3
ORDER BY visit_date;

-- with abc as (
--     select 
--         id,
--         visit_date,
--         people,
--         MIN(people) over( ORDER BY id rows between 2 preceding and current row ) as prev,
--         MIN(people) over( ORDER BY id rows between 1 preceding and 1 following ) as curr,
--         MIN(people) over( ORDER BY id rows between current row and 2 following ) as next,

--         ROW_NUMBER() over(ORDER BY id) as rn
--     from Stadium    
-- )

-- select id, visit_date, people
-- from abc
-- where( prev >= 100 and rn > 2) or (next >= 100 and rn < (select count(*) from Stadium) - 1) or (curr >= 100 and rn > 1 and rn < (select count(*) from Stadium))
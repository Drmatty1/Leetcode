# Write your MySQL query statement below

WITH cte AS (
    SELECT
        player_id,
        MIN(event_date) AS first_login
    FROM Activity
    GROUP BY player_id
)

SELECT
    ROUND(
        COUNT(*) / (SELECT COUNT(DISTINCT player_id) FROM Activity),
        2
    ) AS fraction
FROM cte c
JOIN Activity a
    ON a.player_id = c.player_id
    AND a.event_date = DATE_ADD(c.first_login, INTERVAL 1 DAY);
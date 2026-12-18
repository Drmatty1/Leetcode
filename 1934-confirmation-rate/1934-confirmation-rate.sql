# Write your MySQL query statement below

select 
    s.user_id,
    ROUND(
        COALESCE(
            SUM(CASE WHEN c.action = 'confirmed' THEN 1 ELSE 0 END) /
            COUNT(c.action),
            0
        ),
        2
    ) AS confirmation_rate

from Signups as s left join Confirmations as c on s.user_id=c.user_id

group by s.user_id;
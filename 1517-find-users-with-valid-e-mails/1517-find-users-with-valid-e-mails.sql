# Write your MySQL query statement below

select user_id,name,mail
from Users
where regexp_like(mail, '^[a-zA-Z][0-9a-zA-Z_.-]*@leetcode\\.com$','c')
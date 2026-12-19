# Write your MySQL query statement below

select 
    query_name,
    Round(sum(rating/position)/count(rating),2) as quality,
    (sum(rating<3)/sum(rating<=5))*100 as poor_query_percentage

from Queries

group by query_name
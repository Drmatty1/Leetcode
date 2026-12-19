# Write your MySQL query statement below

with abc as(
    select 
        id,
        temperature,
        recordDate,
        lag(temperature,1,null) over(order by recordDate) as prevT,
        lag(recordDate,1,null) over(order by recordDate) as prevD
    from Weather
    order by recordDate 
)

select 
    id
from abc
where (prevT is not null) and (prevT < temperature) and DATEDIFF(recordDate, prevD) = 1

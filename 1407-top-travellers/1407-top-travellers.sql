# Write your MySQL query statement below


select 
    u.name as name,
    case 
        when sum(r.distance) is null then 0 else sum(r.distance)
    end  as travelled_distance

from Users as u left join Rides as r
    on u.id = r.user_id

group by u.id
order by case 
        when sum(r.distance) is null then 0 else sum(r.distance)
    end desc, u.name
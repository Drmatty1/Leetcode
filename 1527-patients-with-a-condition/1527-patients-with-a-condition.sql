# Write your MySQL query statement below
select patient_id, patient_name,conditions
from Patients
-- where locate('DIAB1',conditions,1)>0
where regexp_like(conditions,' DIAB1') or (left(conditions,5) = 'DIAB1')
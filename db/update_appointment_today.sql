update opd_appointment set appointment_date = now(),
created_at =  now(), appointment_status = 'Pending'
where id in (
    select id from opd_appointment ORDER BY created_at desc limit 1000
);




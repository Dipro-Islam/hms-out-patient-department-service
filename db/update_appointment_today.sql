update opd_appointment set appointment_date = now(), created_at =  now(), appointment_status = 'Pending' where id <> '';

update opd_appointment set appointment_date = '2023-02-19', appointment_status = 'Pending' where id <> '';

update opd_appointment set created_by = gen_random_uuid () where id = 'acb9cb19-c388-402b-b208-f045fafec717';



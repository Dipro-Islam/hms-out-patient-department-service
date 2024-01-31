update opd_appointment set appointment_date = now(), created_at =  now(), appointment_status = 'Pending' where id <> '';




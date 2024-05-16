update opd_appointment set appointment_date = now(), created_at =  now(), appointment_status = 'Pending'
                       where created_at < '2024-05-14 11:03:29.124865';




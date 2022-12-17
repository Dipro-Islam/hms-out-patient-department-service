delete from opd_prescription_chronic_disease where id <> '';
delete from opd_prescription_diagnosis where id <> '';

delete from opd_prescription_eye where id <> '';
delete from opd_prescription_investigation where id <> '';
delete from opd_prescription_treatment where id <> '';

delete from opd_prescription_past_history where id <> '';
delete from opd_prescription_procedure where id <> '';
delete from opd_prescription_vital where id <> '';

delete from opd_prescription_chief_complaint where id <> '';
delete from opd_prescription_allergy where id <> '';
delete from opd_prescription_advice where id <> '';

delete from opd_prescription_dental_finding_detail where id <> '';
delete from opd_prescription_dental_finding where id <> '';
delete from opd_prescription_dental_treatment_plan where id <> '';

update opd_appointment set referred_patient_id= null where id <> '';
delete from opd_referred_patient where id <> '';
delete from opd_prescription where id <> '';

delete from opd_appointment where id <> '';
delete from opd_ticket where id <> '';


update opd_appointment set appointment_date = '2022-12-17' ,
created_at = '2022-12-17 12:00:00.000000', appointment_status = 'Pending'
where id <> '00001';




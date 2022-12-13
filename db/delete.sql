delete from opd_prescription_chronic_disease where id <> '00001';
delete from opd_prescription_diagnosis where id <> '00001';

delete from opd_prescription_eye where id <> '00001';
delete from opd_prescription_investigation where id <> '00001';
delete from opd_prescription_treatment where id <> '00001';

delete from opd_prescription_past_history where id <> '00001';
delete from opd_prescription_procedure where id <> '00001';
delete from opd_prescription_vital where id <> '00001';

delete from opd_prescription_chief_complaint where id <> '00001';
delete from opd_prescription_allergy where id <> '00001';
delete from opd_prescription_advice where id <> '00001';

delete from opd_prescription_dental_finding_detail where id <> '00001';
delete from opd_prescription_dental_finding where id <> '00001';
delete from opd_prescription_dental_treatment_plan where id <> '00001';

update opd_appointment set referred_patient_id= null where id <> '00001';
delete from opd_referred_patient where id <> '00001';
delete from opd_prescription where id <> '00001';

delete from opd_appointment where id <> '00001';
delete from opd_ticket where id <> '00001';


update opd_appointment set appointment_date = '2022-12-13' ,
created_at = '2022-12-13 12:00:00.000000', appointment_status = 'Pending'
where id <> '00001';




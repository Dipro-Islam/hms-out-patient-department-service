delete from opd_prescription_chronic_disease;
delete from opd_prescription_diagnosis;

delete from opd_prescription_medication_dose;
delete from opd_prescription_dose;
delete from opd_prescription_eye;
delete from opd_prescription_investigation;
delete from opd_prescription_medication;

delete from opd_prescription_past_history;
delete from opd_prescription_procedure;
delete from opd_prescription_vital;

delete from opd_prescription_chief_complaint;
delete from opd_prescription_allergy;
delete from opd_prescription_advice;

delete from opd_prescription_dental_finding_detail where id <> '00001';
delete from opd_prescription_dental_finding where id <> '00001';
delete from opd_prescription_dental_treatment_plan where id <> '00001';

update opd_appointment set referred_patient_id= null where id <> '00001';
delete from opd_referred_patient where id <> '00001';
delete from opd_prescription where id <> '00001';
delete from opd_appointment where id <> '00001';
delete from opd_ticket where id <> '00001';







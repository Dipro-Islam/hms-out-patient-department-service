INSERT INTO opd_prescription_diagnosis (id, created_by, created_at, enabled, hospital_id, admission_id, diagnosis, diagnosis_id,
diagnosis_type, opd_lookup_detail_nc_id, prescription_id, prescription_nc_id, opdlookupdetailid, opdlookupdetailname,
opdlookupdetailncid, userinput)
VALUES
('prescription-diagnosis-0', 'employee-0', NOW(), true, null, null, 'diabetics', '151', 'PROVISIONAL', null, '8fb7f6a4-0797-479b-b96d-360ca35e0f5f', 'P0122100000001', null, null, null, null),
('prescription-diagnosis-1', 'employee-0', NOW(), true, null, null, 'Metabolic Syndrome', '158', 'PROVISIONAL', null, '8fb7f6a4-0797-479b-b96d-360ca35e0f5f', 'P0122100000001', null, null, null, null),
('prescription-diagnosis-2', 'employee-0', NOW(), true, null, null, 'Stable Angina, DM, COPD', '247', 'PROVISIONAL', null, '8fb7f6a4-0797-479b-b96d-360ca35e0f5f', 'P0122100000001', null, null, null, null),
('prescription-diagnosis-3', 'employee-0', NOW(), true, null, null, '"HAND FOOT,MONTA DISEASE"', '271', 'FINAL', null, '8fb7f6a4-0797-479b-b96d-360ca35e0f5f', 'P0122100000001', null, null, null, null),
('prescription-diagnosis-4', 'employee-0', NOW(), true, null, null, 'Heart Disease', '272', 'FINAL', null, '8fb7f6a4-0797-479b-b96d-360ca35e0f5f', 'P0122100000001', null, null, null, null),
('prescription-diagnosis-5', 'employee-0', NOW(), true, null, null, 'Liver Disease', '273', 'FINAL', null, '8fb7f6a4-0797-479b-b96d-360ca35e0f5f', 'P0122100000001', null, null, null, null),
('prescription-diagnosis-6', 'employee-0', NOW(), true, null, null, 'Dermoid cyst', '242', 'PROVISIONAL', null, '7bc0ef6f-5f71-47f9-baea-e086bdbc2614', 'P0122100000005', null, null, null, null),
('prescription-diagnosis-7', 'employee-0', NOW(), true, null, null, 'seborrhic dermatitis', '152', 'PROVISIONAL', null, '7bc0ef6f-5f71-47f9-baea-e086bdbc2614', 'P0122100000005', null, null, null, null);
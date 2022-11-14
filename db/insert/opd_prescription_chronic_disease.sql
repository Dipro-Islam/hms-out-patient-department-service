INSERT INTO opd_prescription_chronic_disease (id, created_by, created_at, enabled, hospital_id, admission_id,
chronic_disease_id, chronic_disease_name, chronic_disease_severity_id, chronic_disease_severity_name,
duration, duration_unit_id, duration_unit_name, opd_lookup_detail_nc_id, patient_id, patient_reg_id,
prescribed_by_id, prescribed_by_name, prescription_id, prescription_nc_id, opdlookupdetailid,
opdlookupdetailname, userinput)
VALUES
('prescription-chronic-disease-0', 'employee-0', NOW(), true, null, null, '384', 'DIABETICS', null, null, 1, '22', 'Year(s)', null, '0fef2c20-e6c5-4899-be65-befa6337e2c9', 'R012210000001', 'employee-0', 'Shaiful Islam', '8fb7f6a4-0797-479b-b96d-360ca35e0f5f', 'P0122100000001', null, null, null),
('prescription-chronic-disease-1', 'employee-0', NOW(), true, null, null, '453', 'chronic obstructive pulmonary disease (copd)', null, null, 1, '22', 'Year(s)', null, '0fef2c20-e6c5-4899-be65-befa6337e2c9', 'R012210000001', 'employee-0', 'Shaiful Islam', '8fb7f6a4-0797-479b-b96d-360ca35e0f5f', 'P0122100000001', null, null, null),
('prescription-chronic-disease-2', 'employee-0', NOW(), true, null, null, '384', 'DIABETICS', null, null, 7, '19', 'Day(s)', null, 'c2f3a2f6-b5bc-4b9e-960d-85d605241d20', 'R012210000003', 'employee-0', 'Shaiful Islam', '28f98eb1-3979-4e2d-b278-256debe947a5', 'P0122100000004', null, null, null),
('prescription-chronic-disease-3', 'employee-0', NOW(), true, null, null, '382', 'CVD (ISCHEMIC)', null, null, 6, '22', 'Year(s)', null, '6026855c-1871-4064-8615-f5ca5e9999c1', 'R012210000014', 'employee-0', 'Shaiful Islam', '07757aa2-09de-43c0-b89d-68ab60cc0de2', 'P0122100000012', null, null, null),
('prescription-chronic-disease-4', 'employee-0', NOW(), true, null, null, '445', 'CVD (ISCHEMIC)', null, null, 6, '20', 'Week(s)', null, '6026855c-1871-4064-8615-f5ca5e9999c1', 'R012210000014', 'employee-0', 'Shaiful Islam', '07757aa2-09de-43c0-b89d-68ab60cc0de2', 'P0122100000012', null, null, null);
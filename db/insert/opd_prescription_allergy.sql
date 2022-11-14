INSERT INTO opd_prescription_allergy (id, created_by, created_at, enabled, hospital_id, uadmission_id, date_of_allergy,
allergy_id, allergy_name, allergy_severity_id, allergy_severity_name, allergy_type, doctor_id, opd_lookup_detail_nc_id,
patient_id, patient_reg_id, prescribed_by_id, prescribed_by_name, prescription_id, prescription_nc_id, remarks,
opd_lookup_detail_id, opd_lookup_detail_name, userinput)
VALUES
('prescription-allergy-0', 'employee-0', NOW(), true, null, null, null, '512', 'Prone fish', '23', 'No detectable allergen specific IgE.', 'NON_MEDICINE', null, null, '0fef2c20-e6c5-4899-be65-befa6337e2c9', 'R012210000001', 'employee-0', 'Shaiful Islam', '8fb7f6a4-0797-479b-b96d-360ca35e0f5f', 'P0122100000001', null, null, null, null),
('prescription-allergy-1', 'employee-0', NOW(), true, null, null, null, '519', 'Hilsha fish', '25', 'Moderate level of allergen specific IgE.', 'NON_MEDICINE', null, null, '0fef2c20-e6c5-4899-be65-befa6337e2c9', 'R012210000001', 'employee-0', 'Shaiful Islam', '8fb7f6a4-0797-479b-b96d-360ca35e0f5f', 'P0122100000001', null, null, null, null);
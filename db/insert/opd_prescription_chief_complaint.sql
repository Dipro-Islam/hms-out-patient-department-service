INSERT INTO opd_prescription_chief_complaint (id, created_by, created_at, enabled, hospital_id,admission_id, chief_complaint,
chief_complaint_id, duration, duration_unit_id, duration_unit_name, opd_lookup_detail_nc_id, prescription_id,
prescription_nc_id, opdlookupdetailid, opdlookupdetailname, opdlookupdetailncid, userinput)
VALUES
('prescription-chief-complaint-0', 'employee-0', NOW(), true, null, null, 'fever', '18', 7, '19', 'Day(s)', null,          '8fb7f6a4-0797-479b-b96d-360ca35e0f5f', 'P0122100000001', null, null, null, null),
('prescription-chief-complaint-1', 'employee-0', NOW(), true, null, null, 'abdominal pain', '15', 7, '19', 'Day(s)', null, '8fb7f6a4-0797-479b-b96d-360ca35e0f5f', 'P0122100000001', null, null, null, null),
('prescription-chief-complaint-2', 'employee-0', NOW(), true, null, null, 'fever', '18', 7, '19', 'Day(s)', null,          '28f98eb1-3979-4e2d-b278-256debe947a5', 'P0122100000004', null, null, null, null),
('prescription-chief-complaint-3', 'employee-0', NOW(), true, null, null, 'fever', '18', 100, '22', 'Year(s)', null,       '90fbeb97-3090-472a-ab11-e3423b3ce37e', 'P0122100000010', null, null, null, null),
('prescription-chief-complaint-4', 'employee-0', NOW(), true, null, null, 'fever', '18', 7, '19', 'Day(s)', null,          'a76e49d8-07b7-4e87-bae0-579fe5e60224', 'P0122110000002', null, null, null, null),
('prescription-chief-complaint-5', 'employee-0', NOW(), true, null, null, 'Broken Leg', 7, null, null, null, null,         'f856b84b-472d-4f38-8cc0-a5682d92c0a8', 'P0122110000003', null, null, null, null),
('prescription-chief-complaint-6', 'employee-0', NOW(), true, null, null, null, null, 3, '20', 'Week(s)', null,            '77a3a373-d06b-4a3e-8d3e-83f8bb442a81', 'P0122110000006', '14', 'Back pain for 2 day(s)', null, 'Back Pain');
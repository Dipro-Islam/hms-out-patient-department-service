INSERT INTO opd_prescription_past_history (id, created_by, created_at, enabled, hospital_id, admission_id, duration,
duration_unit_id, duration_unit_name, opd_lookup_detail_nc_id, past_history, past_history_id,
prescription_id, prescription_nc_id, opdlookupdetailid, opdlookupdetailname, opdlookupdetailncid, userinput)
VALUES
('prescription-past-history-0', 'employee-0', NOW(), true, null, null, 1, '22', 'Year(s)', null, 'diabetics', '35', '8fb7f6a4-0797-479b-b96d-360ca35e0f5f', 'P0122100000001', null, null, null, null),
('prescription-past-history-1', 'employee-0', NOW(), true, null, null, 1, '22', 'Year(s)', null, 'H/O Appendisectomy', '57', '8fb7f6a4-0797-479b-b96d-360ca35e0f5f', 'P0122100000001', null, null, null, null),
('prescription-past-history-2', 'employee-0', NOW(), true, null, null, null, null, null, null, 'fever', '42', '28f98eb1-3979-4e2d-b278-256debe947a5', 'P0122100000004', null, null, null, null),
('prescription-past-history-3', 'employee-0', NOW(), true, null, null, 10, '19', 'Day(s)', null, 'covid', '36', '28f98eb1-3979-4e2d-b278-256debe947a5', 'P0122100000004', null, null, null, null),
('prescription-past-history-4', 'employee-0', NOW(), true, null, null, 6, null, null, null, 'Dengue', '44', '7bc0ef6f-5f71-47f9-baea-e086bdbc2614', 'P0122100000005', null, null, null, null),
('prescription-past-history-5', 'employee-0', NOW(), true, null, null, 5, '20', 'Week(s)', null, 'back pain', '32', '07757aa2-09de-43c0-b89d-68ab60cc0de2', 'P0122100000012', null, null, null, null),
('prescription-past-history-6', 'employee-0', NOW(), true, null, null, 8, '19', 'Day(s)', null, 'HEADACHE', '38', '07757aa2-09de-43c0-b89d-68ab60cc0de2', 'P0122100000012', null, null, null, null);
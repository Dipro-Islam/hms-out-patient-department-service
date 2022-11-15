INSERT INTO opd_prescription_vital (id, created_by, created_at, enabled, hospital_id, admission_id, blood_glucose_measurement_unit_id,
blood_glucose_measurement_unit_name, blood_glucose_time, blood_glucose_value, blood_pressure_dia, blood_pressure_sys,
blood_pressure_time, heart_rate, heart_rate_time, height_cm, height_type, prescription_id, prescription_nc_id, pulse,
pulse_type, temperature, temperature_time, weight)
VALUES
('prescription-vital-0', 'employee-0', NOW(), true, null, null, null, null, null, null, 120, 80, null, null, null, 165.1, 'FEET', '8fb7f6a4-0797-479b-b96d-360ca35e0f5f', 'P0122100000001', 80, 'REGULAR', 100, '2022-10-23 17:25:01.000000', 80),
('prescription-vital-1', 'employee-0', NOW(), true, null, null, null, null, null, null, 80, 110, null, null, null, 175.26, 'FEET','28f98eb1-3979-4e2d-b278-256debe947a5', 'P0122100000004', 110, 'REGULAR', 70, '2022-10-24 16:19:37.000000', 90),
('prescription-vital-2', 'employee-0', NOW(), true, null, null, null, null, null, null, 120, 90, null, null, null, 172.72, 'FEET','7bc0ef6f-5f71-47f9-baea-e086bdbc2614', 'P0122100000005', 98, 'REGULAR', 96, '2022-10-26 14:45:45.000000', 90),
('prescription-vital-3', 'employee-0', NOW(), true, null, null, null, null, null, null, 80, 120, null, null, null, 177.8, 'FEET', 'c154fa49-f275-448e-acaf-05daa5f3416c', 'P0122100000007', 60, 'REGULAR', 98, '2022-10-26 19:19:52.000000', 91),
('prescription-vital-4', 'employee-0', NOW(), true, null, null, null, null, null, null, 80, 120, null, null, null, 177.8, 'FEET', 'a76e49d8-07b7-4e87-bae0-579fe5e60224', 'P0122110000002', 80, 'REGULAR', 98, '2022-11-02 21:15:08.000000', 91),
('prescription-vital-5', 'employee-0', NOW(), true, null, null, null, null, null, null, 100, 120, null, null, null, 177.8, 'FEET','77a3a373-d06b-4a3e-8d3e-83f8bb442a81', 'P0122110000006', 70, 'REGULAR', 102, '2022-11-08 12:14:50.000000', 56);
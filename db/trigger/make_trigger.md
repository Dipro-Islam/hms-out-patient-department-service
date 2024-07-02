### make table
```
create table opd_history_log
(
    id         varchar(255) not null primary key,
    tbl_name   varchar(255),
    schemaname varchar(255),
    tgr_at     timestamp,
    operation  varchar(255),
    new_val    text,
    old_val    text

);
```


### make function
```
CREATE FUNCTION history_log_fn() RETURNS trigger AS
$$
BEGIN
    IF TG_OP = 'INSERT'
    THEN
        INSERT INTO opd_history_log (id, tbl_name, schemaname, tgr_at, operation, new_val)
        VALUES (gen_random_uuid(), TG_RELNAME, TG_TABLE_SCHEMA, now(), TG_OP, row_to_json(NEW));
        RETURN NEW;
    ELSIF TG_OP = 'UPDATE'
    THEN
        INSERT INTO opd_history_log (id, tbl_name, schemaname, tgr_at, operation, new_val, old_val)
        VALUES (gen_random_uuid(), TG_RELNAME, TG_TABLE_SCHEMA, now(), TG_OP, row_to_json(NEW), row_to_json(OLD));
        RETURN NEW;
    ELSIF TG_OP = 'DELETE'
    THEN
        INSERT INTO opd_history_log (id, tbl_name, schemaname, tgr_at, operation, old_val)
        VALUES (gen_random_uuid(), TG_RELNAME, TG_TABLE_SCHEMA, now(), TG_OP, row_to_json(OLD));
        RETURN OLD;
    END IF;
END;
$$ LANGUAGE 'plpgsql' SECURITY DEFINER;
```


### make trigger for tables
```
CREATE TRIGGER tgr_ipd_referred_info AFTER INSERT OR UPDATE OR DELETE ON ipd_referred_info FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_appointment AFTER INSERT OR UPDATE OR DELETE ON opd_appointment FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_doctor_queue_display AFTER INSERT OR UPDATE OR DELETE ON opd_doctor_queue_display FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_doctor_room_inout_log AFTER INSERT OR UPDATE OR DELETE ON opd_doctor_room_inout_log FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_favorite AFTER INSERT OR UPDATE OR DELETE ON opd_favorite FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_favorite_investigation AFTER INSERT OR UPDATE OR DELETE ON opd_favorite_investigation FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_favorite_therapy AFTER INSERT OR UPDATE OR DELETE ON opd_favorite_therapy FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_favorite_treatment AFTER INSERT OR UPDATE OR DELETE ON opd_favorite_treatment FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_lookup_detail AFTER INSERT OR UPDATE OR DELETE ON opd_lookup_detail FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_prescription AFTER INSERT OR UPDATE OR DELETE ON opd_prescription FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_prescription_advice AFTER INSERT OR UPDATE OR DELETE ON opd_prescription_advice FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_prescription_allergy AFTER INSERT OR UPDATE OR DELETE ON opd_prescription_allergy FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_prescription_chief_complaint AFTER INSERT OR UPDATE OR DELETE ON opd_prescription_chief_complaint FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_prescription_chronic_disease AFTER INSERT OR UPDATE OR DELETE ON opd_prescription_chronic_disease FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_prescription_dental_finding AFTER INSERT OR UPDATE OR DELETE ON opd_prescription_dental_finding FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_prescription_dental_finding_detail AFTER INSERT OR UPDATE OR DELETE ON opd_prescription_dental_finding_detail FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_prescription_dental_treatment_plan AFTER INSERT OR UPDATE OR DELETE ON opd_prescription_dental_treatment_plan FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_prescription_diagnosis AFTER INSERT OR UPDATE OR DELETE ON opd_prescription_diagnosis FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_prescription_eye AFTER INSERT OR UPDATE OR DELETE ON opd_prescription_eye FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_prescription_file_upload AFTER INSERT OR UPDATE OR DELETE ON opd_prescription_file_upload FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_prescription_investigation AFTER INSERT OR UPDATE OR DELETE ON opd_prescription_investigation FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_prescription_medical_history AFTER INSERT OR UPDATE OR DELETE ON opd_prescription_medical_history FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_prescription_past_history AFTER INSERT OR UPDATE OR DELETE ON opd_prescription_past_history FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_prescription_previous_therapy AFTER INSERT OR UPDATE OR DELETE ON opd_prescription_previous_therapy FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_prescription_procedure AFTER INSERT OR UPDATE OR DELETE ON opd_prescription_procedure FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_prescription_template AFTER INSERT OR UPDATE OR DELETE ON opd_prescription_template FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_prescription_template_advice AFTER INSERT OR UPDATE OR DELETE ON opd_prescription_template_advice FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_prescription_template_allergy AFTER INSERT OR UPDATE OR DELETE ON opd_prescription_template_allergy FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_prescription_template_chief_complaint AFTER INSERT OR UPDATE OR DELETE ON opd_prescription_template_chief_complaint FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_prescription_template_chronic_disease AFTER INSERT OR UPDATE OR DELETE ON opd_prescription_template_chronic_disease FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_prescription_template_dental_finding AFTER INSERT OR UPDATE OR DELETE ON opd_prescription_template_dental_finding FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_prescription_template_dental_finding_detail AFTER INSERT OR UPDATE OR DELETE ON opd_prescription_template_dental_finding_detail FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_prescription_template_dental_treatment_plan AFTER INSERT OR UPDATE OR DELETE ON opd_prescription_template_dental_treatment_plan FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_prescription_template_diagnosis AFTER INSERT OR UPDATE OR DELETE ON opd_prescription_template_diagnosis FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_prescription_template_investigation AFTER INSERT OR UPDATE OR DELETE ON opd_prescription_template_investigation FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_prescription_template_medical_history AFTER INSERT OR UPDATE OR DELETE ON opd_prescription_template_medical_history FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_prescription_template_past_history AFTER INSERT OR UPDATE OR DELETE ON opd_prescription_template_past_history FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_prescription_template_procedure AFTER INSERT OR UPDATE OR DELETE ON opd_prescription_template_procedure FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_prescription_template_therapy AFTER INSERT OR UPDATE OR DELETE ON opd_prescription_template_therapy FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_prescription_template_treatment AFTER INSERT OR UPDATE OR DELETE ON opd_prescription_template_treatment FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_prescription_therapy AFTER INSERT OR UPDATE OR DELETE ON opd_prescription_therapy FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_prescription_treatment AFTER INSERT OR UPDATE OR DELETE ON opd_prescription_treatment FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_prescription_vital AFTER INSERT OR UPDATE OR DELETE ON opd_prescription_vital FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_referred_appointment_info AFTER INSERT OR UPDATE OR DELETE ON opd_referred_appointment_info FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_telemedicine_entry AFTER INSERT OR UPDATE OR DELETE ON opd_telemedicine_entry FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_telemedicine_entry_detail AFTER INSERT OR UPDATE OR DELETE ON opd_telemedicine_entry_detail FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
CREATE TRIGGER tgr_opd_ticket AFTER INSERT OR UPDATE OR DELETE ON opd_ticket FOR EACH ROW EXECUTE PROCEDURE history_log_fn();
```
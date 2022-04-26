CREATE TABLE public.opd_setup_lookup (
     id uuid NOT NULL,
     lookup_uid varchar(200) NULL,
     name varchar(200) NOT NULL,
     lookup_type_id uuid NULL,
     enabled boolean NULL,
     au_entry_by uuid NOT NULL,
     au_entry_at timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
     au_entry_session varchar(200) NOT NULL,
     au_entry_hospital_id uuid NOT NULL,
     au_update_by uuid NULL,
     au_update_at timestamp NULL,
     au_update_session varchar(200) NULL,
     au_update_hospital_id uuid NULL,
     au_sync_hospital_id uuid NULL,
     au_sync_at timestamp NULL,
     CONSTRAINT sopd_setup_lookup_pkey PRIMARY KEY (id)
);


CREATE TABLE public.opd_setup_lookup_details (
             id uuid NOT NULL,
             lookup_details_uid varchar(200) NULL,
             name varchar(200) NULL,
             lookup_id uuid NULL,
             department_id uuid NULL,
             serial_no int4 NULL,
             default_indicator int4 NULL,
             enabled boolean NULL,
             au_entry_by uuid NOT NULL,
             au_entry_at timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
             au_entry_session varchar(200) NOT NULL,
             au_entry_hospital_id uuid NOT NULL,
             au_update_by uuid NULL,
             au_update_at timestamp NULL,
             au_update_session varchar(200) NULL,
             au_update_hospital_id uuid NULL,
             au_sync_hospital_id uuid NULL,
             au_sync_at timestamp NULL,
             CONSTRAINT opd_setup_lookup_details_pkey PRIMARY KEY (id)
);

CREATE TABLE public.opd_setup_lookup_department ( /* what is the purpose of this table */
                id uuid NOT NULL,
                lookup_details_id uuid NULL,
                department_id uuid NULL,
                default_indicator int4 NULL,
                enabled boolean NULL,
                au_entry_by uuid NOT NULL,
                au_entry_at timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
                au_entry_session varchar(200) NOT NULL,
                au_entry_hospital_id uuid NOT NULL,
                au_update_by uuid NULL,
                au_update_at timestamp NULL,
                au_update_session varchar(200) NULL,
                au_update_hospital_id uuid NULL,
                au_sync_hospital_id uuid NULL,
                au_sync_at timestamp NULL,
                CONSTRAINT opd_setup_lookup_department_pkey PRIMARY KEY (id)
);


CREATE TABLE public.opd_dynamicgroup (
     id uuid NOT NULL,
     dynamicgroup_name varchar(200) NULL,
     dynamicgroup_description varchar(200) NULL,
     serial_no int4 NULL,
     dynamicgroup_type varchar(200) NULL,
     enabled boolean NULL,
     au_entry_by uuid NOT NULL,
     au_entry_at timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
     au_entry_session varchar(200) NOT NULL,
     au_entry_hospital_id uuid NOT NULL,
     au_update_by uuid NULL,
     au_update_at timestamp NULL,
     au_update_session varchar(200) NULL,
     au_update_hospital_id uuid NULL,
     au_sync_hospital_id uuid NULL,
     au_sync_at timestamp NULL,
     CONSTRAINT opd_dynamicgroup_pkey PRIMARY KEY (id)
);

CREATE TABLE public.opd_dynamicgroup_details (
             id uuid NOT NULL,
             dynamicgroup_id uuid NULL,
             details_text varchar(200) NULL,
             text_description varchar(200) NULL,
             serial_no int4 NULL,
             default_indicator int4 NULL,
             value_type_indicator int4 NULL,
             dynamicgroup_details_parent_id uuid NULL,
             enabled boolean NULL,
             au_entry_by uuid NOT NULL,
             au_entry_at timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP,
             au_entry_session varchar(200) NOT NULL,
             au_entry_hospital_id uuid NOT NULL,
             au_update_by uuid NULL,
             au_update_at timestamp(0) NULL,
             au_update_session varchar(200) NULL,
             au_update_hospital_id uuid NULL,
             au_sync_hospital_id uuid NULL,
             au_sync_at timestamp(0) NULL,
             CONSTRAINT opd_dynamicgroup_details_pkey PRIMARY KEY (id)
);

CREATE TABLE public.opd_dynamicgroup_details_list (
                  id uuid NOT NULL,
                  dynamicgroup_details_id uuid NULL, /* what does it means */
                  details_text varchar(200) NULL,
                  details_text_description varchar(200) NULL,
                  serial_no int4 NULL,
                  default_indicator int4 NULL,
                  enabled boolean NULL,
                  au_entry_by uuid NOT NULL,
                  au_entry_at timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP,
                  au_entry_session varchar(200) NOT NULL,
                  au_entry_hospital_id uuid NOT NULL,
                  au_update_by uuid NULL,
                  au_update_at timestamp(0) NULL,
                  au_update_session varchar(200) NULL,
                  au_update_hospital_id uuid NULL,
                  au_sync_hospital_id uuid NULL,
                  au_sync_at timestamp(0) NULL,
                  CONSTRAINT opd_dynamicgroup_details_list_pkey PRIMARY KEY (id)
);

CREATE TABLE public.opd_dynamicgroup_su ( /* what is the purpose of this table */
        id uuid NOT NULL,
        dynamicgroup_id uuid NULL, /* what does it means */
        department_id uuid NULL,
        serial_no int4 NULL,
        enabled boolean NULL,
        au_entry_by uuid NOT NULL,
        au_entry_at timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP,
        au_entry_session varchar(200) NOT NULL,
        au_entry_hospital_id uuid NOT NULL,
        au_update_by uuid NULL,
        au_update_at timestamp(0) NULL,
        au_update_session varchar(200) NULL,
        au_update_hospital_id uuid NULL,
        au_sync_hospital_id uuid NULL,
        au_sync_at timestamp(0) NULL,
        CONSTRAINT opd_dynamicgroup_su_pkey PRIMARY KEY (id)
);


CREATE TABLE public.opd_drug_dissease_interact (
               id uuid NOT NULL,
               drug_item_id uuid NULL,
               drug_name varchar(200) NULL,
               dissease_id uuid NULL,
               dissease_name varchar(200) NULL,
               interaction_alert_message varchar(200) NULL,
               severiaty_indicator int4 NULL,
               severiaty_text varchar(200) NULL,
               enabled boolean NULL,
               au_entry_by uuid NOT NULL,
               au_entry_at timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
               au_entry_session varchar(200) NOT NULL,
               au_entry_hospital_id uuid NOT NULL,
               au_update_by uuid NULL,
               au_update_at timestamp NULL,
               au_update_session varchar(200) NULL,
               au_update_hospital_id uuid NULL,
               au_sync_hospital_id uuid NULL,
               au_sync_at timestamp NULL,
               CONSTRAINT opd_drug_dissease_interact_pkey PRIMARY KEY (id)
);

CREATE TABLE public.opd_drug_drug_interact (
           id char(60) NOT NULL,
           drug_item_id int8 NOT NULL,
           drug_name varchar(200) NOT NULL,
           interact_drug_item_no_fk int8 NOT NULL, /* relationship */
           interact_drug_name varchar(200) NOT NULL,
           interaction_alert_msg varchar(200) NULL,
           severiaty_ind int4 NULL,
           severiaty_text varchar(200) NULL,
           enabled boolean NULL,
           au_entry_by uuid NOT NULL,
           au_entry_at timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
           au_entry_session varchar(200) NOT NULL,
           au_entry_hospital_id uuid NOT NULL,
           au_update_by uuid NULL,
           au_update_at timestamp NULL,
           au_update_session varchar(200) NULL,
           au_update_hospital_id uuid NULL,
           au_sync_hospital_id uuid NULL,
           au_sync_at timestamp NULL,
           CONSTRAINT opd_drug_drug_interact_pkey PRIMARY KEY (id)
);

CREATE TABLE public.opd_itemtype ( /* what is item. example ? */
 id uuid NOT NULL,
 parent_itemtype_id uuid NULL, /* what does it means */
 item_type_name varchar(50) NULL, /* what does it means */
 itemtype_uid varchar(200) NULL, /* what does it means */
 serial_no char(60) NULL,
 enabled boolean NULL,
 au_entry_by uuid NOT NULL,
 au_entry_at timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
 au_entry_session varchar(200) NOT NULL,
 au_entry_hospital_id uuid NOT NULL DEFAULT 1,
 au_update_by uuid NULL,
 au_update_at timestamp NULL,
 au_update_session varchar(200) NULL,
 au_update_hospital_id uuid NULL,
 au_sync_hospital_id uuid NULL,
 au_sync_at timestamp NULL,
 CONSTRAINT opd_itemtype_pkey PRIMARY KEY (itemtype_id)
);


CREATE TABLE public.opd_patient_appointment (
            id uuid NOT NULL,
            patient_id uuid NULL,
            department_id uuid NULL,
            department_name varchar(200) NULL,
            room_id uuid NULL,
            priority_id uuid NULL, /* todo need to add */
            priority_details varchar(200) NULL,  /* todo need to add */
            room_name varchar(200) NULL,
            age varchar(50) NULL,
            appointment_date timestamp NULL,
            appoint_status int4 NULL,
            chief_complain varchar(200) NULL,
            appointment_serial int4 NULL,
            enabled bool NULL,
            au_entry_by uuid NOT NULL,
            au_entry_at timestamp NOT NULL,
            au_entry_session varchar(200) NOT NULL,
            au_entry_hospital_id uuid NOT NULL,
            au_update_by uuid NULL,
            au_update_at timestamp NULL,
            au_update_session varchar(200) NULL,
            au_update_hospital_id uuid NULL,
            au_sync_hospital_id uuid NULL,
            au_sync_at timestamp NULL,
            CONSTRAINT opd_patient_appointment_pkey PRIMARY KEY (id)
);



CREATE TABLE public.opd_prescription (
     id uuid NOT NULL,
     prescription_uid varchar(200) NULL,
     appointment_id uuid NULL,
     doctor_id uuid NULL,
     doctor_name varchar(200) NULL,
     patient_id uuid NULL,
     patient_name varchar(200) NULL,
     age varchar(200) NULL,
     gender varchar(200) NULL,
     department_id uuid NULL,
     department_name varchar(200) NULL,
     ipd_indicator uuid NULL, /* why it is in opd prescription */
     room_name varchar(500) NULL,
     room_id uuid NULL,
     admission_id uuid NULL,
     bed_id uuid NULL,
     bed_name varchar(200) NULL,
     ward_name varchar(200) NULL,
     ward_id uuid NULL,
     continue_ind int4 NULL,
     prescription_continue_id uuid NULL, /* what is continue_ind, prescription_continue_id, reffered_prescription_ind, reffered_prescription_id? */
     reffered_prescription_ind int4 NULL,
     reffered_prescription_id uuid NULL,
     note varchar(4000) NULL,
     disposal varchar(400) NULL, /* what does it mean? */
     reffered_doctor_id uuid NULL,
     reffered_department_id uuid NULL,
     diagnosys varchar(2000) NULL, /* lookup/setup */
     chief_complaints varchar(2000) NULL, /* lookup/setup */
     medication varchar(2000) NULL,
     prescription_status varchar(200) NULL,
     manual_prescription_date date NULL,
     place_of_prescription varchar(200) NULL,
     followup_date date NULL,
     followup_days int4 NULL,
     followup_days_monitor_unit varchar(60) NULL, /* what does it mean? */
     disposal_duration int4 NULL, /* what does it mean? */
     disposal_monitor_unit varchar(60) NULL, /* what does it mean? */
     sms_send_indicator int4 NULL, /* why it is in prescription */
     reffered_hospital_name varchar(200) NULL,
     reffered_hospital_id uuid NULL,
     care_of varchar(200) NULL,
     enabled bool NULL,
     au_entry_by uuid NOT NULL,
     au_entry_at timestamp NOT NULL,
     au_entry_session varchar(200) NOT NULL,
     au_entry_hospital_id uuid NOT NULL,
     au_update_by uuid NULL,
     au_update_at timestamp NULL,
     au_update_session varchar(200) NULL,
     au_update_hospital_id uuid NULL,
     au_sync_hospital_id uuid NULL,
     au_sync_at timestamp NULL,
     CONSTRAINT opd_prescription_pkey PRIMARY KEY (id)
);


CREATE TABLE public.opd_prescription_details (
             id uuid NOT NULL,
             prescription_id uuid NULL,
             adimission_id uuid NULL,  /* ipd adimission_id why it is in details */
             head_id bpchar(60) NULL, /* what does it means */
             prescrition_data varchar(500) NULL,
             findings varchar(500) NULL,
             quantity varchar(500) NULL,
             billing_indicator int4 NULL,
             dental_tretment_step int4 NULL,
             report_delivery_status varchar(2000) NULL,
             dental_tretment_plan int4 NULL,
             ot_note_type varchar(500) NULL,
             ot_request_id uuid NULL,
             update_prescription_data varchar(500) NULL,
             enabled bool NULL,
             au_entry_by uuid NOT NULL,
             au_entry_at timestamp NOT NULL,
             au_entry_session varchar(200) NOT NULL,
             au_entry_hospital_id uuid NOT NULL,
             au_update_by uuid NULL,
             au_update_at timestamp NULL,
             au_update_session varchar(200) NULL,
             au_update_hospital_id uuid NULL,
             au_sync_hospital_id uuid NULL,
             au_sync_at timestamp NULL,
             CONSTRAINT opd_prescription_details_pkey PRIMARY KEY (id)
);



CREATE TABLE public.opd_prescription_medicine (
              id uuid NOT NULL,
              prescription_id uuid NULL,
    /* why there is no patient id */
              adimission_id uuid NULL,
              item_id uuid NULL,
              item_name varchar(500) NULL,
              pack_type varchar(500) NULL,
              dosage varchar(500) NULL,
              duration varchar(500) NULL,
              brand_id uuid NULL,
              brand_name varchar(500) NULL,
              in_report_serial int4 NULL,
              quantity float8 NULL,
              medicine_comment varchar(500) NULL,
              relation_with_meal varchar(500) NULL,
              route varchar(500) NULL,
              strength varchar(500) NULL,
              continue_indicator int4 NULL,
              duration_comment varchar(500) NULL,
              duration_monitor_unit varchar(500) NULL,
              medicine_status int4 NULL,
              mix_medicine_indicator int4 NULL,
              doctor_id uuid NULL,
              doctor_name varchar(200) NULL,
              ipd_nurse_entry_indicator int4 NULL,  /* why these time value in vitals */
              nurse_person_id uuid NULL,
              nurse_name varchar(200) NULL,
              single_medicine_quantity_ind int4 NULL,
              multi_dose_indicator int4 NULL,
              additional_note varchar(500) NULL,
              mix_med_group_no int4 NULL,
              mix_med_group_sequence int4 NULL,
              ot_note_type varchar(60) NULL, /* why these time value in vitals */
              ot_request_id uuid NULL, /* why these time value in vitals */
              enabled bool NULL,
              au_entry_by uuid NOT NULL,
              au_entry_at timestamp NOT NULL,
              au_entry_session varchar(200) NOT NULL,
              au_entry_hospital_id uuid NOT NULL,
              au_update_by uuid NULL,
              au_update_at timestamp NULL,
              au_update_session varchar(200) NULL,
              au_update_hospital_id uuid NULL,
              au_sync_hospital_id uuid NULL,
              au_sync_at timestamp NULL,
              CONSTRAINT opd_prescription_medicine_pkey PRIMARY KEY (id)
);


CREATE TABLE public.opd_transctional_prescription_eye (
                      id uuid NOT NULL,
                      prescription_id uuid NULL,
    /* why there is no patient id */
                      adimission_id uuid NULL,
                      axis_left_daily_value varchar(500) NULL,
                      axis_right_daily_value varchar(500) NULL,
                      cylinder_lens_left_daily_value varchar(500) NULL,
                      cylinder_lens_right_daily_value varchar(500) NULL,
                      spheric_lens_left_daily_value varchar(500) NULL,
                      spheric_lens_right_daily_value varchar(500) NULL,
                      visual_acuity_left_daily_value varchar(500) NULL,
                      visual_acuity_right_daily_value varchar(500) NULL,
                      axis_left_normal_value varchar(500) NULL,
                      axis_right_normal_value varchar(500) NULL,
                      cylinder_lens_left_normal_value varchar(500) NULL,
                      cylinder_lens_right_normal_value varchar(500) NULL,
                      spheric_lens_left_normal_value varchar(500) NULL,
                      spheric_lens_right_normal_value varchar(500) NULL,
                      visual_acuity_left_normal_value varchar(500) NULL,
                      visual_acuity_right_normal_value varchar(500) NULL,
                      add_left varchar(500) NULL,
                      add_right varchar(500) NULL,
                      indicator varchar(500) NULL,
                      remarks_txt varchar(500) NULL,
                      glass_type varchar(500) NULL,
                      usage_type varchar(500) NULL,
                      enabled bool NULL,
                      au_entry_by uuid NOT NULL,
                      au_entry_at timestamp NOT NULL,
                      au_entry_session varchar(200) NOT NULL,
                      au_entry_hospital_id uuid NOT NULL,
                      au_update_by uuid NULL,
                      au_update_at timestamp NULL,
                      au_update_session varchar(200) NULL,
                      au_update_hospital_id uuid NULL,
                      au_sync_hospital_id uuid NULL,
                      au_sync_at timestamp NULL,
                      CONSTRAINT opd_prescription_eye_pkey PRIMARY KE(opd_t_prescription_eye_id)
);

CREATE TABLE public.opd_physical_findings  (
           id uuid NOT NULL,
           prescription_id uuid NULL,
           /* why there is no patient id */
           adimission_id uuid NULL,
           dynamicgroup_id uuid NULL, /* what does it means */
           dynamicgroup_text varchar(500) NULL, /* what does it means */
           dynamicgroup_details_id uuid NULL, /* what does it means */
           dynamicgroup_details_txt varchar(500) NULL, /* what does it means */
           dynamicgroup_details_list_id uuid NULL, /* what does it means */
           dyngroupdtl_list_txt varchar(500) NULL, /* what does it means */
           Serial_no int4 NULL,
           eye_indicator int4 NULL,
           other_value varchar(500) NULL, /* what does it means */
           enabled bool NULL,
           au_entry_by uuid NOT NULL,
           au_entry_at timestamp NOT NULL,
           au_entry_session varchar(200) NOT NULL,
           au_entry_hospital_id uuid NOT NULL,
           au_update_by uuid NULL,
           au_update_at timestamp NULL,
           au_update_session varchar(200) NULL,
           au_update_hospital_id uuid NULL,
           au_sync_hospital_id uuid NULL,
           au_sync_at timestamp NULL,
           CONSTRAINT opd_physical_findings_pkey PRIMARY KEY (id)
);

CREATE TABLE public.opd_patient_vitals (  /* can we change table name as opd_prescription_vitals */
       id uuid NOT NULL,
       prescription_id uuid NULL,
       patient_id uuid NULL, /* tahmina apu say this */
       adimission_id uuid NULL, /* why it is in vitals, is it appointment_id?
                                   where is patient reg id ?
                                   doctor_id is not in vitals? */
                                   /* IPD info */
       height_value varchar(200) NULL,
       weight_value varchar(200) NULL,
       temprature_value float8 NULL,
       temprature_value_time timestamp NULL, /* why these time value in vitals */
       pulse_value float8 NULL,
       blood_pressure_value_sys float8 NULL,
       blood_pressure_value_dia float8 NULL,
       chief_complaints_id uuid NULL, /* why it is in vitals */ /* bgb theke copy */ /* can be remove*/
       chief_complaints varchar(200) NULL, /* why it is in vitals */ /* bgb theke copy */ /* can be remove*/
       blood_glucose_value float8 NULL,
       blood_glucose_time timestamp NULL,
       blood_glucose_monitor_unit_name varchar(200) NULL,
       past_medicine_history varchar(200) NULL, /* why it is in vitals */ /* bgb theke copy */ /* can be remove*/
       heart_rate float8 NULL,
       heart_rate_time timestamp NULL,
       blood_pressure_value float8 NULL,
       blood_pressure_value_time timestamp NULL,
       pulse_type int4 NULL,
       enabled bool NULL,
       au_entry_by uuid NOT NULL,
       au_entry_at timestamp NOT NULL,
       au_entry_session varchar(200) NOT NULL,
       au_entry_hospital_id uuid NOT NULL,
       au_update_by uuid NULL,
       au_update_at timestamp NULL,
       au_update_session varchar(200) NULL,
       au_update_hospital_id uuid NULL,
       au_sync_hospital_id uuid NULL,
       au_sync_at timestamp NULL,
       CONSTRAINT opd_patient_vitals_pkey PRIMARY KEY (id)
);


CREATE TABLE public.opd_patient_allergies ( /* can we change table name as opd_prescription_allergies */
          id uuid NOT NULL,
          patient_id uuid NULL,
          date_of_allergies date NULL, /* what does it means */
          doctor_id uuid NULL,  /* why it is in allergies */
          prescription_id uuid NULL,
          allergie_id uuid NULL,
          allergies_name varchar(200) NULL,
          allergies_severity_id uuid NULL,
          allergies_severity_text varchar(200) NULL,
          severity_text varchar(200) NULL,
          remarks varchar(200) NULL,
          enabled bool NULL,
          au_entry_by uuid NOT NULL,
          au_entry_at timestamp NOT NULL,
          au_entry_session varchar(200) NOT NULL,
          au_entry_hospital_id uuid NOT NULL,
          au_update_by uuid NULL,
          au_update_at timestamp NULL,
          au_update_session varchar(200) NULL,
          au_update_hospital_id uuid NULL,
          au_sync_hospital_id uuid NULL,
          au_sync_at timestamp NULL,
          CONSTRAINT opd_patient_allergies_pkey PRIMARY KEY (id)
);



CREATE TABLE public.opd_setup_favorite (
       id uuid NOT NULL,
       opd_favorite_name varchar(50) NULL, /* what does it means */
       department_id uuid NULL, /* why it is in favorite */
       doctor_id uuid NULL,
       favourite_item_id uuid NULL, /* what does it means */
       favourite_value varchar(500) NULL, /* what does it means */
       brand_name_id uuid NULL,
       dosage varchar(500) NULL,
       duration varchar(500) NULL,
       medicine_instruction varchar(500) NULL,
       route varchar(500) NULL,
       continue_indicator int4 NULL,
       item_quantity float8  NULL,
       strength varchar(500) NULL,
       brand_name_unique_id varchar(500) NULL,
       lookup_id uuid NULL, /* why it is in favorite */
       department_status int4 NULL, /* why it is in favorite */
       generic_barcode varchar(200) NULL,
       enabled bool NULL,
       au_entry_by uuid NOT NULL,
       au_entry_at timestamp NOT NULL,
       au_entry_session varchar(200) NOT NULL,
       au_entry_hospital_id uuid NOT NULL,
       au_update_by uuid NULL,
       au_update_at timestamp NULL,
       au_update_session varchar(200) NULL,
       au_update_hospital_id uuid NULL,
       au_sync_hospital_id uuid NULL,
       au_sync_at timestamp NULL,
       CONSTRAINT opd_setup_favorite_pkey PRIMARY KEY (id)
);



CREATE TABLE public.opd_setup_template (
       id uuid NOT NULL,
       template_link varchar(200) NULL, /* what does it means */
       template_name varchar(200) NOT NULL,
       template_type varchar(200) NULL,
       department_id uuid NULL,
       doctor_room_log_id uuid NULL, /* why it is in template */
       ipd_indicator int4 NULL, /* why it is in template */
       dental_treatement varchar(200) NULL,
       discharge_indicator int4 NULL,  /* why it is in template, is patient admitted in OPD?  */
       ot_note_indicator int4 NULL, /* why it is in template */
       discharge_note varchar(200) NULL,
       pre_ot_note varchar(200) NULL, /* why it is in template */
       post_ot_note varchar(200) NULL, /* why it is in template */
       global_indicator int4 NULL, /* what does it means */
       enabled bool NULL,
       au_entry_by uuid NOT NULL,
       au_entry_at timestamp NOT NULL,
       au_entry_session varchar(200) NOT NULL,
       au_entry_hospital_id uuid NOT NULL,
       au_update_by uuid NULL,
       au_update_at timestamp NULL,
       au_update_session varchar(200) NULL,
       au_update_hospital_id uuid NULL,
       au_sync_hospital_id uuid NULL,
       au_sync_at timestamp NULL,
       CONSTRAINT opd_setup_template_pkey PRIMARY KEY (id)

);



CREATE TABLE public.opd_setup_template_details (
               id uuid NOT NULL,
               duration varchar(200) NULL, /* why it is in template details*/
               follow_up_date date NULL, /* why it is in template details*/
               head_id uuid NULL, /* what does it means */
               in_report_serial varchar(200) NULL, /* what does it means */
               prescrition_data varchar(200) NULL,
               prescrition_data_type int4 NULL,
               template_id uuid NULL,
               findings varchar(500) NULL, /* why it is in template details*/
               quantity varchar(500) NULL, /* why it is in template details*/
               lookuplist_uid varchar(200) NULL, /* what does it means */
               enabled bool NULL,
               au_entry_by uuid NOT NULL,
               au_entry_at timestamp NOT NULL,
               au_entry_session varchar(200) NOT NULL,
               au_entry_hospital_id uuid NOT NULL,
               au_update_by uuid NULL,
               au_update_at timestamp NULL,
               au_update_session varchar(200) NULL,
               au_update_hospital_id uuid NULL,
               au_sync_hospital_id uuid NULL,
               au_sync_at timestamp NULL,
               CONSTRAINT opd_setup_template_details_pkey PRIMARY KEY (id)
);



CREATE TABLE public.opd_setup_template_medicine ( /* what is the purpose of this table */
                id uuid NOT NULL,
                brand_name varchar(200) NULL,
                dosage varchar(200) NULL,
                duration varchar(200) NULL,
                generic_name varchar(200) NULL,
                in_report_serial int4 NULL,
                item_id uuid NULL,
                item_quantity float8 NULL,
                medicine_comment varchar(200) NULL,
                prescrition_data_type int4 NULL,
                reference_id uuid NULL,
                relation_with_meal varchar(500) NULL,
                route varchar(500) NULL,
                strength varchar(500) NULL,
                template_id uuid NULL,
                continue_indicator int4 NULL,
                duration_comment varchar(500) NULL,
                duration_monitor_unit varchar(500) NULL,
                mix_medicine_indicator int4 NULL,
                single_medicine_quantity_indicator int4 NULL,
                pack_type varchar(50) NULL,
                multi_dose_indicator int4 NULL,
                brand_name_unique_id uuid NULL,
                additional_note varchar(500) NULL,
                enabled bool NULL,
                au_entry_by uuid NOT NULL,
                au_entry_at timestamp NOT NULL,
                au_entry_session varchar(200) NOT NULL,
                au_entry_hospital_id uuid NOT NULL,
                au_update_by uuid NULL,
                au_update_at timestamp NULL,
                au_update_session varchar(200) NULL,
                au_update_hospital_id uuid NULL,
                au_sync_hospital_id uuid NULL,
                au_sync_at timestamp NULL,
                CONSTRAINT popd_s_template_medicine_pkey PRIMARY KEY (id)
);



CREATE TABLE public.opd_setup_allergies (
        id bpchar(60) NOT NULL,
        category_allergies varchar(200) NULL,
        allergies_name varchar(200) NULL,
        enabled bool NULL,
        au_entry_by uuid NOT NULL,
        au_entry_at timestamp NOT NULL,
        au_entry_session varchar(200) NOT NULL,
        au_entry_hospital_id uuid NOT NULL,
        au_update_by uuid NULL,
        au_update_at timestamp NULL,
        au_update_session varchar(200) NULL,
        au_update_hospital_id uuid NULL,
        au_sync_hospital_id uuid NULL,
        au_sync_at timestamp NULL,
        CONSTRAINT opd_setup_allergies_pkey PRIMARY KEY (id)
);



CREATE TABLE public.opd_patient_drug_dissease_interact (
                       id uuid NOT NULL,
                       patient_id uuid NULL,
                       date_of_drug_disease date NULL,
                       identified_doctor varchar(60) NULL,
                       prescription_id uuid NULL,
                       drug_dissease_interact_id uuid NULL,
                       drug_dissease_interact_item_id uuid NULL,
                       drug_name varchar(200) NULL,
                       dissease_opd_lookuplist_id uuid NULL,  /* what does it means */
                       dissease_name varchar(200) NULL,
                       interaction_alert_msg varchar(200) NULL,
                       severiaty_ind int4 NULL,
                       severiaty_text varchar(200) NULL,
                       enabled bool NULL,
                       au_entry_by uuid NOT NULL,
                       au_entry_at timestamp NOT NULL,
                       au_entry_session varchar(200) NOT NULL,
                       au_entry_hospital_id uuid NOT NULL,
                       au_update_by uuid NULL,
                       au_update_at timestamp NULL,
                       au_update_session varchar(200) NULL,
                       au_update_hospital_id uuid NULL,
                       au_sync_hospital_id uuid NULL,
                       au_sync_at timestamp NULL,
                       CONSTRAINT opd_patient_drug_dissease_interact_pkey PRIMARY KEY (id)

);



CREATE TABLE public.opd_doctor_room_inout_log (
              id uuid NOT NULL,
              user_id uuid NULL,
              room_id uuid NULL,
              department_id uuid NULL,
              inout_status int4 NULL,
              enabled bool NULL,
              au_entry_by uuid NOT NULL,
              au_entry_at timestamp NOT NULL,
              au_entry_session varchar(200) NOT NULL,
              au_entry_hospital_id uuid NOT NULL,
              au_update_by uuid NULL,
              au_update_at timestamp NULL,
              au_update_session varchar(200) NULL,
              au_update_hospital_id uuid NULL,
              au_sync_hospital_id uuid NULL,
              au_sync_at timestamp NULL,
              CONSTRAINT opd_doctor_room_inout_log_pkey PRIMARY KEY (id)
);

CREATE TABLE public.opd_packtype_map_with_dose (
               id uuid NOT NULL,
               lookuplist_dose_id uuid NULL,
               lookuplist_packtype_id uuid NULL,
               serial_no int4 NULL,
               enabled bool NULL,
               au_entry_by uuid NOT NULL,
               au_entry_at timestamp NOT NULL,
               au_entry_session varchar(200) NOT NULL,
               au_entry_hospital_id uuid NOT NULL,
               au_update_by uuid NULL,
               au_update_at timestamp NULL,
               au_update_session varchar(200) NULL,
               au_update_hospital_id uuid NULL,
               au_sync_hospital_id uuid NULL,
               au_sync_at timestamp NULL,
               CONSTRAINT opd_packtype_map_with_dose_pkey PRIMARY KEY (id)
);


CREATE TABLE public.opd_serviceitem (  /* what is the purpose of this table */
    id uuid NOT NULL,
    item_uid varchar(50) NULL,
    item_name varchar(500) NOT NULL,
    itemtype_id uuid NULL,
    department_id uuid NULL,
    active_status varchar(60) NULL,
    sales_price int4 NULL,
    sales_price_previous int4 NULL,
    purchase_price int4 NULL,
    purchase_price_previous int4 NULL,
    vat int4 NULL,
    disc_aplicable int4 NULL,
    maximum_discount_percent float8 NULL,
    maximum_discount_amount float8 NULL,
    urgent_fee_amount float8 NULL,
    urgent_fee_percent float8 NULL,
    ipd_urg_percent float8 NULL,
    ipd_urg_amount float8 NULL,
    stat_fee_amount float8 NULL,
    stat_fee_percent float8 NULL,
    normal_delivery_hour float8 NULL,
    urgent_delivery_hour float8 NULL,
    stat_delivery_hour float8 NULL,
    reference_head_no float8 NULL,
    unit_of_measure_id float8 NULL,
    manufacturer int4 NULL,
    in_box_quantity float8 NULL,
    generic_id uuid NULL,
    route_id uuid NULL,
    container_ind int4 NULL,
    analyzer_ind int4 NULL,
    modality_ind int4 NULL,
    dynamic_rate_ind int4 NULL,
    emergency_item_ind int4 NULL,
    daycare_ind int4 NULL,
    test_short_name varchar(60) NULL,
    sam_id uuid NULL,
    con_id uuid NULL,
    default_analyzerpk_no bpchar(60) NULL,
    test_temp_id uuid NULL,
    test_method varchar(3900) NULL,
    report_header varchar(500) NULL,
    note varchar(3900) NULL,
    interpretation varchar(3900) NULL,
    "comments" varchar(3900) NULL,
    plain_text varchar(3900) NULL,
    sc_instructions varchar(2000) NULL,
    sc_min_volume varchar(50) NULL,
    report_group varchar(50) NULL,
    no_sample_coll_requeste int4 NULL,
    no_of_label int4 NULL,
    no_sam_coll int4 NULL,
    single_test_ind int4 NULL,
    formula_app int4 NULL,
    dyn_sql int4 NULL,
    wo_consd_sample bpchar(60) NULL,
    package_type varchar(3) NULL,
    default_discount_pct float8 NULL,
    re_order_level int4 NULL,
    ref_hide_ind int4 NULL,
    applied_for varchar(1) NULL,
    ot_service_ind int4 NULL,
    dk_category_id uuid NULL,
    dk_current_ind int4 NULL,
    vac_inf_age_below int4 NULL,
    vac_inf_age_below_type varchar(60) NULL,
    vac_inf_age_high int4 NULL,
    vac_inf_age_high_type varchar(60) NULL,
    vac_chd_age_below int4 NULL,
    vac_chd_age_below_type varchar(60) NULL,
    vac_chd_age_high int4 NULL,
    vac_chd_age_high_type varchar(60) NULL,
    vac_adl_age_below int4 NULL,
    vac_adl_age_below_type varchar(60) NULL,
    vac_adl_age_high int4 NULL,
    vac_adl_age_high_type varchar(60) NULL,
    daycare_service_type int4 NULL,
    bp_valid_days int4 NULL,
    blood_draw_ind int4 NULL,
    radio_tracer varchar(1000) NULL,
    pkg_st_dt timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP,
    pkg_exp_dt timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP,
    pkg_type_c_g varchar(60) NULL,
    pkg_out_lh int4 NULL,
    pkg_out_hc int4 NULL,
    pkg_out_xl int4 NULL,
    pkg_for_his_pat int4 NULL,
    pkg_dynamic int4 NULL,
    pkg_days_app_ind int4 NULL,
    pkg_valid_days int4 NULL,
    pkg_cov_type int4 NULL,
    vac_ned_ind int4 NULL,
    coll_ind int4 NULL,
    coll_indi_needle int4 NULL,
    descr varchar(1000) NULL,
    subitem_of int4 NULL,
    foreign_ind int4 NULL,
    uoc_no int4 NULL,
    sp_type varchar(60) NULL,
    lvl_no int4 NULL,
    initial_price int4 NULL,
    brand varchar(50) NULL,
    model_info varchar(50) NULL,
    origin varchar(50) NULL,
    cost_per int4 NULL,
    reorder_type varchar(1) NULL,
    group_ind int4 NULL,
    asset_ind int4 NULL,
    serial_ind int4 NULL,
    expireable int4 NULL,
    non_stock_ind int4 NULL,
    ignor_budget int4 NULL,
    wastage_ind int4 NULL,
    exclude_req_ind int4 NULL,
    batch_issue_type varchar(60) NULL,
    pur_account_id int4 NULL,
    pur_ret_account_id int4 NULL,
    wastage_item_id int4 NULL,
    serial_unit_of_measure_id int4 NULL,
    pr_unit_of_measure_id int4 NULL,
    inv_unit_of_measure_id int4 NULL,
    pd_unit_of_measure_id int4 NULL,
    pack_id bpchar(60) NULL,
    reference_company_no int4 NULL,
    itemsize_id uuid NULL,
    packing_pk_uom float8 NULL,
    anaesthesia_cat_ind int4 NULL,
    prd_op_quantity float8 NULL,
    discount_per float8 NULL,
    hs_code varchar(100) NULL,
    trade_item_ind int4 NULL,
    color_id uuid NULL,
    ci_no int4 NULL,
    packing_group_ind int4 NULL,
    srl_range_ind int4 NULL,
    country_id int4 NULL,
    supplier_id int4 NULL,
    testbygender_ind int4 NULL,
    non_lab_patinfo int4 NULL,
    pkg_referral_ind int4 NULL,
    pkg_referral_amt int4 NULL,
    pkg_referral_pct int4 NULL,
    test_perform_time timestemp NULL,
    exceptional_item_ind int4 NULL,
    item_uom_name varchar(200) NULL,
    item_type varchar(200) NULL,
    su_name varchar(200) NULL,
    item_category varchar(100) NULL,
    pack_type varchar(50) NULL,
    generic_name varchar(500) NULL,
    route_name varchar(30) NULL,
    route_name_nls varchar(100) NULL,
    ot_duration varchar(100) NULL,
    demand_ind int4 NULL,
    single_medicine_quantity_ind int4 NULL,
    generic_ind int4 NULL,
    actual_item varchar(200) NULL,
    quantity_not_reduce_ind int4 NULL,
    med_power int4 NULL,
    med_unit varchar(20) NULL,
    enabled bool NULL,
    au_entry_by uuid NOT NULL,
    au_entry_at timestamp NOT NULL,
    au_entry_session varchar(200) NOT NULL,
    au_entry_hospital_id uuid NOT NULL,
    au_update_by uuid NULL,
    au_update_at timestamp NULL,
    au_update_session varchar(200) NULL,
    au_update_hospital_id uuid NULL,
    au_sync_hospital_id uuid NULL,
    au_sync_at timestamp NULL,
    CONSTRAINT opd_serviceitem_pkey PRIMARY KEY (id)
);

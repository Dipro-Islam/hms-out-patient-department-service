CREATE TABLE public.opd_prescription
(
    id                         uuid         NOT NULL,
    prescription_nc_id         varchar(500) NULL,
    prescrition_date           varchar(500) NULL,
    appointment_id             uuid NULL,
    doctor_id                  uuid NULL,
    doctor_name                varchar(200) NULL,
    patient_id                 uuid NULL,
    patient_name               varchar(200) NULL,
    age                        varchar(200) NULL,
    gender                     varchar(200) NULL,
    department_id              uuid NULL,
    department_name            varchar(200) NULL,
    ipd_indicator              uuid NULL,
    room_name                  varchar(500) NULL,
    room_id                    uuid NULL,
    admission_id               uuid NULL,
    bed_id                     uuid NULL,
    bed_name                   varchar(200) NULL,
    ward_name                  varchar(200) NULL,
    ward_id                    uuid NULL,
    prescription_continue_id   uuid NULL,
    reffered_prescription_ind  int4 NULL,
    reffered_prescription_id   uuid NULL,
    note                       varchar(4000) NULL,
    disposal_id                varchar(400) NULL, /* value of desposal */
    duration_id                varchar(400) NULL, /* value of desposal */
    prescription_status        varchar(200) NULL,
    manual_prescription_date   date NULL,
    place_of_prescription      varchar(200) NULL,
    followup_date              date NULL,
    followup_days              int4 NULL,
    followup_days_monitor_unit varchar(60) NULL,
    disposal_duration          int4 NULL,
    disposal_monitor_unit      varchar(60) NULL,
    sms_send_indicator         int4 NULL, /* for telemedicine */
    reffered_doctor_id         uuid NULL,
    reffered_department_id     uuid NULL,
    reffered_hospital_name     varchar(200) NULL,
    reffered_hospital_id       uuid NULL,
    care_of                    varchar(200) NULL,
    enabled                    bool NULL,
    au_entry_by                uuid         NOT NULL,
    au_entry_at                timestamp    NOT NULL,
    au_entry_session           varchar(200) NOT NULL,
    au_entry_hospital_id       uuid         NOT NULL,
    au_update_by               uuid NULL,
    au_update_at               timestamp NULL,
    au_update_session          varchar(200) NULL,
    au_update_hospital_id      uuid NULL,
    au_sync_hospital_id        uuid NULL,
    au_sync_at                 timestamp NULL,
    procedure_id               varchar(200) NULL,
    reffered_department_id     uuid NULL,
    reffered_department_name   uuid NULL,
    CONSTRAINT opd_prescription_pkey PRIMARY KEY (id)
);

CREATE TABLE public.opd_patient_vitals
(
    id                              uuid         NOT NULL,
    prescription_nc_id              varchar(500) NULL,
    prescription_id                 uuid NULL,
    adimission_id                   uuid NULL,
    height_value                    varchar(200) NULL,
    weight_value                    varchar(200) NULL,
    temprature_value                float8 NULL,
    temprature_value_time           timestamp NULL,
    pulse_value                     float8 NULL,
    blood_pressure_value_sys        float8 NULL,
    blood_pressure_value_dia        float8 NULL,
    blood_glucose_value             float8 NULL,
    blood_glucose_time              timestamp NULL,
    blood_glucose_monitor_unit_name varchar(200) NULL,
    heart_rate                      float8 NULL,
    heart_rate_time                 timestamp NULL,
    blood_pressure_value            float8 NULL,
    blood_pressure_value_time       timestamp NULL,
    pulse_type                      int4 NULL,
    enabled                         bool NULL,
    au_entry_by                     uuid         NOT NULL,
    au_entry_at                     timestamp    NOT NULL,
    au_entry_session                varchar(200) NOT NULL,
    au_entry_hospital_id            uuid         NOT NULL,
    au_update_by                    uuid NULL,
    au_update_at                    timestamp NULL,
    au_update_session               varchar(200) NULL,
    au_update_hospital_id           uuid NULL,
    au_sync_hospital_id             uuid NULL,
    au_sync_at                      timestamp NULL,
    CONSTRAINT opd_patient_vitals_pkey PRIMARY KEY (id)
);

CREATE TABLE public.opd_patient_allergies
(
    id                      uuid         NOT NULL,
    prescription_nc_id      varchar(500) NULL,
    patient_id              uuid NULL,
    date_of_allergies       date NULL,
    doctor_id               uuid NULL,
    prescription_id         uuid NULL,
    allergie_id             uuid NULL,
    allergies_name          varchar(200) NULL,
    allergies_severity_id   uuid NULL,
    allergies_severity_text varchar(200) NULL,
    severity_text           varchar(200) NULL,
    remarks                 varchar(200) NULL,
    enabled                 bool NULL,
    au_entry_by             uuid         NOT NULL,
    au_entry_at             timestamp    NOT NULL,
    au_entry_session        varchar(200) NOT NULL,
    au_entry_hospital_id    uuid         NOT NULL,
    au_update_by            uuid NULL,
    au_update_at            timestamp NULL,
    au_update_session       varchar(200) NULL,
    au_update_hospital_id   uuid NULL,
    au_sync_hospital_id     uuid NULL,
    au_sync_at              timestamp NULL,
    CONSTRAINT opd_patient_allergies_pkey PRIMARY KEY (id)
);

CREATE TABLE public.opd_patient_chronic_disease
(
    id                            uuid         NOT NULL,
    prescription_nc_id            varchar(500) NULL,
    patient_id                    uuid NULL,
    date_of_allergies             date NULL,
    doctor_id                     uuid NULL,
    prescription_id               uuid NULL,
    chronic_disease_id            uuid NULL,
    chronic_disease_name          varchar(200) NULL,
    chronic_disease_severity_id   uuid NULL,
    chronic_disease_severity_text varchar(200) NULL,
    severity_text                 varchar(200) NULL,
    remarks                       varchar(200) NULL,
    enabled                       bool NULL,
    au_entry_by                   uuid         NOT NULL,
    au_entry_at                   timestamp    NOT NULL,
    au_entry_session              varchar(200) NOT NULL,
    au_entry_hospital_id          uuid         NOT NULL,
    au_update_by                  uuid NULL,
    au_update_at                  timestamp NULL,
    au_update_session             varchar(200) NULL,
    au_update_hospital_id         uuid NULL,
    au_sync_hospital_id           uuid NULL,
    au_sync_at                    timestamp NULL,
    CONSTRAINT opd_patient_chronic_disease_pkey PRIMARY KEY (id)
);

CREATE TABLE public.opd_prescription_chief_complaints
(
    id                    uuid         NOT NULL,
    prescription_nc_id    varchar(500) NULL,
    prescription_id       uuid NULL,
    chief_complaints_id   uuid NULL,
    chief_complaints      varchar(200) NULL,
    duration              varchar(200) NULL,
    duration_unit         varchar(200) NULL,
    enabled               bool NULL,
    au_entry_by           uuid         NOT NULL,
    au_entry_at           timestamp    NOT NULL,
    au_entry_session      varchar(200) NOT NULL,
    au_entry_hospital_id  uuid         NOT NULL,
    au_update_by          uuid NULL,
    au_update_at          timestamp NULL,
    au_update_session     varchar(200) NULL,
    au_update_hospital_id uuid NULL,
    au_sync_hospital_id   uuid NULL,
    au_sync_at            timestamp NULL,
    CONSTRAINT opd_prescription_chief_complaints_pkey PRIMARY KEY (id)
);

CREATE TABLE public.opd_prescription_past_histories
(
    id                    uuid         NOT NULL,
    prescription_nc_id    varchar(500) NULL,
    prescription_id       uuid NULL,
    past_history_id       uuid NULL,
    past_history          varchar(200) NULL,
    duration              varchar(200) NULL,
    duration_unit         varchar(200) NULL,
    enabled               bool NULL,
    au_entry_by           uuid         NOT NULL,
    au_entry_at           timestamp    NOT NULL,
    au_entry_session      varchar(200) NOT NULL,
    au_entry_hospital_id  uuid         NOT NULL,
    au_update_by          uuid NULL,
    au_update_at          timestamp NULL,
    au_update_session     varchar(200) NULL,
    au_update_hospital_id uuid NULL,
    au_sync_hospital_id   uuid NULL,
    au_sync_at            timestamp NULL,
    CONSTRAINT opd_prescription_past_histories_pkey PRIMARY KEY (id)
);

CREATE TABLE public.opd_prescription_diagnosis
(
    id                    uuid         NOT NULL,
    prescription_nc_id    varchar(500) NULL,
    prescription_id       uuid NULL,
    diagnosis_id          uuid NULL,
    diagnosis             varchar(200) NULL,
    diagnosis_type        int NULL, /* provisional , final , differential  */
    enabled               bool NULL,
    au_entry_by           uuid         NOT NULL,
    au_entry_at           timestamp    NOT NULL,
    au_entry_session      varchar(200) NOT NULL,
    au_entry_hospital_id  uuid         NOT NULL,
    au_update_by          uuid NULL,
    au_update_at          timestamp NULL,
    au_update_session     varchar(200) NULL,
    au_update_hospital_id uuid NULL,
    au_sync_hospital_id   uuid NULL,
    au_sync_at            timestamp NULL,
    CONSTRAINT opd_prescription_provisional_diagnosis_pkey PRIMARY KEY (id)
);

CREATE TABLE public.opd_prescription_investigation
(
    id                     uuid         NOT NULL,
    prescription_nc_id     varchar(500) NULL,
    prescription_id        uuid NULL,
    investigation_id       uuid NULL,
    investigation_findings varchar(200) NULL,
    investigation_note     varchar(200) NULL,
    enabled                bool NULL,
    au_entry_by            uuid         NOT NULL,
    au_entry_at            timestamp    NOT NULL,
    au_entry_session       varchar(200) NOT NULL,
    au_entry_hospital_id   uuid         NOT NULL,
    au_update_by           uuid NULL,
    au_update_at           timestamp NULL,
    au_update_session      varchar(200) NULL,
    au_update_hospital_id  uuid NULL,
    au_sync_hospital_id    uuid NULL,
    au_sync_at             timestamp NULL,
    CONSTRAINT opd_prescription_investigation_pkey PRIMARY KEY (id)
);

CREATE TABLE public.opd_prescription_surgical_item
(
    id                    uuid         NOT NULL,
    prescription_nc_id    varchar(500) NULL,
    prescription_id       uuid NULL,
    surgical_item_id      uuid NULL,
    name                  varchar(200) NULL,
    instruction           varchar(200) NULL,
    quantity              varchar(200) NULL,
    enabled               bool NULL,
    au_entry_by           uuid         NOT NULL,
    au_entry_at           timestamp    NOT NULL,
    au_entry_session      varchar(200) NOT NULL,
    au_entry_hospital_id  uuid         NOT NULL,
    au_update_by          uuid NULL,
    au_update_at          timestamp NULL,
    au_update_session     varchar(200) NULL,
    au_update_hospital_id uuid NULL,
    au_sync_hospital_id   uuid NULL,
    au_sync_at            timestamp NULL,
    CONSTRAINT opd_prescription_surgical_item_pkey PRIMARY KEY (id)
);

CREATE TABLE public.opd_prescription_medication
(
    id                    uuid         NOT NULL,
    prescription_nc_id    varchar(500) NULL,
    prescription_id       uuid NULL,
    type_id               uuid NULL,
    generic_id            varchar(200) NULL,
    brand_id              varchar(200) NULL,
    route_id              varchar(200) NULL,
    dose_id               varchar(200) NULL,
    duration_id           varchar(200) NULL,
    quantity_id           varchar(200) NULL,
    instruction_id        varchar(200) NULL,
    continue_ind          int4 NULL,
    enabled               bool NULL,
    au_entry_by           uuid         NOT NULL,
    au_entry_at           timestamp    NOT NULL,
    au_entry_session      varchar(200) NOT NULL,
    au_entry_hospital_id  uuid         NOT NULL,
    au_update_by          uuid NULL,
    au_update_at          timestamp NULL,
    au_update_session     varchar(200) NULL,
    au_update_hospital_id uuid NULL,
    au_sync_hospital_id   uuid NULL,
    au_sync_at            timestamp NULL,
    CONSTRAINT opd_prescription_medication_pkey PRIMARY KEY (id)
);

CREATE TABLE public.opd_patient_advices
(
    id                    id uuid NOT NULL,
    prescription_nc_id    varchar(500) NULL,
    patient_id            uuid NULL,
    doctor_id             uuid NULL,
    prescription_id       uuid NULL,
    advice_id             varchar(200) NULL,
    enabled               bool NULL,
    au_entry_by           uuid         NOT NULL,
    au_entry_at           timestamp    NOT NULL,
    au_entry_session      varchar(200) NOT NULL,
    au_entry_hospital_id  uuid         NOT NULL,
    au_update_by          uuid NULL,
    au_update_at          timestamp NULL,
    au_update_session     varchar(200) NULL,
    au_update_hospital_id uuid NULL,
    au_sync_hospital_id   uuid NULL,
    au_sync_at            timestamp NULL,
    CONSTRAINT opd_patient_advices_pkey PRIMARY KEY (id)
);

CREATE TABLE public.opd_physical_findings
(
    id                           uuid         NOT NULL,
    prescription_nc_id           varchar(500) NULL,
    prescription_id              uuid NULL,
    adimission_id                uuid NULL,
    dynamicgroup_id              uuid NULL, /* what does it means */
    dynamicgroup_text            varchar(500) NULL, /* what does it means */
    dynamicgroup_details_id      uuid NULL, /* what does it means */
    dynamicgroup_details_txt     varchar(500) NULL, /* what does it means */
    dynamicgroup_details_list_id uuid NULL, /* what does it means */
    dyngroupdtl_list_txt         varchar(500) NULL, /* what does it means */
    Serial_no                    int4 NULL,
    eye_indicator                int4 NULL,
    other_value                  varchar(500) NULL, /* what does it means */
    enabled                      bool NULL,
    au_entry_by                  uuid         NOT NULL,
    au_entry_at                  timestamp    NOT NULL,
    au_entry_session             varchar(200) NOT NULL,
    au_entry_hospital_id         uuid         NOT NULL,
    au_update_by                 uuid NULL,
    au_update_at                 timestamp NULL,
    au_update_session            varchar(200) NULL,
    au_update_hospital_id        uuid NULL,
    au_sync_hospital_id          uuid NULL,
    au_sync_at                   timestamp NULL,
    CONSTRAINT opd_physical_findings_pkey PRIMARY KEY (id)
);

CREATE TABLE public.ipd_request
(
    id                    uuid         NOT NULL,
    prescription_nc_id    varchar(500) NULL,
    prescription_id       uuid NULL,
    doctor_id             uuid NULL,
    doctor_name           varchar(200) NULL,
    patient_id            uuid NULL,
    patient_name          varchar(200) NULL,
    request_id            varchar(500) NULL,
    request_date          varchar(500) NULL,
    request_source        varchar(500) NULL,
    note                  varchar(500) NULL,
    enabled               bool NULL,
    au_entry_by           uuid         NOT NULL,
    au_entry_at           timestamp    NOT NULL,
    au_entry_session      varchar(200) NOT NULL,
    au_entry_hospital_id  uuid         NOT NULL,
    au_update_by          uuid NULL,
    au_update_at          timestamp NULL,
    au_update_session     varchar(200) NULL,
    au_update_hospital_id uuid NULL,
    au_sync_hospital_id   uuid NULL,
    au_sync_at            timestamp NULL,
    CONSTRAINT ipd_request_pkey PRIMARY KEY (id)
);
ALTER TABLE table_name DROP COLUMN column_name;

ALTER TABLE table_name ADD column_name varchar(255);

ALTER TABLE opd_prescription_investigation RENAME COLUMN investigation_type to investigation_status_enum_key;
ALTER TABLE opd_favorite_investigation RENAME COLUMN investigation_type to investigation_status_enum_key;

ALTER TABLE opd_favorite_investigation ADD COLUMN investigation_status_enum_key varchar(255);
ALTER TABLE opd_favorite_investigation ADD COLUMN investigation_type_enum_key varchar(255);

update opd_favorite_investigation set investigation_status_enum_key = ''
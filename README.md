### run with local profile
mvn spring-boot:run -P local

# deploy
cd /home/somch/somch_dev/opd-service ; \
sudo docker compose -f opd-docker-compose.yml --profile dev down ; \
sudo docker image rm  shaiful365/opd-service-0.0.1 ; \
git pull ; \
mvn clean package ; \
sudo docker build -t shaiful365/opd-service-0.0.1 . ; \
sudo docker compose -f opd-docker-compose.yml --profile dev up -d

### swagger
http://localhost:9015/api/v1/opd/swagger-ui/index.html


## Prescription Jasper Files

#### General Prescription => reports/jrxml/opd_general_prescriptionV1.jrxml
#### Emergency Prescription => reports/jrxml/emergency_prescriptionV1.jrxml
#### Eye Prescription Part 1 => reports/jrxml/eye_prescriptionPart1V1.jrxml
#### Eye Prescription Part 2 => reports/jrxml/eye_prescriptionPart2V1.jrxml
#### Dental Prescription => reports/jrxml/dental_prescriptionV1.jrxml
#### Therapy Prescription => reports/jrxml/therapy_prescriptionV1.jrxml
#### IPD General Prescription => reports/jrxml/ipd_general_prescriptionV1.jrxml
#### Nurse Prescription => reports/jrxml/nurse_prescriptionV1.jrxml
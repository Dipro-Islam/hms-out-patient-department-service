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

### run with local profile
mvn spring-boot:run -P local

### Run instruction
1 clone somch-common , then checkout to dev branch, then run: mvn clean install
2 clone gateway-service, registry-service, registration-service and opd-service. then checkout to dev branch.
then run: mvn spring-boot:run -P local
3 clone somch-portal , then checkout to dev branch, then run: npm start

# deploy
cd /home/somch/somch_dev/opd-service ; \
sudo docker-compose -f docker-compose.yml --profile dev down ; \
sudo docker image rm  shaiful365/opd-service-0.0.1 ; \
git pull ; \
mvn clean install ; \
sudo docker build -t shaiful365/opd-service-0.0.1 . ; \
sudo docker-compose -f docker-compose.yml --profile dev up -d

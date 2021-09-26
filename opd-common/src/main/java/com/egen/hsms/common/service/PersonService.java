package com.egen.hsms.common.service;

import com.egen.hsms.common.dto.PersonDto;
import com.egen.hsms.common.entity.Person;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.repository.PersonRepository;
import com.egen.hsms.common.utill.common.DateUtility;
import com.egen.hsms.common.utill.common.ObjectUtils;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PersonService {

    private final PersonRepository personRepository;

    @Autowired
    public PersonService(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }


    public void createPerson(PersonDto personDto) {
        Person person = new ModelMapper().map(personDto, Person.class);
        person.setStatus(ObjectUtils
                .requireNonNullElse(personDto.getStatus(), 1));
        personRepository.save(person);
    }

    public PersonDto getPersonById(Long id) {
        Optional<Person> personOptional = personRepository.findById(id);

        if(!personOptional.isPresent()) {
            throw new NotFoundException(String.format("Person not found with id [%s]", id));
        }

        return personOptional.map(person -> new ModelMapper().map(person, PersonDto.class))
                .orElse(new PersonDto());

    }

    public void updatePerson(Long id, PersonDto personDto) {

        Optional<Person> personOptional = personRepository.findById(id);

        if(!personOptional.isPresent()) {
            throw new NotFoundException(String.format("Person not found with id [%s]", id));
        }


        personOptional.ifPresent(person -> {
            person.setSalutation(ObjectUtils
                    .defaultIfNull(personDto.getSalutation()));
            person.setFullName(ObjectUtils
                    .defaultIfNull(personDto.getFullName()));
            person.setFirstName(ObjectUtils
                    .defaultIfNull(personDto.getFirstName()));
            person.setLastName(ObjectUtils
                    .defaultIfNull(personDto.getLastName()));
            person.setFatherName(ObjectUtils
                    .defaultIfNull(personDto.getFatherName()));
            person.setMotherName(ObjectUtils
                    .defaultIfNull(personDto.getMotherName()));
            person.setSpouseName(ObjectUtils
                    .defaultIfNull(personDto.getSpouseName()));
            person.setGenderTxt(ObjectUtils
                    .defaultIfNull(personDto.getGenderTxt()));
            person.setMaritalTxt(ObjectUtils
                    .defaultIfNull(personDto.getMaritalTxt()));
            person.setDob(DateUtility
                    .getDateOrNullElse(personDto.getDob()));
            person.setServiceUnitId(ObjectUtils
                    .defaultIfNull(personDto.getServiceUnitId()));
            person.setJoinDate(DateUtility
                    .getDateOrNullElse(personDto.getJoinDate()));
            person.setJobTitleId(ObjectUtils
                    .defaultIfNull(personDto.getJobTitleId()));
            person.setJobType(ObjectUtils
                    .defaultIfNull(personDto.getJobType()));
            person.setBloodGroup(ObjectUtils
                    .defaultIfNull(personDto.getBloodGroup()));
            person.setReligion(ObjectUtils
                    .defaultIfNull(personDto.getReligion()));
            person.setPhoneHome(ObjectUtils
                    .defaultIfNull(personDto.getPhoneHome()));
            person.setPhoneMobile(ObjectUtils
                    .defaultIfNull(personDto.getPhoneMobile()));
            person.setPhoneOffice(ObjectUtils
                    .defaultIfNull(personDto.getPhoneOffice()));
            person.setNationality(ObjectUtils
                    .defaultIfNull(personDto.getNationality()));
            person.setPresentAddress1(ObjectUtils
                    .defaultIfNull(personDto.getPresentAddress1()));
            person.setPresentAddress2(ObjectUtils
                    .defaultIfNull(personDto.getPresentAddress2()));
            person.setPresentAddress3(ObjectUtils
                    .defaultIfNull(personDto.getPresentAddress3()));
            person.setPresentAddressPost(ObjectUtils
                    .defaultIfNull(personDto.getPresentAddressPost()));
            person.setPresentAddressDist(ObjectUtils
                    .defaultIfNull(personDto.getPresentAddressDist()));
            person.setPresentAddressCountry(ObjectUtils
                    .defaultIfNull(personDto.getPresentAddressCountry()));
            person.setPresentCareOfAddress(ObjectUtils
                    .defaultIfNull(personDto.getPresentCareOfAddress()));
            person.setPermanentAddress1(ObjectUtils
                    .defaultIfNull(personDto.getPermanentAddress1()));
            person.setPermanentAddress2(ObjectUtils
                    .defaultIfNull(personDto.getPermanentAddress2()));
            person.setPermanentAddress3(ObjectUtils
                    .defaultIfNull(personDto.getPermanentAddress3()));
            person.setPermanentAddressDistrict(ObjectUtils
                    .defaultIfNull(personDto.getPermanentAddressDistrict()));
            person.setPermanentAddressPost(ObjectUtils
                    .defaultIfNull(personDto.getPermanentAddressPost()));
            person.setPermanentAddressCountry(ObjectUtils
                    .defaultIfNull(personDto.getPermanentAddressCountry()));
            person.setPreferredAddress(ObjectUtils
                    .defaultIfNull(personDto.getPreferredAddress()));
            person.setReferralInd(ObjectUtils
                    .defaultIfNull(personDto.getReferralInd()));
            person.setReportingInd(ObjectUtils
                    .defaultIfNull(personDto.getReportingInd()));
            person.setWsInd(ObjectUtils
                    .defaultIfNull(personDto.getWsInd()));
            person.setRepType(ObjectUtils
                    .defaultIfNull(personDto.getRepType()));
            person.setIntExtInd(ObjectUtils
                    .defaultIfNull(personDto.getIntExtInd()));
            person.setOpdConsultationInd(ObjectUtils
                    .defaultIfNull(personDto.getOpdConsultationInd()));
            person.setOpdAppointmentPol(ObjectUtils
                    .defaultIfNull(personDto.getOpdAppointmentPol()));
            person.setOpdConfeecollPol(ObjectUtils
                    .defaultIfNull(personDto.getOpdConfeecollPol()));
            person.setOpdConsultationFee(ObjectUtils
                    .defaultIfNull(personDto.getOpdConsultationFee()));
            person.setAvgDurationMin(ObjectUtils
                    .defaultIfNull(personDto.getAvgDurationMin()));
            person.setAvgLoadPerDay(ObjectUtils
                    .defaultIfNull(personDto.getAvgLoadPerDay()));
            person.setBlockLoad(ObjectUtils
                    .defaultIfNull(personDto.getBlockLoad()));
            person.setIpdConsultationInd(ObjectUtils
                    .defaultIfNull(personDto.getIpdConsultationInd()));
            person.setEmrConsultationFee(ObjectUtils
                    .defaultIfNull(personDto.getEmrConsultationFee()));
            person.setPrimaryDoctorInd(ObjectUtils
                    .defaultIfNull(personDto.getPrimaryDoctorInd()));
            person.setDutyDoctorInd(ObjectUtils
                    .defaultIfNull(personDto.getDutyDoctorInd()));
            person.setAnaestesiologisInd(ObjectUtils
                    .defaultIfNull(personDto.getAnaestesiologisInd()));
            person.setNurseInd(ObjectUtils
                    .defaultIfNull(personDto.getNurseInd()));
            person.setSampleCollInd(ObjectUtils
                    .defaultIfNull(personDto.getSampleCollInd()));
            person.setSurgeonInd(ObjectUtils
                    .defaultIfNull(personDto.getSurgeonInd()));
            person.setSpecializationId(ObjectUtils
                    .defaultIfNull(personDto.getSpecializationId()));
            person.setRoomNo(ObjectUtils
                    .defaultIfNull(personDto.getRoomNo()));
            person.setIpdConsultationFee(ObjectUtils
                    .defaultIfNull(personDto.getIpdConsultationFee()));
            person.setEmrConsultationFee(ObjectUtils
                    .defaultIfNull(personDto.getEmrConsultationFee()));
            person.setDayCareConsultationFee(ObjectUtils
                    .defaultIfNull(personDto.getDayCareConsultationFee()));
            person.setOpdConsultationFeeFl(ObjectUtils
                    .defaultIfNull(personDto.getOpdConsultationFeeFl()));
            person.setOpdConsultationFeeRp(ObjectUtils
                    .defaultIfNull(personDto.getOpdConsultationFeeRp()));
            person.setOpdConsultationPeriod(ObjectUtils
                    .defaultIfNull(personDto.getOpdConsultationPeriod()));
            person.setDaycareInd(ObjectUtils
                    .defaultIfNull(personDto.getDaycareInd()));
            person.setOpdConsultationFeeStaff(ObjectUtils
                    .defaultIfNull(personDto.getOpdConsultationFeeStaff()));
            person.setOffdayRemarks(ObjectUtils
                    .defaultIfNull(personDto.getOffdayRemarks()));
            person.setDoctorSignature(ObjectUtils
                    .defaultIfNull(personDto.getDoctorSignature()));
            person.setQualification(ObjectUtils
                    .defaultIfNull(personDto.getQualification()));
            person.setDegree1(ObjectUtils
                    .defaultIfNull(personDto.getDegree1()));
            person.setDegree2(ObjectUtils
                    .defaultIfNull(personDto.getDegree2()));
            person.setDegree3(ObjectUtils
                    .defaultIfNull(personDto.getDegree3()));
            person.setDegree4(ObjectUtils
                    .defaultIfNull(personDto.getDegree4()));
            person.setRemarks(ObjectUtils
                    .defaultIfNull(personDto.getRemarks()));
            person.setEmailPersonal(ObjectUtils
                    .defaultIfNull(personDto.getEmailPersonal()));
            person.setEmailOfficial(ObjectUtils
                    .defaultIfNull(personDto.getEmailOfficial()));
            person.setPassportNo(ObjectUtils
                    .defaultIfNull(personDto.getPassportNo()));
            person.setReportingTo(ObjectUtils
                    .defaultIfNull(personDto.getReportingTo()));
            person.setDrivingLicenceNo(ObjectUtils
                    .defaultIfNull(personDto.getDrivingLicenceNo()));
            person.setTinNo(ObjectUtils
                    .defaultIfNull(personDto.getTinNo()));
            person.setSsNo(ObjectUtils
                    .defaultIfNull(personDto.getSsNo()));
            person.setFaxNo(ObjectUtils
                    .defaultIfNull(personDto.getFaxNo()));
            person.setPresentCareOfAddress(ObjectUtils
                    .defaultIfNull(personDto.getPresentCareOfAddress()));
            person.setPlaceOfBirth(ObjectUtils
                    .defaultIfNull(personDto.getPlaceOfBirth()));
            person.setCardNo(ObjectUtils
                    .defaultIfNull(personDto.getCardNo()));
            person.setReferralNotTaken(ObjectUtils
                    .defaultIfNull(personDto.getReferralNotTaken()));
            person.setActIpdConsultationFee(ObjectUtils
                    .defaultIfNull(personDto.getActIpdConsultationFee()));
            person.setDueAllowed(ObjectUtils
                    .defaultIfNull(personDto.getDueAllowed()));
            person.setDocComInd(ObjectUtils
                    .defaultIfNull(personDto.getDocComInd()));
            person.setDocComPct(ObjectUtils
                    .defaultIfNull(personDto.getDocComPct()));
            person.setDocLicenceNo(ObjectUtils
                    .defaultIfNull(personDto.getDocLicenceNo()));
            person.setStatus(ObjectUtils
                    .requireNonNullElse(personDto.getStatus(),1));


            personRepository.save(person);
        });

    }

    public void changePersonStatus(Long id) {

        Optional<Person> personOptional = personRepository.findById(id);

        if(!personOptional.isPresent()) {
            throw new NotFoundException(String.format("Person not found with id [%s]", id));
        }

        personOptional.ifPresent(person -> {
            person.setStatus(0);
            personRepository.save(person);
        });
    }

    public List<PersonDto> getAllActiveEmployee() {
        return personRepository.findAllByStatus(1).stream()
                .map(person -> new ModelMapper().map(person, PersonDto.class))
                .collect(Collectors.toList());
    }
}

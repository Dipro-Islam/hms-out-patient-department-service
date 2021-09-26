package com.egen.hsms.common.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.validation.constraints.NotEmpty;

@Getter
@Setter
@ToString
public class PersonDto {

    private Long id;
    private String personUid;
    private String salutation;
    @NotEmpty
    private String fullName;
    private String firstName;
    private String lastName;
    private String fatherName;
    private String motherName;
    private String spouseName;
    private String genderTxt;
    private String maritalTxt;
    private String dob;
    private Integer serviceUnitId;
    private String joinDate;
    private Long jobTitleId;
    private String jobType;
    private String bloodGroup;
    private String religion;
    private String phoneHome;
    private String phoneMobile;
    private String phoneOffice;
    private String nationality;
    private String presentAddress1;
    private String presentAddress2;
    private String presentAddress3;
    private String presentAddressPost;
    private String presentAddressDist;
    private String presentAddressCountry;
    private String presentCareOfAddress;
    private String permanentAddress1;
    private String permanentAddress2;
    private String permanentAddress3;
    private String permanentAddressDistrict;
    private String permanentAddressPost;
    private String permanentAddressCountry;
    private String preferredAddress;
    private Integer referralInd;
    private Integer reportingInd;
    private Integer wsInd;
    private String repType;
    private Integer intExtInd;
    private Integer opdConsultationInd;
    private Integer opdAppointmentPol;
    private Integer opdConfeecollPol;
    private Integer opdConsultationFee;
    private Integer avgDurationMin;
    private Integer avgLoadPerDay;
    private Integer blockLoad;
    private Integer ipdConsultationInd;
    private Integer ermConsultationInd;
    private Integer primaryDoctorInd;
    private Integer dutyDoctorInd;
    private Integer anaestesiologisInd;
    private Integer nurseInd;
    private Integer sampleCollInd;
    private Integer surgeonInd;
    private Long specializationId;
    private Long roomNo;
    private Double ipdConsultationFee;
    private Double emrConsultationFee;
    private Double dayCareConsultationFee;
    private Double opdConsultationFeeFl;
    private Double opdConsultationFeeRp;
    private Double opdConsultationPeriod;
    private Double daycareInd;
    private Double opdConsultationFeeStaff;
    private Double offdayRemarks;
    private Double doctorSignature;
    private Double qualification;
    private Double degree1;
    private Double degree2;
    private Double degree3;
    private Double degree4;
    private Double remarks;
    private Double emailPersonal;
    private Double emailOfficial;
    private Double passportNo;
    private Double reportingTo;
    private String drivingLicenceNo;
    private String tinNo;
    private String ssNo;
    private String faxNo;
    private String peCareOfAddress;
    private String placeOfBirth;
    private String cardNo;
    private String referralNotTaken;
    private Double actIpdConsultationFee;
    private Integer discAllowed;
    private Integer dueAllowed;
    private Integer docComInd;
    private Double docComPct;
    private String docLicenceNo;
    private Integer status;
}

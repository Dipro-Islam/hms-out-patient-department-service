package com.egen.hsms.common.entity;


import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

@Entity
@Table(name = "mis_person")
@Getter
@Setter
public class Person extends Auditable<String>{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "person_pk_no")
    private Long id;

    @Column(name = "person_uid")
    private String personUid;

    @Column(name = "salutation")
    private String salutation;

    @Column(name = "full_name")
    private String fullName;

    @Column(name = "fname")
    private String firstName;

    @Column(name = "lname")
    private String lastName;

    @Column(name = "father_name")
    private String fatherName;

    @Column(name = "mother_name")
    private String motherName;

    @Column(name = "spouse_name")
    private String spouseName;

    @Column(name = "gender_txt")
    private String genderTxt;

    @Column(name = "marital_txt")
    private String maritalTxt;

    @JsonFormat(pattern = "dd/MM/yyyy")
    @Column(name = "dob")
    @Temporal(TemporalType.TIMESTAMP)
    private Date dob;

    @Column(name = "su_pk_no")
    private Integer serviceUnitId;

    @JsonFormat(pattern = "dd/MM/yyyy")
    @Column(name = "join_date")
    @Temporal(TemporalType.TIMESTAMP)
    private Date joinDate;

    @Column(name = "jobtitle_pk_no")
    private Long jobTitleId;

    @Column(name = "job_type")
    private String jobType;

    @Column(name = "blood_group")
    private String bloodGroup;

    @Column(name = "religion")
    private String religion;

    @Column(name = "phone_home")
    private String phoneHome;

    @Column(name = "phone_mobile")
    private String phoneMobile;

    @Column(name = "phone_office")
    private String phoneOffice;

    @Column(name = "nationality")
    private String nationality;

    @Column(name = "pe_addr1")
    private String presentAddress1;

    @Column(name = "pe_addr2")
    private String presentAddress2;

    @Column(name = "pe_addr3")
    private String presentAddress3;

    @Column(name = "pe_addr_post")
    private String presentAddressPost;

    @Column(name = "pe_addr_dist")
    private String presentAddressDist;

    @Column(name = "pe_addr_country")
    private String presentAddressCountry;

    @Column(name = "pr_care_of_addr")
    private String presentCareOfAddress;

    @Column(name = "pr_addr1")
    private String permanentAddress1;

    @Column(name = "pr_addr2")
    private String permanentAddress2;

    @Column(name = "pr_addr3")
    private String permanentAddress3;

    @Column(name = "pr_addr_dist")
    private String permanentAddressDistrict;

    @Column(name = "pr_addr_post")
    private String permanentAddressPost;

    @Column(name = "pr_addr_country")
    private String permanentAddressCountry;

    @Column(name = "prefered_addr")
    private String preferredAddress;

    @Column(name = "referal_ind")
    private Integer referralInd;

    @Column(name = "reporting_ind")
    private Integer reportingInd;

    @Column(name = "ws_ind")
    private Integer wsInd;

    @Column(name = "rep_type")
    private String repType;

    @Column(name = "int_ext_ind")
    private Integer intExtInd;

    @Column(name = "opd_consultation_ind")
    private Integer opdConsultationInd;

    @Column(name = "opd_appointment_pol")
    private Integer opdAppointmentPol;

    @Column(name = "opd_confeecoll_pol")
    private Integer opdConfeecollPol;

    @Column(name = "opd_consultation_fee")
    private Integer opdConsultationFee;

    @Column(name = "avg_duration_min")
    private Integer avgDurationMin;

    @Column(name = "avg_load_per_day")
    private Integer avgLoadPerDay;

    @Column(name = "block_load")
    private Integer blockLoad;

    @Column(name = "ipd_consultation_ind")
    private Integer ipdConsultationInd;

    @Column(name = "emr_consultation_ind")
    private Integer ermConsultationInd;

    @Column(name = "primary_doctor_ind")
    private Integer primaryDoctorInd;

    @Column(name = "duty_doctor_ind")
    private Integer dutyDoctorInd;

    @Column(name = "anaestesiologis_ind")
    private Integer anaestesiologisInd;

    @Column(name = "nurse_ind")
    private Integer nurseInd;

    @Column(name = "sample_coll_ind")
    private Integer sampleCollInd;

    @Column(name = "surgeon_ind")
    private Integer surgeonInd;

    @Column(name = "specialization_pk_no")
    private Long specializationId;

    @Column(name = "room_no")
    private Long roomNo;

    @Column(name = "ipd_consultation_fee")
    private Double ipdConsultationFee;

    @Column(name = "emr_consultation_fee")
    private Double emrConsultationFee;

    @Column(name = "daycare_consultation_fee")
    private Double dayCareConsultationFee;

    @Column(name = "opd_consultation_fee_fl")
    private Double opdConsultationFeeFl;

    @Column(name = "opd_consultation_fee_rp")
    private Double opdConsultationFeeRp;

    @Column(name = "opd_consultation_period")
    private Double opdConsultationPeriod;

    @Column(name = "daycare_ind")
    private Double daycareInd;

    @Column(name = "opd_consultation_fee_staff")
    private Double opdConsultationFeeStaff;

    @Column(name = "offday_remarks")
    private Double offdayRemarks;

    @Column(name = "doctor_signature")
    private Double doctorSignature;

    @Column(name = "qualification")
    private Double qualification;

    @Column(name = "degree1")
    private Double degree1;

    @Column(name = "degree2")
    private Double degree2;

    @Column(name = "degree3")
    private Double degree3;

    @Column(name = "degree4")
    private Double degree4;

    @Column(name = "remarks")
    private Double remarks;

    @Column(name = "email_personal")
    private Double emailPersonal;

    @Column(name = "email_official")
    private Double emailOfficial;

    @Column(name = "passport_no")
    private Double passportNo;

    @Column(name = "reporting_to")
    private Double reportingTo;

    @Column(name = "drivinglc_no")
    private String drivingLicenceNo;

    @Column(name = "tin_no")
    private String tinNo;

    @Column(name = "ss_no")
    private String ssNo;

    @Column(name = "fax_no")
    private String faxNo;

    @Column(name = "pe_care_of_addr")
    private String peCareOfAddress;

    @Column(name = "place_of_birth")
    private String placeOfBirth;

    @Column(name = "card_no")
    private String cardNo;

    @Column(name = "referral_not_teken")
    private String referralNotTaken;

    @Column(name = "act_ipd_consultation_fee")
    private Double actIpdConsultationFee;

//    @Column(name = "disc_aloewd")
//    private Integer discAllowed;

    @Column(name = "disc_aloewd")
    private Integer dueAllowed;

    @Column(name = "doc_com_ind")
    private Integer docComInd;

    @Column(name = "doc_com_pct")
    private Double docComPct;

    @Column(name = "doc_lic_no")
    private String docLicenceNo;

    @Column(name = "status")
    private Integer status;


}

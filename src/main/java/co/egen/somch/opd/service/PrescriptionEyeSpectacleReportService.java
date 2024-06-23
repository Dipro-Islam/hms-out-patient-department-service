package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionDto;
import co.egen.somch.common.dto.opd_service.request_dto.PrescriptionSearchDto;
import co.egen.somch.common.dto.registration_service.EmployeeDto;
import co.egen.somch.common.dto.registration_service.PatientRegInfoDto;
import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.opd.proxy.registration_service.dto.PatientRegistrationSearch;
import co.egen.somch.opd.proxy.registration_service.support.RegistrationSupport;
import co.egen.somch.opd.service.common.ReportResourceService;
import co.egen.somch.opd.service.enums.ReportResourceEnum;
import lombok.RequiredArgsConstructor;
import net.sf.jasperreports.engine.*;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Objects;
import java.util.function.Function;

import static co.egen.somch.common.utill.AgeUtil.AGE_SHORT_FORMATTER;
import static co.egen.somch.common.utill.AgeUtil.getAge;
import static co.egen.somch.common.utill.DateUtility.getDate;
import static co.egen.somch.common.utill.DateUtility.today;

@Service
@RequiredArgsConstructor
public class PrescriptionEyeSpectacleReportService {

    private final ReportResourceService reportResourceService;
    private final PrescriptionService prescriptionService;
    private final RegistrationSupport registrationSupport;
    private static final DecimalFormat df = new DecimalFormat("0.00");
    private Function<String, InputStream> function = this.getClass()::getResourceAsStream;

    public byte[] printEyePrescriptionSpectacles(String id) throws Exception {
        InputStream reportFile = this.getClass().getResourceAsStream("/reports/jrxml/eye_prescriptionPart2V1.jrxml");
        PrescriptionDto prescriptionDto = prescriptionService.getOnePrescription(new PrescriptionSearchDto().setId(id).setEnabled(true));
        PatientRegInfoDto patientRegInfoDto = registrationSupport.getPatientRegInfo(PatientRegistrationSearch.builder()
                .patientRegId(prescriptionDto.getPatientRegId())
                .build());
        if(Objects.isNull(prescriptionDto.getPrescriptionEyeDto())) {
            return new byte[0];
        }
        if(StringUtils.isEmpty(prescriptionDto.getPrescriptionEyeDto().getRightSphDv())
            && StringUtils.isEmpty(prescriptionDto.getPrescriptionEyeDto().getRightCylDv())
            && StringUtils.isEmpty(prescriptionDto.getPrescriptionEyeDto().getRightAxisDv())
            && StringUtils.isEmpty(prescriptionDto.getPrescriptionEyeDto().getRightVaDv())
            && StringUtils.isEmpty(prescriptionDto.getPrescriptionEyeDto().getLeftSphDv())
            && StringUtils.isEmpty(prescriptionDto.getPrescriptionEyeDto().getLeftCylDv())
            && StringUtils.isEmpty(prescriptionDto.getPrescriptionEyeDto().getLeftAxisDv())
            && StringUtils.isEmpty(prescriptionDto.getPrescriptionEyeDto().getLeftVaDv())) {
            return new byte[0];
        }
        EmployeeDto employeeDto = registrationSupport.getEmployeeById(prescriptionDto.getPrescribedById());
        var params = new HashMap<String, Object>();
        params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
        params.put("eGenerationLogo", reportResourceService.getResource(ReportResourceEnum.E_GENERATION_LOGO));
        params.put("marsLogo", reportResourceService.getResource(ReportResourceEnum.MARS_LOGO));
        params.put("printFormattedDateTime", reportResourceService.getCurrentDateTime());
        params.put("healthId", prescriptionDto.getDghsHealthId());
        params.put("patientRegId", prescriptionDto.getPatientRegId());
        params.put("patientName", prescriptionDto.getPatientName());
        params.put("coName", patientRegInfoDto.getPatientRegInfoCoDto().getCoName());
        params.put("gender", patientRegInfoDto.getPatientRegInfoBasicDto().getGenderName());
        params.put("age", getAge(getDate(patientRegInfoDto.getPatientRegInfoBasicDto().getDob()), today(), AGE_SHORT_FORMATTER));
        params.put("signatory", employeeDto.getSignatory());
        params.put("departmentName", prescriptionDto.getDepartmentName());
        params.put("prescriptionId", prescriptionDto.getPrescriptionNcId());
        params.put("visitDateTime", DateUtility.getStringFromDateTime(prescriptionDto.getPrescriptionDate(), "dd/MM/yyyy hh:mm a"));
        params.put("prescriptionEyeDto", prescriptionDto.getPrescriptionEyeDto());
        params.put("rightSphDv", Objects.nonNull(prescriptionDto.getPrescriptionEyeDto()) ? prescriptionDto.getPrescriptionEyeDto().getRightSphDv() : null);
        params.put("rightSphNv", Objects.nonNull(prescriptionDto.getPrescriptionEyeDto()) ? prescriptionDto.getPrescriptionEyeDto().getRightSphNv() : null);
        params.put("rightCylDv", Objects.nonNull(prescriptionDto.getPrescriptionEyeDto()) ? prescriptionDto.getPrescriptionEyeDto().getRightCylDv() : null);
        params.put("rightCylNv", Objects.nonNull(prescriptionDto.getPrescriptionEyeDto()) ? prescriptionDto.getPrescriptionEyeDto().getRightCylNv() : null);
        params.put("rightAxisDv", Objects.nonNull(prescriptionDto.getPrescriptionEyeDto()) ? prescriptionDto.getPrescriptionEyeDto().getRightAxisDv() : null);
        params.put("rightAxisNv", Objects.nonNull(prescriptionDto.getPrescriptionEyeDto()) ? prescriptionDto.getPrescriptionEyeDto().getRightAxisNv() : null);
        params.put("rightVaDv", Objects.nonNull(prescriptionDto.getPrescriptionEyeDto()) ? prescriptionDto.getPrescriptionEyeDto().getRightVaDv() : null);
        params.put("rightVaNv", Objects.nonNull(prescriptionDto.getPrescriptionEyeDto()) ? prescriptionDto.getPrescriptionEyeDto().getRightVaNv() : null);
        params.put("leftSphDv", Objects.nonNull(prescriptionDto.getPrescriptionEyeDto()) ? prescriptionDto.getPrescriptionEyeDto().getLeftSphDv() : null);
        params.put("leftSphNv", Objects.nonNull(prescriptionDto.getPrescriptionEyeDto()) ? prescriptionDto.getPrescriptionEyeDto().getLeftSphNv() : null);
        params.put("leftCylDv", Objects.nonNull(prescriptionDto.getPrescriptionEyeDto()) ? prescriptionDto.getPrescriptionEyeDto().getLeftCylDv() : null);
        params.put("leftCylNv", Objects.nonNull(prescriptionDto.getPrescriptionEyeDto()) ? prescriptionDto.getPrescriptionEyeDto().getLeftCylNv() : null);
        params.put("leftAxisDv", Objects.nonNull(prescriptionDto.getPrescriptionEyeDto()) ? prescriptionDto.getPrescriptionEyeDto().getLeftAxisDv() : null);
        params.put("leftAxisNv", Objects.nonNull(prescriptionDto.getPrescriptionEyeDto()) ? prescriptionDto.getPrescriptionEyeDto().getLeftAxisNv() : null);
        params.put("leftVaDv", Objects.nonNull(prescriptionDto.getPrescriptionEyeDto()) ? prescriptionDto.getPrescriptionEyeDto().getLeftVaDv() : null);
        params.put("leftVaNv", Objects.nonNull(prescriptionDto.getPrescriptionEyeDto()) ? prescriptionDto.getPrescriptionEyeDto().getLeftVaNv() : null);
        params.put("additionalRight", Objects.nonNull(prescriptionDto.getPrescriptionEyeDto()) ?
            Objects.requireNonNullElse(prescriptionDto.getPrescriptionEyeDto().getRightAdd(), "") : null);
        params.put("additionalLeft", Objects.nonNull(prescriptionDto.getPrescriptionEyeDto()) ?
            Objects.requireNonNullElse(prescriptionDto.getPrescriptionEyeDto().getLeftAdd(), "") : null);
        params.put("ipdDistance", Objects.nonNull(prescriptionDto.getPrescriptionEyeDto()) ? prescriptionDto.getPrescriptionEyeDto().getIpdDistance() : null);
        params.put("ipdNear", Objects.nonNull(prescriptionDto.getPrescriptionEyeDto()) ? prescriptionDto.getPrescriptionEyeDto().getIpdNear() : null);
        params.put("remarks", Objects.nonNull(prescriptionDto.getPrescriptionEyeDto()) ? prescriptionDto.getPrescriptionEyeDto().getSpectacleRemarks() : null);
        params.put("glassType", Objects.nonNull(prescriptionDto.getPrescriptionEyeDto()) ? prescriptionDto.getPrescriptionEyeDto().getGlassTypeName() : null);
        params.put("usageType", Objects.nonNull(prescriptionDto.getPrescriptionEyeDto()) ? prescriptionDto.getPrescriptionEyeDto().getUsageTypeName() : null);
        params.put("admissionRequestDepartment", PrescriptionReportUtil.getAdmissionRequestDepartmentName(prescriptionDto));
        params.put("ipdTransferDepartment", PrescriptionReportUtil.getIpdTransferRequestDepartmentNameTo(prescriptionDto));
        JasperReport jasperReport = JasperCompileManager.compileReport(reportFile);
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JREmptyDataSource());
        return JasperExportManager.exportReportToPdf(jasperPrint);
    }

}

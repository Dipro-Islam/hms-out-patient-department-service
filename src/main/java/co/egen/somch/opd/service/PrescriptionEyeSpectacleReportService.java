package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionDto;
import co.egen.somch.common.dto.registration_service.EmployeeDto;
import co.egen.somch.common.dto.registration_service.PatientRegInfoDto;
import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.opd.controller.request_dto.PrescriptionSearchDto;
import co.egen.somch.opd.proxy.registration_service.dto.PatientRegistrationSearch;
import co.egen.somch.opd.proxy.registration_service.support.RegistrationSupport;
import co.egen.somch.opd.service.common.ReportResourceService;
import co.egen.somch.opd.service.enums.ReportResourceEnum;
import lombok.RequiredArgsConstructor;
import net.sf.jasperreports.engine.*;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.text.DecimalFormat;
import java.util.HashMap;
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

        EmployeeDto employeeDto = registrationSupport.getEmployeeById(prescriptionDto.getPrescribedById());

        var params = new HashMap<String, Object>();

        params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
        params.put("eGenerationLogo", reportResourceService.getResource(ReportResourceEnum.E_GENERATION_LOGO));
        params.put("marsLogo", reportResourceService.getResource(ReportResourceEnum.MARS_LOGO));
        params.put("printFormattedDateTime", reportResourceService.getCurrentDateTime());
        params.put("serviceId", prescriptionDto.getPatientRegId());
        params.put("patientName", prescriptionDto.getPatientName());
        params.put("coName", patientRegInfoDto.getPatientRegInfoCoDto().getCoName());
        params.put("gender", patientRegInfoDto.getPatientRegInfoBasicDto().getGenderName());
        params.put("age", getAge(getDate(patientRegInfoDto.getPatientRegInfoBasicDto().getDob()), today(), AGE_SHORT_FORMATTER));
        params.put("signatory", employeeDto.getSignatory());
        params.put("departmentName", prescriptionDto.getDepartmentName());
        params.put("prescriptionId", prescriptionDto.getPrescriptionNcId());
        params.put("visitDateTime", DateUtility.getStringFromDateTime(prescriptionDto.getPrescriptionDate(), "dd/MM/yyyy hh:mm a"));
        params.put("prescriptionEyeDto", prescriptionDto.getPrescriptionEyeDto());

        params.put("rightSphDv", prescriptionDto.getPrescriptionEyeDto().getRightSphDv());
        params.put("rightSphNv", prescriptionDto.getPrescriptionEyeDto().getRightSphNv());
        params.put("rightCylDv", prescriptionDto.getPrescriptionEyeDto().getRightCylDv());
        params.put("rightCylNv", prescriptionDto.getPrescriptionEyeDto().getRightCylNv());
        params.put("rightAxisDv", prescriptionDto.getPrescriptionEyeDto().getRightAxisDv());
        params.put("rightAxisNv", prescriptionDto.getPrescriptionEyeDto().getRightAxisNv());
        params.put("rightVaDv", prescriptionDto.getPrescriptionEyeDto().getRightVaDv());
        params.put("rightVaNv", prescriptionDto.getPrescriptionEyeDto().getRightVaNv());

        params.put("leftSphDv", prescriptionDto.getPrescriptionEyeDto().getLeftSphDv());
        params.put("leftSphNv", prescriptionDto.getPrescriptionEyeDto().getLeftSphNv());
        params.put("leftCylDv", prescriptionDto.getPrescriptionEyeDto().getLeftCylDv());
        params.put("leftCylNv", prescriptionDto.getPrescriptionEyeDto().getLeftCylNv());
        params.put("leftAxisDv", prescriptionDto.getPrescriptionEyeDto().getLeftAxisDv());
        params.put("leftAxisNv", prescriptionDto.getPrescriptionEyeDto().getLeftAxisNv());
        params.put("leftVaDv", prescriptionDto.getPrescriptionEyeDto().getLeftVaDv());
        params.put("leftVaNv", prescriptionDto.getPrescriptionEyeDto().getLeftVaNv());

        params.put("additionalRight", prescriptionDto.getPrescriptionEyeDto().getRightAdd());
        params.put("additionalLeft", prescriptionDto.getPrescriptionEyeDto().getLeftAdd());

        params.put("ipd", prescriptionDto.getPrescriptionEyeDto().getIPd());

        params.put("remarks", prescriptionDto.getPrescriptionEyeDto().getSpectacleRemarks());

        params.put("glassType", prescriptionDto.getPrescriptionEyeDto().getGlassTypeName());
        params.put("usageType", prescriptionDto.getPrescriptionEyeDto().getUsageTypeName());

        JasperReport jasperReport = JasperCompileManager.compileReport(reportFile);
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JREmptyDataSource());

        return JasperExportManager.exportReportToPdf(jasperPrint);
    }
}

package co.egen.somch.opd.service;

import co.egen.somch.opd.dto.PrescriptionChiefComplaintDto;
import co.egen.somch.opd.dto.PrescriptionMedicationDto;
import co.egen.somch.opd.dto.PrescriptionPastHistoryDto;
import co.egen.somch.opd.service.common.ReportResourceService;
import co.egen.somch.opd.service.enums.ReportResourceEnum;
import lombok.RequiredArgsConstructor;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.HashMap;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PrescriptionReportService {

    private final ReportResourceService reportResourceService;


    public byte[] printPrescriptionGeneral() throws Exception{

        InputStream reportFile = this.getClass()
                .getResourceAsStream("/reports/jrxml/general_prescriptionV1.jrxml");

        var params = new HashMap<String, Object>();

        params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
        params.put("eGenerationLogo", reportResourceService.getResource(ReportResourceEnum.E_GENERATION_LOGO));
        params.put("marsLogo", reportResourceService.getResource(ReportResourceEnum.MARS_LOGO));
        params.put("serviceId", "123456");
        params.put("patientName", "Mahadi Hasan");
        params.put("coName", "Mizanur Rahman");
        params.put("gender", "Male");
        params.put("age", "32");
        params.put("departmentName", "Pediatrics");
        params.put("prescriptionId", "P12338838009");
        params.put("visitDateTime", reportResourceService.getCurrentDateTime());
        params.put("chiefCom", new JRBeanCollectionDataSource(List.of(
                PrescriptionChiefComplaintDto.builder().chiefComplaint("Headache").build(),
                PrescriptionChiefComplaintDto.builder().chiefComplaint("Fever with headache for 5 day(s)").build(),
                PrescriptionChiefComplaintDto.builder().chiefComplaint("Fever for 5 day(s)").build()
        )));
        params.put("pastHistoryList", new JRBeanCollectionDataSource(List.of(
                PrescriptionPastHistoryDto.builder().pastHistory("Diabetes insipidus (di)").build(),
                PrescriptionPastHistoryDto.builder().pastHistory("Irritable bowel disease (ibd)").build()
        )));
        params.put("medicinesList", new JRBeanCollectionDataSource(List.of(
                PrescriptionMedicationDto.builder().prescribedByName("Tab. PREGABA (Paracetamol 500 mg + Caffeine 65mg) [Iv] 1+1+1 Before meal [5 Day(s)] Qty 15").build(),
                PrescriptionMedicationDto.builder().prescribedByName("Tab. TAB. SOLIDER (Paracetamol 500 mg + Caffeine 65 mg) [Iv] 1+1+0 Before meal [5 Week(s)] Qty 70").build(),
                PrescriptionMedicationDto.builder().prescribedByName("Tab. TAB. SOLIDER (Paracetamol 500 mg + Caffeine 65 mg) [Iv] 1+1+1 Before meal [9 Day(s)] Qty 27").build()

        )));

        JasperReport jasperReport = JasperCompileManager.compileReport(reportFile);
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JREmptyDataSource());

        return JasperExportManager.exportReportToPdf(jasperPrint);
    }


}

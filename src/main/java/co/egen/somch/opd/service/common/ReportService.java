package co.egen.somch.opd.service.common;

import lombok.extern.slf4j.Slf4j;
import net.sf.jasperreports.engine.*;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.Map;

@Service
@Slf4j
public class ReportService {

    public byte[] generateByte(String jasperBuildFileLocation, Map<String, Object> params, JRDataSource dataSource) {
        try {
            InputStream reportFile = this.getClass().getResourceAsStream(jasperBuildFileLocation);
            JasperReport jasperReport = JasperCompileManager.compileReport(reportFile);
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, dataSource);
            return JasperExportManager.exportReportToPdf(jasperPrint);
        } catch (JRException e) {
            e.printStackTrace();
            throw new RuntimeException("generating pdf error");
        }
    }


}

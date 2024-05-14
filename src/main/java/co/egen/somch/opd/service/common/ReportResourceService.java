package co.egen.somch.opd.service.common;

import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.opd.service.enums.ReportResourceEnum;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Service
@RequiredArgsConstructor
public class ReportResourceService {

    public static final String DD_MM_YYYY_HH_MM_A = "dd/MM/yyyy hh:mm a";
    private Function<String, InputStream> functionInputStream = this.getClass()::getResourceAsStream;
    private Map<ReportResourceEnum, BufferedImage> cashResource = new HashMap<>();

    @PostConstruct
    public void loadAllResource() {
        try {
            cashResource.put(ReportResourceEnum.SOMCH_LOGO, ImageIO.read(functionInputStream.apply("/reports/images/somch_logo.png")));
            cashResource.put(ReportResourceEnum.E_GENERATION_LOGO, ImageIO.read(functionInputStream.apply("/reports/images/eGeneration.png")));
            cashResource.put(ReportResourceEnum.MARS_LOGO, ImageIO.read(functionInputStream.apply("/reports/images/mars.png")));
            cashResource.put(ReportResourceEnum.BCC_LOGO, ImageIO.read(functionInputStream.apply("/reports/images/bcc-logo.png")));
            cashResource.put(ReportResourceEnum.SUST_LOGO, ImageIO.read(functionInputStream.apply("/reports/images/sust-logo.png")));
            cashResource.put(ReportResourceEnum.RX_LOGO, ImageIO.read(functionInputStream.apply("/reports/images/rx.png")));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public BufferedImage getResource(ReportResourceEnum resourceEnum) {
        return cashResource.get(resourceEnum);
    }

    public String getCurrentDateTime() {
        return DateUtility.getStringFromDateTime(LocalDateTime.now(), DD_MM_YYYY_HH_MM_A);
    }

    public String getReportAddress() {
        return new StringBuilder()
            .append( "Medical Road, Kajolshah, Sylhet-3100, Bangladesh Tel:02996640250/02996640247")
            .toString();
    }

    public String getReportContact() {
        return new StringBuilder()
            .append( "Mob: 01716114516, Email: magomch@hospi.dghs.gov.bd")
            .toString();
    }




}

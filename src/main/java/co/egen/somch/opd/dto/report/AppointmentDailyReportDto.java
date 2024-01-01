package co.egen.somch.opd.dto.report;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Objects;

@Getter
@Setter
public class AppointmentDailyReportDto {

  private LocalDate appointmentDate;
  private String appointmentDateFormatted;

  private String departmentId;
  private String departmentName;

  private Integer age;
  private String gender;

  private boolean isIndoor;

  private Long zeroTo4Male;
  private Long zeroTo4Female;
  private Long zeroTo4Total;

  private Long fiveTo14Male;
  private Long fiveTo14Female;
  private Long fiveTo14Total;

  private Long fifteenTo24Male;
  private Long fifteenTo24Female;
  private Long fifteenTo24Total;

  private Long twentyFiveTo49Male;
  private Long twentyFiveTo49Female;
  private Long twentyFiveTo49Total;

  private Long above50Male;
  private Long above50Female;
  private Long above50Total;

  private Long grandTotalMale;
  private Long grandTotalFemale;
  private Long grantTotalAll;

  private Long indoorTotalMale;
  private Long indoorTotalFemale;

  public void setZeroTo4Total() {
    this.zeroTo4Total = Objects.requireNonNullElse(zeroTo4Male, 0L) +  Objects.requireNonNullElse(zeroTo4Female, 0L);;
  }

  public void setFiveTo14Total() {
    this.fiveTo14Total = Objects.requireNonNullElse(fiveTo14Male, 0L) +  Objects.requireNonNullElse(fiveTo14Female, 0L);;
  }

  public void setFifteenTo24Total() {
    this.fifteenTo24Total = Objects.requireNonNullElse(fifteenTo24Male, 0L) +  Objects.requireNonNullElse(fifteenTo24Female, 0L);
  }

  public void setTwentyFiveTo49Total() {
    this.twentyFiveTo49Total = Objects.requireNonNullElse(twentyFiveTo49Male, 0L) +  Objects.requireNonNullElse(twentyFiveTo49Female, 0L);
  }

  public void setAbove50Total() {
    this.above50Total = Objects.requireNonNullElse(above50Male, 0L) +  Objects.requireNonNullElse(above50Female, 0L);
  }


  public void setGrandTotalMale() {
    this.grandTotalMale = zeroTo4Male + fiveTo14Male + fifteenTo24Male + twentyFiveTo49Male + above50Male;
  }

  public void setGrandTotalFemale() {
    this.grandTotalFemale = zeroTo4Female + fiveTo14Female + fifteenTo24Female + twentyFiveTo49Female + above50Female;;
  }

  public void setGrantTotalAll() {
    this.grantTotalAll = grandTotalMale+grandTotalFemale;
  }
}

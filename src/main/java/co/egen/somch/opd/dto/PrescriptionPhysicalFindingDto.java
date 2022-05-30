//package co.egen.somch.opd.dto;
//
//import com.fasterxml.jackson.annotation.JsonFormat;
//import lombok.AllArgsConstructor;
//import lombok.Builder;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//import lombok.experimental.Accessors;
//import org.springframework.format.annotation.DateTimeFormat;
//
//import java.time.LocalDateTime;
//
//@Data
//@Builder
//@Accessors(chain = true)
//@NoArgsConstructor
//@AllArgsConstructor
//public class PhysicalFindingDto {
//  private String id;
//  private PrescriptionDto prescriptionDto;
//  private String prescriptionId;
//  private String admissionId;
//  private DynamicGroupDto dynamicGroupDto;
//  private String dynamicGroupId;
//  private String dynamicGroupName;
//  private DynamicGroupDetailDto dynamicGroupDetailDto;
//  private String dynamicGroupDetailId;
//  private String dynamicGroupDetailName;
//  private DynamicGroupDetailRelationDto dynamicGroupDetailRelationDto;
//  private String dynamicGroupDetailRelationId;
//  private String dynamicGroupDetailRelationName;
//  private String serialNo;
//  private String eyeIndicator;
//  private String otherValue;
//  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
//  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
//  private LocalDateTime createdDate;
//  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
//  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
//  private LocalDateTime lastModifiedDate;
//}

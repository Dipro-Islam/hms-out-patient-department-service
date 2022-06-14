package co.egen.somch.opd.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.temp.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.beanutils.PropertyUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping(path = "/temp", produces = {"application/json"})
@Slf4j
@RequiredArgsConstructor
public class TempController {
  private final ApiResponseEntityFactory responseFactory;

  @PostMapping("/search/generic")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Object>> genericSearch(@RequestBody SearchDto searchDto) {
    try {
      var dto = List.of(
          new GenericDto("1", "Flexi"),
          new GenericDto("2", "Tylace"),
          new GenericDto("3", "Virux"),
          new GenericDto("4", "Almex"));

      return responseFactory.getResponse(getObjectList(dto, searchDto.getPropertyName(), searchDto.getSearchTerm()));
    } catch (Exception e) {
      log.error("Error in getting  {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search/medicine-brand")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Object>> medicineBrandSearch(@RequestBody SearchDto searchDto) {
    try {

      var dto = List.of(
          new MedicineBrandDto("1", "3RD Cef", "1", "1", "1", "3ml"),
          new MedicineBrandDto("2", "A-Card", "1", "3", "2", "5mm"),
          new MedicineBrandDto("3", "5-Fluril", "2", "4", "3", "20ml"),
          new MedicineBrandDto("4", "A-Cal D", "3", "5", "4", "50mg"),
          new MedicineBrandDto("5", "3Bion", "4", "6", "5", "10mg"));


      return responseFactory.getResponse(getObjectList(dto, searchDto.getPropertyName(), searchDto.getSearchTerm()));
    } catch (Exception e) {
      log.error("Error in getting  {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search/route")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Object>> routeSearch(@RequestBody SearchDto searchDto) {
    try {

      var dto = List.of(
          new RouteDto("1", "Oral"),
          new RouteDto("2", "Rectal"),
          new RouteDto("3", "Transdermal"),
          new RouteDto("4", "Topical"),
          new RouteDto("5", "Pulmonary"),
          new RouteDto("6", "Injection"));


      return responseFactory.getResponse(getObjectList(dto, searchDto.getPropertyName(), searchDto.getSearchTerm()));
    } catch (Exception e) {
      log.error("Error in getting  {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search/pack-type")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Object>> packTypeSearch(@RequestBody SearchDto searchDto) {
    try {

      var dto = List.of(
          new PackTypeDto("1", "Syrup", "ml"),
          new PackTypeDto("2", "Lotion", "mm"),
          new PackTypeDto("3", "Spray", "ml"),
          new PackTypeDto("4", "Tablet", "mg"),
          new PackTypeDto("5", "Capsule", "mg"));


      return responseFactory.getResponse(getObjectList(dto, searchDto.getPropertyName(), searchDto.getSearchTerm()));
    } catch (Exception e) {
      log.error("Error in getting  {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search/dose")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Object>> doseSearch(@RequestBody SearchDto searchDto) {
    try {

      var dto = List.of(
          new DoseDto("1", "1+1+1"),
          new DoseDto("2", "0+0+1"),
          new DoseDto("3", "0+1+1"),
          new DoseDto("4", "1+0+1"),
          new DoseDto("5", "1+0+0"),
          new DoseDto("6", "1+1+0"));


      return responseFactory.getResponse(getObjectList(dto, searchDto.getPropertyName(), searchDto.getSearchTerm()));
    } catch (Exception e) {
      log.error("Error in getting  {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search/investigation")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Object>> investigationSearch(@RequestBody SearchDto searchDto) {
    try {

      var dto = List.of(
          new InvestigationDto("1", "CBC", "Pathology"),
          new InvestigationDto("2", "ESR", "Pathology"),
          new InvestigationDto("3", "Glucose", "Pathology"),
          new InvestigationDto("4", "Lipid Profile", "Pathology"),
          new InvestigationDto("5", "KFT", "Pathology"),
          new InvestigationDto("6", "Creatinine", "Pathology"),
          new InvestigationDto("7", "X-ray", "Radiology"),
          new InvestigationDto("8", "MRI", "Radiology"),
          new InvestigationDto("9", "CT", "Radiology"));


      return responseFactory.getResponse(getObjectList(dto, searchDto.getPropertyName(), searchDto.getSearchTerm()));
    } catch (Exception e) {
      log.error("Error in getting  {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  private <T> List<T> getObjectList(List<T> list, String propName, String value) throws InvocationTargetException, IllegalAccessException, NoSuchMethodException {
    List<T> temp = new ArrayList<>();
    for (T o : list) {
      String r = (String) PropertyUtils.getSimpleProperty(o, propName);
      if (r.toLowerCase().contains(value.toLowerCase())) {
        temp.add(o);
      }
    }
    return temp;
  }
}

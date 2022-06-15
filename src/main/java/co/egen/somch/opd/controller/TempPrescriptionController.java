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
public class TempPrescriptionController {
  private final ApiResponseEntityFactory responseFactory;

  @PostMapping("/search/generic")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Object>> genericSearch(@RequestBody SearchDto searchDto) {
    try {
      var dto = List.of(
          new GenericDto("1", "Flexi"),
          new GenericDto("2", "Tylace"),
          new GenericDto("3", "Virux"),
          new GenericDto("4", "Almex"),

          new GenericDto("5", "Paracetamol 500 mg"),
          new GenericDto("6", "Ciprofloxacin 500 mg"),
          new GenericDto("7", "Moxacil/Novamox"),
          new GenericDto("8", "Esomeprazole 40 mg"),
          new GenericDto("9", "Paracetamol 500 mg + Caffeine 65 mg"));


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
          new MedicineBrandDto("5", "3Bion", "4", "6", "5", "10mg"),
          new MedicineBrandDto("6", "Napa 500mg", "5", "6", "4", "10mg"),
          new MedicineBrandDto("7", "Ciprocin 500mg", "6", "6", "4", "10mg"),
          new MedicineBrandDto("8", "Moxacil/Novamox", "7", "6", "5", "10mg"),
          new MedicineBrandDto("9", "Esomep", "8", "6", "5", "10mg"),
          new MedicineBrandDto("10", "KACIN", "9", "6", "6", "10mg"),
          new MedicineBrandDto("11", "DEXTROSE", "9", "6", "6", "10mg"),
          new MedicineBrandDto("12", "CEF-3", "9", "6", "3", "10mg"),
          new MedicineBrandDto("13", "TUSCA PLUS", "9", "6", "3", "10mg"));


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
          new PackTypeDto("5", "Capsule", "mg"),
          new PackTypeDto("6", "Injection", "mg"));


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
          new InvestigationDto("2", "CBC with ESR", "Pathology"),
          new InvestigationDto("3", "Lipid Profile", "Pathology"),
          new InvestigationDto("4", "Serum Creatinine", "Pathology"),
          new InvestigationDto("5", "Serum Electrolytes", "Pathology"),
          new InvestigationDto("6", "TSH", "Pathology"),
          new InvestigationDto("7", "T3", "Pathology"),
          new InvestigationDto("8", "T4", "Pathology"),
          new InvestigationDto("9", "Urine R/M/E", "Pathology"),
          new InvestigationDto("10", "Serum Urea", "Pathology"),
          new InvestigationDto("11", "Random Blood Sugar (RBS)", "Pathology"),
          new InvestigationDto("12", "CA 125", "Pathology"),
          new InvestigationDto("13", "RAY-X Chest P/A View (100%)", "Radiology"),
          new InvestigationDto("14", "ray-X Chest P/A View", "Radiology"),
          new InvestigationDto("15", "Ct Scan Of Brain", "Radiology"),
          new InvestigationDto("16", "CT Scan of Abdomen (Plain)", "Radiology"),
          new InvestigationDto("17", "MRI of Brain Contrast", "Radiology"),
          new InvestigationDto("18", "CT Scan Angiogram of Chest", "Radiology"),
          new InvestigationDto("19", "RAY-X Ankle Jt B/V (Digital)", "Radiology"),
          new InvestigationDto("20", "MRI of NECK", "Radiology"),
          new InvestigationDto("21", "RAY-X LT. finger B/V", "Radiology"),
          new InvestigationDto("22", "MRI BRAIN WITH ORBIT", "Radiology"),
          new InvestigationDto("23", "USG Of Pregnancy Profile P/P", "Radiology"),
          new InvestigationDto("24", "USG OF LOWER ABDOMEN", "Radiology"),
          new InvestigationDto("25", "USG OF LT THIGH & HIP", "Radiology"));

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

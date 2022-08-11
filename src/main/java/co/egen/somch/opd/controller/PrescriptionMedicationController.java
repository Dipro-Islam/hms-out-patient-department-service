package co.egen.somch.opd.controller;

import co.egen.somch.common.dto.opd_service.request_response.PrescriptionMedicationReplaceRequestResponseDto;
import co.egen.somch.common.dto.opd_service.request_response.PrescriptionMedicationRequestResponseDto;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.PrescriptionMedicationSearchDto;
import co.egen.somch.opd.service.PrescriptionMedicationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Objects;

@RestController
@RequestMapping(path = "/prescription-medication", produces = {"application/json"})
@RequiredArgsConstructor
@Slf4j
public class PrescriptionMedicationController {
    private final ApiResponseEntityFactory responseFactory;
    private final PrescriptionMedicationService prescriptionMedicationService;

    @PostMapping("/search")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<Page<PrescriptionMedicationRequestResponseDto>>> searchPrescriptionMedication(@RequestBody PrescriptionMedicationSearchDto searchDto) {
        try {
            if (Objects.nonNull(searchDto.getPage())) {
                return responseFactory.getResponse(prescriptionMedicationService.searchPrescriptionMedicationPage(searchDto));
            } else {
                return responseFactory.getResponse(prescriptionMedicationService.searchPrescriptionMedicationList(searchDto));
            }
        } catch (Exception e) {
            log.error("Error in getting all prescription medication {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

//    @GetMapping("/quantity/{id}")
//    @PreAuthorize("hasAnyRole('system-admin')")
//    public ResponseEntity<ApiResponse<List<PrescriptionMedicationQuantityDto>>> getPrescriptionMedicationQuantityByPrescriptionId(@PathVariable("id") String prescriptionId) {
//        try {
//            return responseFactory.getResponse(prescriptionMedicationService.getPrescriptionMedicationQuantityByPrescriptionId(prescriptionId));
//        } catch (NotFoundException e) {
//            log.warn("{}", e.getMessage());
//            return responseFactory.notFound(e.getMessage());
//        } catch (Exception e) {
//            log.error("Error in getting prescription by id {}", e.getMessage());
//            return responseFactory.errorResponse("Error");
//        }
//    }

    @PutMapping("/replace-quantity")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<PrescriptionMedicationReplaceRequestResponseDto>> updatePrescriptionMedicationReplaceData(@RequestBody PrescriptionMedicationReplaceRequestResponseDto prescriptionMedicationReplaceRequestResponseDto) {
        try {
            return responseFactory.getResponse(prescriptionMedicationService.updatePrescriptionMedicationReplaceData(prescriptionMedicationReplaceRequestResponseDto));
        } catch (Exception e) {
            log.error("Error in getting all prescription medication {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

}

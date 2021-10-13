package com.egen.hsms.opd.controller;

import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.opd.dto.HospitalDTO;
import com.egen.hsms.opd.service.HospitalService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

import static com.egen.hsms.opd.util.StaticData.*;

@RestController
@RequestMapping("/v1/hospital")
public class HospitalController {

    private static final Logger logger = LoggerFactory.getLogger(HospitalController.class);

    private final HospitalService hospitalService;
    private final ApiResponseEntityFactory apiResponse;

    @Autowired
    public HospitalController(HospitalService hospitalService,
                              ApiResponseEntityFactory apiResponse) {
        this.hospitalService = hospitalService;
        this.apiResponse = apiResponse;
    }

    @PreAuthorize("hasRole('MANAGE_HOSPITAL')")
    @PostMapping("/registration")
    public ResponseEntity<Object> save(@Valid @RequestBody HospitalDTO hospitalDTO) {

        try {
            hospitalService.saveHospitalInformation(hospitalDTO);
            return apiResponse.saveResponse(HOSPITAL_DATA_SAVE_MESSAGE);
        } catch (Exception e) {
            logger.error(LOGGER_SAVE_ERROR_MESSAGE, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }

    }

    @PreAuthorize("hasRole('VIEW_HOSPITAL')")
    @GetMapping("/all")
    public ResponseEntity<?> getAll() {

        try {
            List<HospitalDTO> hospitalList = hospitalService.getAllHospital();
            return apiResponse.getResponse(hospitalList);
        } catch (Exception e) {
            logger.error(LOGGER_GET_ALL_DATA, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }
    }

    @PreAuthorize("hasRole('VIEW_HOSPITAL')")
    @GetMapping("/by/{id}")
    public ResponseEntity<?> getById(@PathVariable("id") Long id) {

        try {
            HospitalDTO hospital = hospitalService.getHospitalById(id);
            return apiResponse.getResponse(hospital);
        } catch (Exception e) {
            logger.error(LOGGER_GET_DATA, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }

    }


    @PreAuthorize("hasRole('MANAGE_HOSPITAL')")
    @PutMapping("/{id}")
    public ResponseEntity<?> updateHospitalInformation(@PathVariable("id") Long id,
                                                       @RequestBody HospitalDTO hospital) {

        try {
            hospitalService.updateHospitalById(id, hospital);
            return apiResponse.updateResponse(HOSPITAL_DATA_UPDATE);
        } catch (Exception e) {
            logger.error(LOGGER_UPDATE_HOSPITAL_DATA, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }

    }


    @PreAuthorize("hasRole('MANAGE_HOSPITAL')")
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteHospitalInformation(@PathVariable("id") Long id) {

        try {
            hospitalService.deleteHospitalById(id);
            return apiResponse.updateResponse(HOSPITAL_DATA_DELETE);

        } catch (Exception e) {
            logger.error(LOGGER_UPDATE_ERROR, e.getMessage());
            return apiResponse.errorResponse(ERROR, e);
        }

    }


}

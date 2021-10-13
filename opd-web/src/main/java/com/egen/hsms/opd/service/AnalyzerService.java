package com.egen.hsms.opd.service;


import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.opd.dto.AnalyzerDto;
import com.egen.hsms.opd.entity.Analyzer;
import com.egen.hsms.opd.repository.AnalyzerRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;

@Service
public class AnalyzerService {
    private static final Logger logger = LoggerFactory.getLogger(AnalyzerService.class);
    private static final String ANALYZER_ID_NOT_FOUND = "Analyzer id not found !";
    private static final String ANALYZER_UPDATE_SUCCESSFUL = "Analyzer update successful !";
    private static final String ANALYZE_SAVE_SUCCESSFUL = "Analyze data save successful !";
    private static final String ANALYZER_NAME_IS_REQUIRED = "Analyzer name is required !";
    private static final String ANALYZER_DELETED_SUCCESSFUL = "Analyzer deleted successful !";

    @Autowired
    private AnalyzerRepository analyzerRepository;
    @Autowired
    private ApiResponseEntityFactory responseFactory;


    public ResponseEntity<?> saveAnalyzer(AnalyzerDto analyzerDto) {
        try {
            Analyzer analyzer = new Analyzer();
            if (analyzerDto.getAnalyzerName() == null || analyzerDto.getAnalyzerName() == "") {
                return responseFactory.notFound(ANALYZER_NAME_IS_REQUIRED);
            }
            analyzer.setAnalyzerName(analyzerDto.getAnalyzerName());
            analyzer.setTestStructNo(analyzerDto.getTestStructNo());
            analyzer.setMachineAttribute(analyzerDto.getMachineAttribute());
            analyzer.setAnalyzerNo(analyzerDto.getAnalyzerNo());
            analyzer.setPanelAttribute(analyzerDto.getPanelAttribute());
            analyzer.setNormalResult(analyzerDto.getNormalResult());
            analyzer.setAnalyzerAttributeUid(analyzerDto.getAnalyzerAttributeUid());
            analyzer.setUnit(analyzerDto.getUnit());
//            analyzer.setStatus(Integer.parseInt(analyzerDto.getStatus().toString()));
            analyzerRepository.save(analyzer);
            return responseFactory.saveResponse(ANALYZE_SAVE_SUCCESSFUL);
        } catch (Exception ex) {
            ex.printStackTrace();
            logger.error("Error in patient registration {}", ex.getMessage());
            return responseFactory.errorResponse("Error", ex);
        }
    }

    public ResponseEntity<?> updateAnalyzer(AnalyzerDto analyzerDto) {
        try {
            Optional<Analyzer> analyzerOpt = analyzerRepository.findById(analyzerDto.getId());
            if (!analyzerOpt.isPresent()) {
                return responseFactory.notFound(ANALYZER_ID_NOT_FOUND);
            }
            Analyzer analyzer = analyzerOpt.get();
            analyzer.setAnalyzerName(analyzerDto.getAnalyzerName());
            analyzer.setTestStructNo(analyzerDto.getTestStructNo());
            analyzer.setMachineAttribute(analyzerDto.getMachineAttribute());
            analyzer.setAnalyzerNo(analyzerDto.getAnalyzerNo());
            analyzer.setPanelAttribute(analyzerDto.getPanelAttribute());
            analyzer.setNormalResult(analyzerDto.getNormalResult());
            analyzer.setAnalyzerAttributeUid(analyzerDto.getAnalyzerAttributeUid());
            analyzer.setUnit(analyzerDto.getUnit());
//            analyzer.setStatus(Integer.parseInt(analyzerDto.getStatus().toString()));
            analyzerRepository.save(analyzer);
            return responseFactory.saveResponse(ANALYZER_UPDATE_SUCCESSFUL);
        } catch (Exception ex) {
            ex.printStackTrace();
            logger.error("Error in patient registration {}", ex.getMessage());
            return responseFactory.errorResponse("Error", ex);
        }
    }

    public ResponseEntity<?> getAllAnalyzer(int page, int size) {
        try {
            PageRequest pageRequest = PageRequest.of(page, size,Sort.by("id").descending());
            return ResponseEntity.ok(analyzerRepository.findAll(pageRequest).getContent());
        } catch (Exception ex) {
            ex.printStackTrace();
            logger.error("Error in patient registration {}", ex.getMessage());
            return responseFactory.errorResponse("Error", ex);
        }
    }

    public ResponseEntity deleteAnalyzer(String id) {
        try {
            Optional<Analyzer> analyzerOpt = analyzerRepository.findById(Long.parseLong(id));
            if (!analyzerOpt.isPresent()) {
                return responseFactory.notFound(ANALYZER_ID_NOT_FOUND);
            }
            analyzerRepository.delete(analyzerOpt.get());
            return responseFactory.deleteResponse(ANALYZER_DELETED_SUCCESSFUL);
        } catch (Exception ex) {
            ex.printStackTrace();
            logger.error("Error in patient registration {}", ex.getMessage());
            return responseFactory.errorResponse("Error", ex);
        }

    }
}

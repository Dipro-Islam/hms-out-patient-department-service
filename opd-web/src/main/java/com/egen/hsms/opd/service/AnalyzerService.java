package com.egen.hsms.opd.service;


import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.opd.dto.AnalyzerDto;
import com.egen.hsms.opd.dto.PathologyItemDto;
import com.egen.hsms.opd.entity.Analyzer;
import com.egen.hsms.opd.entity.PathologyItem;
import com.egen.hsms.opd.repository.AnalyzerRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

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


    public ResponseEntity<?> save(AnalyzerDto analyzerDto) {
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
        if (analyzerDto.getStatus().toString().equals("true")) {
            analyzer.setStatus(0);
        } else {
            analyzer.setStatus(1);
        }
        analyzerRepository.save(analyzer);
        return responseFactory.saveResponse(ANALYZE_SAVE_SUCCESSFUL);
    }

    public ResponseEntity<?> update(AnalyzerDto analyzerDto) {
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
        if (analyzerDto.getStatus().toString().equals("true")) {
            analyzer.setStatus(0);
        } else {
            analyzer.setStatus(1);
        }
        analyzerRepository.save(analyzer);
        return responseFactory.saveResponse(ANALYZER_UPDATE_SUCCESSFUL);
    }



    public Page<Analyzer> getAll(int page, int size) {
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by("id").descending());
        Page<Analyzer> analyzerPage = analyzerRepository.findAll(pageRequest);
        return  analyzerPage;
//        return analyzerRepository.findAll(analyzerPage);
//        return ResponseEntity.ok(analyzerRepository.findAll(pageRequest).getContent());
    }

    public ResponseEntity delete(String id) {
        Optional<Analyzer> analyzerOpt = analyzerRepository.findById(Long.parseLong(id));
        if (!analyzerOpt.isPresent()) {
            return responseFactory.notFound(ANALYZER_ID_NOT_FOUND);
        }
        analyzerRepository.delete(analyzerOpt.get());
        return responseFactory.deleteResponse(ANALYZER_DELETED_SUCCESSFUL);
    }
}

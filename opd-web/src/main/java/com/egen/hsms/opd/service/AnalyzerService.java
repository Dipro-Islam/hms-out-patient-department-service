package com.egen.hsms.opd.service;

import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.opd.dto.AnalyzerDto;
import com.egen.hsms.opd.entity.Analyzer;
import com.egen.hsms.opd.repository.AnalyzerRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.Optional;

@Transactional
@Service
@Slf4j
public class AnalyzerService {

    private static final String ANALYZER_ID_NOT_FOUND = "Analyzer id not found !";
    private static final String ANALYZER_UPDATE_SUCCESSFUL = "Analyzer update successful !";
    private static final String ANALYZER_NAME_IS_REQUIRED = "Analyzer name is required !";
    private static final String ANALYZER_DELETED_SUCCESSFUL = "Analyzer deleted successful !";

    @Autowired
    private AnalyzerRepository analyzerRepository;
    @Autowired
    private ApiResponseEntityFactory responseFactory;


    public Analyzer save(AnalyzerDto analyzerDto) throws Exception {

        if (analyzerDto.getAnalyzerName() == null || analyzerDto.getAnalyzerName() == "") {
            throw new Exception(ANALYZER_NAME_IS_REQUIRED);
        }
        // TODO:: we can use model mapper
        // i.e: Analyzer analyzer = new ModelMapper(analyzerDto, Analyzer.class); it saves line 41-50
        Analyzer analyzer = new Analyzer();
        analyzer.setAnalyzerName(analyzerDto.getAnalyzerName());
        analyzer.setTestStructNo(analyzerDto.getTestStructNo());
        analyzer.setMachineAttribute(analyzerDto.getMachineAttribute());
        analyzer.setAnalyzerNo(analyzerDto.getAnalyzerNo());
        analyzer.setPanelAttribute(analyzerDto.getPanelAttribute());
        analyzer.setNormalResult(analyzerDto.getNormalResult());
        analyzer.setAnalyzerAttributeUid(analyzerDto.getAnalyzerAttributeUid());
        analyzer.setUnit(analyzerDto.getUnit());
        analyzer.setStatus(analyzerDto.getStatus() ? 0 : 1);
        return analyzerRepository.save(analyzer);

    }

    public Analyzer update(AnalyzerDto analyzerDto) throws Exception {
        //TODO: we can use analyzerRepository.findById(analyzerDto.getId())
        // .orElseThrow(()-> new NotFoundException(ANALYZER_ID_NOT_FOUND))
        Optional<Analyzer> analyzerOpt = analyzerRepository.findById(analyzerDto.getId());
        if (!analyzerOpt.isPresent()) {
            throw new Exception(ANALYZER_ID_NOT_FOUND);
        }
        //TODO: StringUtils.isEmpty(searchTerm) instead of [analyzerDto.getAnalyzerName() == null || analyzerDto.getAnalyzerName() == ""]
        if (analyzerDto.getAnalyzerName() == null || analyzerDto.getAnalyzerName() == "") {
            throw new Exception(ANALYZER_NAME_IS_REQUIRED);
        }

        //TODO: we can use analyzerOpt.ifPresent
        Analyzer analyzer = analyzerOpt.get();
        analyzer.setAnalyzerName(analyzerDto.getAnalyzerName());
        analyzer.setTestStructNo(analyzerDto.getTestStructNo());
        analyzer.setMachineAttribute(analyzerDto.getMachineAttribute());
        analyzer.setAnalyzerNo(analyzerDto.getAnalyzerNo());
        analyzer.setPanelAttribute(analyzerDto.getPanelAttribute());
        analyzer.setNormalResult(analyzerDto.getNormalResult());
        analyzer.setAnalyzerAttributeUid(analyzerDto.getAnalyzerAttributeUid());
        analyzer.setUnit(analyzerDto.getUnit());
        analyzer.setStatus(analyzerDto.getStatus() ? 0 : 1);
        return analyzerRepository.save(analyzer);
    }


    public Page<Analyzer> getAll(int page, int size) {
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by("id").descending());
        Page<Analyzer> analyzerPage = analyzerRepository.findAll(pageRequest);
        return analyzerPage;
    }

    public ResponseEntity delete(String id) {
        //TODO: we can use the bellow validateAnalyzer function for validation analyzer
        //i.e Analyzer analyzer = validateAnalyzer(id);
        Optional<Analyzer> analyzerOpt = analyzerRepository.findById(Long.parseLong(id));
        if (!analyzerOpt.isPresent()) {
            return responseFactory.notFound(ANALYZER_ID_NOT_FOUND);
        }
        analyzerRepository.delete(analyzerOpt.get());
        return responseFactory.deleteResponse(ANALYZER_DELETED_SUCCESSFUL);
    }

    private Analyzer validateAnalyzer(Long id) {
        return analyzerRepository.findById(id)
                .orElseThrow(()-> new NotFoundException(String
                        .format("Analyzer not found with id [%s]", id)));
    }
}

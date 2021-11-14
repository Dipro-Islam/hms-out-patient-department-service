package com.egen.hsms.opd.service;

import com.egen.hsms.opd.dto.PathologyTestTemplateDTO;
import com.egen.hsms.opd.dto.mapper.PathologyTestTemplateMapper;
import com.egen.hsms.opd.entity.DiagnosticTestTemplate;
import com.egen.hsms.opd.entity.PrescriptionLookupList;
import com.egen.hsms.opd.repository.DiagnosticTestTemplateRepository;
import com.egen.hsms.opd.repository.PrescriptionLookupListRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@Slf4j
@RequiredArgsConstructor
public class PathologyTestTemplateService {

    private final DiagnosticTestTemplateRepository diagnosticTestTemplateRepository;
    private final PathologyTestTemplateMapper pathologyTestTemplateMapper;
    private final PrescriptionLookupListRepository prescriptionLookupListRepository;

    public DiagnosticTestTemplate saveOrUpdatePathologyTemplate(PathologyTestTemplateDTO pathologyTestTemplateDTO) {
        DiagnosticTestTemplate diagnosticTestTemplate = null;
        PrescriptionLookupList objNoFrom = null;
        PrescriptionLookupList objNoReport = null;
        if (!pathologyTestTemplateDTO.getObjNoFrom().equals("")) {
            objNoFrom = prescriptionLookupListRepository.findById(Long.parseLong(pathologyTestTemplateDTO.getObjNoFrom())).get();
        }
        if (!pathologyTestTemplateDTO.getObjNoReport().equals("")) {
            objNoReport = prescriptionLookupListRepository.findById(Long.parseLong(pathologyTestTemplateDTO.getObjNoReport())).get();
        }
        if (!pathologyTestTemplateDTO.getId().equals("")) {
            diagnosticTestTemplate = diagnosticTestTemplateRepository.findById(Long.parseLong(pathologyTestTemplateDTO.getId())).get();
        } else {
            diagnosticTestTemplate = new DiagnosticTestTemplate();
        }

        diagnosticTestTemplate.setUid(pathologyTestTemplateDTO.getUid());
        diagnosticTestTemplate.setName(pathologyTestTemplateDTO.getName());
        diagnosticTestTemplate.setDescription(pathologyTestTemplateDTO.getDescription());
        diagnosticTestTemplate.setInterpretation(pathologyTestTemplateDTO.getInterpretation());
        diagnosticTestTemplate.setObjNoFrom(objNoFrom);
        diagnosticTestTemplate.setObjNoReport(objNoReport);
        diagnosticTestTemplate.setTestMethod(pathologyTestTemplateDTO.getTestMethod());
        diagnosticTestTemplate.setAnalyzerDescription(pathologyTestTemplateDTO.getAnalyzerDescription());
        diagnosticTestTemplate.setComments(pathologyTestTemplateDTO.getComments());
        diagnosticTestTemplate.setNote(pathologyTestTemplateDTO.getNote());
        diagnosticTestTemplate.setPlainText(pathologyTestTemplateDTO.getPlainTextInd());
        diagnosticTestTemplate.setTempReportheader(pathologyTestTemplateDTO.getTempReportheader());
        diagnosticTestTemplate.setCuttOffPrompt(pathologyTestTemplateDTO.getCuttOffPrompt());
        diagnosticTestTemplate.setTestLvlInterpretationPrompt(pathologyTestTemplateDTO.getTestLvlInterpretationPrompt());
        return diagnosticTestTemplateRepository.save(diagnosticTestTemplate);
    }

    public Page<PathologyTestTemplateDTO> getAllWithPagination(Integer page, Integer size) {
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by("id").descending());
        Page<DiagnosticTestTemplate> diagnosticTestTemplates = diagnosticTestTemplateRepository.findAll(pageRequest);
        return diagnosticTestTemplates.map(pathologyTestTemplateMapper::pathologyTestTemplateDTO);
    }

    public List<PathologyTestTemplateDTO> getAllWithoutPagination() {
        List<DiagnosticTestTemplate> diagnosticTestTemplates = diagnosticTestTemplateRepository.findAll();
        return diagnosticTestTemplates.stream().map(pathologyTestTemplateMapper::pathologyTestTemplateDTO).collect(Collectors.toList());
    }
}

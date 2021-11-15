package com.egen.hsms.opd.dto.mapper;

import com.egen.hsms.opd.dto.PathologyTestTemplateDTO;
import com.egen.hsms.opd.entity.DiagnosticTestTemplate;
import org.springframework.stereotype.Component;

@Component
public class PathologyTestTemplateMapper {
    public PathologyTestTemplateDTO pathologyTestTemplateDTO(DiagnosticTestTemplate diagnosticTestTemplate) {
        PathologyTestTemplateDTO pathologyTestTemplateDTO = new PathologyTestTemplateDTO();
        pathologyTestTemplateDTO.setId(diagnosticTestTemplate.getId().toString());
        pathologyTestTemplateDTO.setUid(diagnosticTestTemplate.getUid());
        pathologyTestTemplateDTO.setName(diagnosticTestTemplate.getName());
        pathologyTestTemplateDTO.setDescription(diagnosticTestTemplate.getDescription());
        pathologyTestTemplateDTO.setInterpretation(diagnosticTestTemplate.getInterpretation());
        pathologyTestTemplateDTO.setObjNoFrom(diagnosticTestTemplate.getObjNoFrom() == null ? "" : diagnosticTestTemplate.getObjNoFrom().getId().toString());
        pathologyTestTemplateDTO.setResultEntryName(diagnosticTestTemplate.getObjNoFrom() == null ? "" : diagnosticTestTemplate.getObjNoFrom().getLookupListName());
        pathologyTestTemplateDTO.setObjNoReport(diagnosticTestTemplate.getObjNoReport() == null ? "" : diagnosticTestTemplate.getObjNoReport().getId().toString());
        pathologyTestTemplateDTO.setReportName(diagnosticTestTemplate.getObjNoReport() == null ? "" : diagnosticTestTemplate.getObjNoReport().getLookupListName());
        pathologyTestTemplateDTO.setTestMethod(diagnosticTestTemplate.getTestMethod());
        pathologyTestTemplateDTO.setAnalyzerDescription(diagnosticTestTemplate.getAnalyzerDescription());
        pathologyTestTemplateDTO.setComments(diagnosticTestTemplate.getComments());
        pathologyTestTemplateDTO.setNote(diagnosticTestTemplate.getNote());
        pathologyTestTemplateDTO.setPlainTextInd(diagnosticTestTemplate.getPlainText());
        pathologyTestTemplateDTO.setTempReportheader(diagnosticTestTemplate.getTempReportheader());
        pathologyTestTemplateDTO.setCuttOffPrompt(diagnosticTestTemplate.getCuttOffPrompt());
        pathologyTestTemplateDTO.setTestLvlInterpretationPrompt(diagnosticTestTemplate.getTestLvlInterpretationPrompt());
        return pathologyTestTemplateDTO;
    }
}

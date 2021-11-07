package com.egen.hsms.opd.service;

import com.egen.hsms.opd.dto.SampleDTO;
import com.egen.hsms.opd.dto.mapper.DMPSampleMapper;
import com.egen.hsms.opd.entity.DMPSample;
import com.egen.hsms.opd.repository.DMPSampleRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;
import javax.transaction.Transactional;
import java.util.Objects;

@Service
@Transactional
public class DMPSampleService {

    private final DMPSampleRepository sampleRepository;
    private final DMPSampleMapper sampleMapper;

    public DMPSampleService(DMPSampleRepository sampleRepository,
                            DMPSampleMapper sampleMapper) {
        this.sampleRepository = sampleRepository;
        this.sampleMapper = sampleMapper;
    }

    public void saveDmpSample(SampleDTO sampleDTO) {
        DMPSample sample = new DMPSample();

        if (Objects.isNull(sampleDTO.getSampleName()) || Objects.isNull(sampleDTO.getSampleUid())) {
            throw new EntityNotFoundException("Empty sample data received");
        }
        sample.setSampleName(sampleDTO.getSampleName());
        sample.setSampleUid(sampleDTO.getSampleUid());
        sample.setStatus(sampleDTO.getStatus());

        sampleRepository.save(sample);

    }

    public void updateDmpSample(SampleDTO sampleDTO) {

        DMPSample sample = sampleRepository.findById(sampleDTO.getSampleId())
                .orElseThrow(() -> new EntityNotFoundException("Entity with this Id is not found"));

        //sample.setSampleUid(sampleDTO.getSampleUid());
        sample.setSampleName(sampleDTO.getSampleName());
        sample.setStatus(sampleDTO.getStatus());
        sample.setStatus(sampleDTO.getStatus());
        sampleRepository.save(sample);

    }

    public void deleteDmpSample(Long id) {

        DMPSample sample = sampleRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Entity with this Id is not found"));

        if (sample.getStatus() == 1) {
            sample.setStatus(0);
            sampleRepository.save(sample);
        } else {
            throw new EntityNotFoundException("This sample entry already deleted!");
        }

    }

    public SampleDTO getById(Long id) {

        DMPSample sample = sampleRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Entity with this Id is not found"));

        SampleDTO dto = new SampleDTO();

        dto.setSampleId(sample.getId());
        dto.setSampleName(sample.getSampleName());
        dto.setSampleUid(sample.getSampleUid());
        dto.setStatus(sample.getStatus());

        return dto;
    }

    public Page<SampleDTO> getAll(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);
        Page<DMPSample> sample = sampleRepository.findAll(pageable);

        return sample.map(sampleMapper::response);
    }

}

package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.LookupSearchDto;
import co.egen.somch.opd.controller.response_dto.LookupResponse;
import co.egen.somch.opd.entity.OpdLookup;
import co.egen.somch.opd.enums.LookupSortKey;
import co.egen.somch.opd.enums.SortOrder;
import co.egen.somch.opd.repository.LookupRepository;
import com.querydsl.core.types.Predicate;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import static co.egen.somch.opd.service.predicate.LookupPredicateService.getLookupPredicate;
import static co.egen.somch.opd.service.transform.LookupTransform.prepareLookupResponse;

@Service
@Transactional
@AllArgsConstructor
public class LookupService {
    private final LookupRepository lookupRepository;

    public Page<LookupResponse> searchLookupPage(LookupSearchDto searchDto) {
        Predicate predicate = getLookupPredicate(searchDto);
        Pageable pageable = getPageable(searchDto);
        Page<OpdLookup> lookupPage = lookupRepository.findAll(predicate, pageable);

        List<LookupResponse> resultList = lookupPage.getContent().stream()
                .map(lookup -> this.prepareLookupResponseDto(lookup))
                .distinct()
                .collect(Collectors.toList());

        return new PageImpl<>(resultList, pageable, lookupPage.getTotalElements());
    }

    public Page<LookupResponse> searchLookupList(LookupSearchDto searchDto) {

        Predicate predicate = getLookupPredicate(searchDto);
        List<OpdLookup> lookupList = StreamSupport.stream(lookupRepository.findAll(predicate).spliterator(), false)
                .collect(Collectors.toList());

        List<LookupResponse> resultList = lookupList.stream()
                .map(lookup -> this.prepareLookupResponseDto(lookup))
                .distinct()
                .collect(Collectors.toList());

        return new PageImpl<>(resultList);
    }

    private LookupResponse prepareLookupResponseDto(OpdLookup lookup) {
        return prepareLookupResponse(lookup);
    }

    private Pageable getPageable(LookupSearchDto searchDto) {
        Pageable pageable;
        if (Objects.nonNull(searchDto.getSortKey())) {
            Sort sortCriteria;
            if (searchDto.getSortOrder().equals(SortOrder.DESC.getParamSortOrder())) {
                sortCriteria = Sort.by(convertToSortKey(searchDto.getSortKey())).descending();
            } else {
                sortCriteria = Sort.by(convertToSortKey(searchDto.getSortKey())).ascending();
            }
            pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize(), sortCriteria);
        } else {
            pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize());
        }
        return pageable;
    }

    private String convertToSortKey(String key) {
        return LookupSortKey.sortKeyMap.get(key);
    }
}

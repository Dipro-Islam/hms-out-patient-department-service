package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.OpdLookupEnumDto;
import co.egen.somch.common.enums.opd_service.OpdLookupEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@CacheConfig(cacheNames = "lookupCache")
public class LookupEnumService {

  private final EntityManager entityManager;

  @Autowired
  public LookupEnumService(EntityManager entityManager) {
    this.entityManager = entityManager;
  }

  public List<OpdLookupEnumDto> getAllLookupEnum() {
    return OpdLookupEnum.getEnumListWithKeyAndValueAndParentKey().stream()
      .map(le -> new OpdLookupEnumDto()
        .setLookupKey(le.getValue0())
        .setLookupName(le.getValue1())
        .setParentKey(le.getValue2())
      ).sorted(Comparator.comparing(OpdLookupEnumDto::getLookupKey,
        Comparator.nullsFirst(Comparator.naturalOrder()))).collect(Collectors.toList());
  }

}

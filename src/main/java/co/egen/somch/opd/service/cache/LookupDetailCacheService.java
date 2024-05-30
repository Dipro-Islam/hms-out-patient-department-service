package co.egen.somch.opd.service.cache;

import co.egen.somch.common.dto.opd_service.OpdLookupDetailDto;
import co.egen.somch.opd.controller.request_dto.OpdLookupDetailSearchDto;
import co.egen.somch.opd.controller.response_dto.OpdLookupDetailByLookupEnumResponse;
import co.egen.somch.opd.service.enums.CacheEnum;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.enums.CacheEnum.OPD;

@Service
@RequiredArgsConstructor
@Slf4j
public class LookupDetailCacheService {

  private final RedisTemplate<String, String> redisTemplate;

  public List<OpdLookupDetailByLookupEnumResponse<OpdLookupDetailDto>> getAllLookupDetailListByEnumKeyListAndSearchGetCache(String hashKey) {
    ValueOperations<String, String> valueOps = redisTemplate.opsForValue();
    try {
      return new ObjectMapper().readValue(valueOps.get(hashKey), new TypeReference<>() {
      });
    } catch (Exception e) {
      log.error("Cannot RETRIEVE Cache LookupDetailCacheService::getAllLookupDetailListByEnumKeyListAndSearchGetCache");
      return List.of();
    }
  }

  public void getAllLookupDetailListByEnumKeyListAndSearchSetCache(String hashKey, List<OpdLookupDetailByLookupEnumResponse<OpdLookupDetailDto>> lookupDetailList) {
    ValueOperations<String, String> valueOps = redisTemplate.opsForValue();
    try {
      if (isRedisConnectionAvailable()) {
        valueOps.set(hashKey, new ObjectMapper().writeValueAsString(lookupDetailList), 3, TimeUnit.HOURS);
      }
    } catch (Exception ignored) {
      log.error("Cannot SET Cache LookupDetailCacheService::getAllLookupDetailListByEnumKeyListAndSearchSetCache");
    }
  }

  public List<String> getAllCacheKeys() {
    var list = new ArrayList<String>();
    if(CollectionUtils.isEmpty(redisTemplate.keys("*"))) {
      return list;
    }
    list.addAll(Objects.requireNonNull(redisTemplate.keys("*")));
    return list.stream().filter(itm -> itm.startsWith(OPD.name()))
      .collect(Collectors.toList());
  }

  public List<String> deleteByCacheKey(String cacheKey) {
    var list = new ArrayList<String>();
    if(CollectionUtils.isEmpty(redisTemplate.keys("*"))) {
      return list;
    }
    redisTemplate.delete(cacheKey);
    return list;
  }

  public List<String> deleteAllCacheKeys() {
    var list = new ArrayList<String>();
    if(CollectionUtils.isEmpty(redisTemplate.keys("*"))) {
      return list;
    }
    Set<String> keys = redisTemplate.keys("*");
    if (keys != null) {
      list.addAll(keys.stream().filter(itm-> itm.startsWith(OPD.name())).collect(Collectors.toList()));
      redisTemplate.delete(list); // Delete all keys
    }
    return list;
  }

  public boolean isRedisConnectionAvailable() {
    try {
      redisTemplate.opsForValue().get(CacheEnum.OPD_LOOKUP_DETAIL_SEARCH.name());
      return true;
    } catch (Exception e) {
      return false;
    }
  }

  public String createHashKey(OpdLookupDetailSearchDto lookupDetailSearchDto) {
    if(CollectionUtils.isEmpty(lookupDetailSearchDto.getLookupEnumKeyList())) {
      return CacheEnum.OPD_LOOKUP_DETAIL_SEARCH.name();
    }
    return CacheEnum.OPD_LOOKUP_DETAIL_SEARCH.name().concat(String.valueOf(lookupDetailSearchDto.getLookupEnumKeyList().stream().map(Enum::name).collect(Collectors.joining()).hashCode()));
  }

  public boolean isKeyExists(String hashKey) {
    return Boolean.TRUE.equals(redisTemplate.hasKey(hashKey));
  }

}
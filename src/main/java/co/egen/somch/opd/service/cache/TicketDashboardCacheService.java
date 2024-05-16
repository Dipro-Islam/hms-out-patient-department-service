package co.egen.somch.opd.service.cache;

import co.egen.somch.opd.controller.request_dto.TicketSearchDto;
import co.egen.somch.opd.dto.response.TotalTicketDepartmentWiseResponse;
import co.egen.somch.opd.dto.response.TotalTicketResponse;
import co.egen.somch.opd.service.enums.CacheEnum;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
@Slf4j
public class TicketDashboardCacheService {

  private final RedisTemplate<String, String> redisTemplate;

  public TotalTicketResponse getTotalTicketGetCache(String hashKey) {
    ValueOperations<String, String> valueOps = redisTemplate.opsForValue();
    try {
      ObjectMapper objectMapper = new ObjectMapper();
      objectMapper.findAndRegisterModules();
      log.info("RETRIEVE Cache TicketDashboardCacheService::getTotalTicketGetCache by key [{}]", hashKey);
      return objectMapper.readValue(valueOps.get(hashKey), new TypeReference<>() {
      });
    } catch (Exception e) {
      log.error("Cannot RETRIEVE Cache TicketDashboardCacheService::getTotalTicketGetCache by key [{}]", hashKey);
      return new TotalTicketResponse();
    }
  }

  public void getTotalTicketSetCache(String hashKey, TotalTicketResponse totalTicketResponse) {
    ValueOperations<String, String> valueOps = redisTemplate.opsForValue();
    try {
      ObjectMapper objectMapper = new ObjectMapper();
      objectMapper.findAndRegisterModules();
      if (isRedisConnectionAvailable()) {
        valueOps.set(hashKey, objectMapper.writeValueAsString(totalTicketResponse), 15, TimeUnit.MINUTES);
        log.info("SET Cache TicketDashboardCacheService::getTotalTicketSetCache by key [{}]", hashKey);
      }
    } catch (Exception ignored) {
      log.error("Cannot SET Cache TicketDashboardCacheService::getTotalTicketSetCache by key [{}]", hashKey);
    }
  }

  public List<TotalTicketDepartmentWiseResponse> getDepartmentWiseTotalTicketGetCache(String hashKey) {
    ValueOperations<String, String> valueOps = redisTemplate.opsForValue();
    try {
      ObjectMapper objectMapper = new ObjectMapper();
      objectMapper.findAndRegisterModules();
      log.info("RETRIEVE from Cache TicketDashboardCacheService::getDepartmentWiseTotalTicketGetCache by key [{}]", hashKey);
      return objectMapper.readValue(valueOps.get(hashKey), new TypeReference<>() {
      });
    } catch (Exception e) {
      log.error("Cannot RETRIEVE Cache TicketDashboardCacheService::getDepartmentWiseTotalTicketGetCache by key [{}]", hashKey);
      return List.of();
    }
  }

  public void getDepartmentWiseTotalTicketSetCache(String hashKey, List<TotalTicketDepartmentWiseResponse> list) {
    ValueOperations<String, String> valueOps = redisTemplate.opsForValue();
    try {
      ObjectMapper objectMapper = new ObjectMapper();
      objectMapper.findAndRegisterModules();
      if (isRedisConnectionAvailable()) {
        valueOps.set(hashKey, objectMapper.writeValueAsString(list), 15, TimeUnit.MINUTES);
      }
      log.info("SET Cache TicketDashboardCacheService::getDepartmentWiseTotalTicketSetCache by key [{}]", hashKey);
    } catch (Exception ignored) {
      log.error("Cannot SET Cache TicketDashboardCacheService::getDepartmentWiseTotalTicketSetCache by key [{}]", hashKey);
    }
  }

  public boolean isRedisConnectionAvailable() {
    try {
      redisTemplate.opsForValue().get(CacheEnum.OPD_DASHBOARD_TOTAL_TICKET.name());
      log.info("Redis connection available");
      return true;
    } catch (Exception e) {
      log.error("Redis connection not available !!!");
      return false;
    }
  }

  public String createHashKey(TicketSearchDto searchDto, CacheEnum cacheEnum) {
    if(ObjectUtils.isEmpty(searchDto.getFromDate())) {
      return cacheEnum.name();
    }
    int hashCode = searchDto.getFromDate().hashCode()+searchDto.getToDate().hashCode();
    return cacheEnum.name().concat(String.valueOf(hashCode));
  }

  public boolean isKeyExists(String hashKey) {
    return Boolean.TRUE.equals(redisTemplate.hasKey(hashKey));
  }

}

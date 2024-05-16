package co.egen.somch.opd.service.cache;

import co.egen.somch.opd.controller.request_dto.AppointmentSearchDto;
import co.egen.somch.opd.dto.response.TotalAppointmentDepartmentWiseResponse;
import co.egen.somch.opd.dto.response.TotalAppointmentResponse;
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
public class AppointmentDashboardCacheService {

  private final RedisTemplate<String, String> redisTemplate;

  public TotalAppointmentResponse getTotalAppointmentGetCache(String hashKey) {
    ValueOperations<String, String> valueOps = redisTemplate.opsForValue();
    try {
      ObjectMapper objectMapper = new ObjectMapper();
      objectMapper.findAndRegisterModules();
      log.info("RETRIEVE Cache AppointmentDashboardCacheService::getTotalAppointmentGetCache by key [{}]", hashKey);
      return objectMapper.readValue(valueOps.get(hashKey), new TypeReference<>() {
      });
    } catch (Exception e) {
      log.error("Cannot RETRIEVE Cache AppointmentDashboardCacheService::getTotalAppointmentGetCache by key [{}]", hashKey);
      return new TotalAppointmentResponse();
    }
  }

  public void getTotalAppointmentSetCache(String hashKey, TotalAppointmentResponse totalAppointmentResponse) {
    ValueOperations<String, String> valueOps = redisTemplate.opsForValue();
    try {
      ObjectMapper objectMapper = new ObjectMapper();
      objectMapper.findAndRegisterModules();
      if (isRedisConnectionAvailable()) {
        valueOps.set(hashKey, objectMapper.writeValueAsString(totalAppointmentResponse), 15, TimeUnit.MINUTES);
        log.info("SET Cache AppointmentDashboardCacheService::getTotalAppointmentSetCache by key [{}]", hashKey);
      }
    } catch (Exception ignored) {
      log.error("Cannot SET Cache AppointmentDashboardCacheService::getTotalAppointmentSetCache by key [{}]", hashKey);
    }
  }

  public List<TotalAppointmentDepartmentWiseResponse> getDepartmentWiseTotalAppointmentGetCache(String hashKey) {
    ValueOperations<String, String> valueOps = redisTemplate.opsForValue();
    try {
      ObjectMapper objectMapper = new ObjectMapper();
      objectMapper.findAndRegisterModules();
      log.info("RETRIEVE from Cache AppointmentDashboardCacheService::getDepartmentWiseTotalAppointmentGetCache by key [{}]", hashKey);
      return objectMapper.readValue(valueOps.get(hashKey), new TypeReference<>() {
      });
    } catch (Exception e) {
      log.error("Cannot RETRIEVE Cache AppointmentDashboardCacheService::getDepartmentWiseTotalAppointmentGetCache by key [{}]", hashKey);
      return List.of();
    }
  }

  public void getDepartmentWiseTotalAppointmentSetCache(String hashKey, List<TotalAppointmentDepartmentWiseResponse> list) {
    ValueOperations<String, String> valueOps = redisTemplate.opsForValue();
    try {
      ObjectMapper objectMapper = new ObjectMapper();
      objectMapper.findAndRegisterModules();
      if (isRedisConnectionAvailable()) {
        valueOps.set(hashKey, objectMapper.writeValueAsString(list), 15, TimeUnit.MINUTES);
      }
      log.info("SET Cache AppointmentDashboardCacheService::getDepartmentWiseTotalAppointmentSetCache by key [{}]", hashKey);
    } catch (Exception ignored) {
      log.error("Cannot SET Cache AppointmentDashboardCacheService::getDepartmentWiseTotalAppointmentSetCache by key [{}]", hashKey);
    }
  }

  public boolean isRedisConnectionAvailable() {
    try {
      redisTemplate.opsForValue().get(CacheEnum.OPD_DASHBOARD_TOTAL_APPOINTMENT.name());
      log.info("Redis connection available");
      return true;
    } catch (Exception e) {
      log.error("Redis connection not available !!!");
      return false;
    }
  }

  public String createHashKey(AppointmentSearchDto searchDto, CacheEnum cacheEnum) {
    if(ObjectUtils.isEmpty(searchDto.getStartDate())) {
      return cacheEnum.name();
    }
    int hashCode = searchDto.getStartDate().hashCode()+searchDto.getEndDate().hashCode();
    return cacheEnum.name().concat(String.valueOf(hashCode));
  }

  public boolean isKeyExists(String hashKey) {
    return Boolean.TRUE.equals(redisTemplate.hasKey(hashKey));
  }
}

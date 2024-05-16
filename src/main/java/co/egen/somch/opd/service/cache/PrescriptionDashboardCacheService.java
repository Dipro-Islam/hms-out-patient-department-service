package co.egen.somch.opd.service.cache;

import co.egen.somch.common.dto.opd_service.request_dto.PrescriptionSearchDto;
import co.egen.somch.opd.controller.request_dto.AppointmentSearchDto;
import co.egen.somch.opd.dto.response.*;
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
public class PrescriptionDashboardCacheService {

  private final RedisTemplate<String, String> redisTemplate;

  public TotalPrescriptionResponse getTotalPrescriptionGetCache(String hashKey) {
    ValueOperations<String, String> valueOps = redisTemplate.opsForValue();
    try {
      ObjectMapper objectMapper = new ObjectMapper();
      objectMapper.findAndRegisterModules();
      log.info("RETRIEVE Cache PrescriptionDashboardCacheService::getTotalPrescriptionGetCache by key [{}]", hashKey);
      return objectMapper.readValue(valueOps.get(hashKey), new TypeReference<>() {
      });
    } catch (Exception e) {
      log.error("Cannot RETRIEVE Cache PrescriptionDashboardCacheService::getTotalPrescriptionGetCache by key [{}]", hashKey);
      return TotalPrescriptionResponse.builder().build();
    }
  }

  public void getTotalPrescriptionSetCache(String hashKey, TotalPrescriptionResponse totalPrescriptionResponse) {
    ValueOperations<String, String> valueOps = redisTemplate.opsForValue();
    try {
      ObjectMapper objectMapper = new ObjectMapper();
      objectMapper.findAndRegisterModules();
      if (isRedisConnectionAvailable()) {
        valueOps.set(hashKey, objectMapper.writeValueAsString(totalPrescriptionResponse), 15, TimeUnit.MINUTES);
        log.info("SET Cache PrescriptionDashboardCacheService::getTotalPrescriptionSetCache by key [{}]", hashKey);
      }
    } catch (Exception ignored) {
      log.error("Cannot SET Cache PrescriptionDashboardCacheService::getTotalPrescriptionSetCache by key [{}]", hashKey);
    }
  }

  public List<TotalPrescriptionDepartmentWiseResponse> getDepartmentWiseTotalPrescriptionGetCache(String hashKey) {
    ValueOperations<String, String> valueOps = redisTemplate.opsForValue();
    try {
      ObjectMapper objectMapper = new ObjectMapper();
      objectMapper.findAndRegisterModules();
      log.info("RETRIEVE from Cache PrescriptionDashboardCacheService::getDepartmentWiseTotalPrescriptionGetCache by key [{}]", hashKey);
      return objectMapper.readValue(valueOps.get(hashKey), new TypeReference<>() {
      });
    } catch (Exception e) {
      log.error("Cannot RETRIEVE Cache PrescriptionDashboardCacheService::getDepartmentWiseTotalPrescriptionGetCache by key [{}]", hashKey);
      return List.of();
    }
  }

  public void getDepartmentWiseTotalPrescriptionSetCache(String hashKey, List<TotalPrescriptionDepartmentWiseResponse> list) {
    ValueOperations<String, String> valueOps = redisTemplate.opsForValue();
    try {
      ObjectMapper objectMapper = new ObjectMapper();
      objectMapper.findAndRegisterModules();
      if (isRedisConnectionAvailable()) {
        valueOps.set(hashKey, objectMapper.writeValueAsString(list), 15, TimeUnit.MINUTES);
      }
      log.info("SET Cache PrescriptionDashboardCacheService::getDepartmentWiseTotalPrescriptionSetCache by key [{}]", hashKey);
    } catch (Exception ignored) {
      log.error("Cannot SET Cache PrescriptionDashboardCacheService::getDepartmentWiseTotalPrescriptionSetCache by key [{}]", hashKey);
    }
  }

  public List<TotalPrescriptionDoctorWiseResponse> getDoctorWiseTotalPrescriptionGetCache(String hashKey) {
    ValueOperations<String, String> valueOps = redisTemplate.opsForValue();
    try {
      ObjectMapper objectMapper = new ObjectMapper();
      objectMapper.findAndRegisterModules();
      log.info("RETRIEVE from Cache PrescriptionDashboardCacheService::getDoctorWiseTotalPrescriptionGetCache by key [{}]", hashKey);
      return objectMapper.readValue(valueOps.get(hashKey), new TypeReference<>() {
      });
    } catch (Exception e) {
      log.error("Cannot RETRIEVE Cache PrescriptionDashboardCacheService::getDoctorWiseTotalPrescriptionGetCache by key [{}]", hashKey);
      return List.of();
    }
  }

  public void getDoctorWiseTotalPrescriptionSetCache(String hashKey, List<TotalPrescriptionDoctorWiseResponse> list) {
    ValueOperations<String, String> valueOps = redisTemplate.opsForValue();
    try {
      ObjectMapper objectMapper = new ObjectMapper();
      objectMapper.findAndRegisterModules();
      if (isRedisConnectionAvailable()) {
        valueOps.set(hashKey, objectMapper.writeValueAsString(list), 15, TimeUnit.MINUTES);
      }
      log.info("SET Cache PrescriptionDashboardCacheService::getDoctorWiseTotalPrescriptionSetCache by key [{}]", hashKey);
    } catch (Exception ignored) {
      log.error("Cannot SET Cache PrescriptionDashboardCacheService::getDoctorWiseTotalPrescriptionSetCache by key [{}]", hashKey);
    }
  }


  public boolean isRedisConnectionAvailable() {
    try {
      redisTemplate.opsForValue().get(CacheEnum.OPD_DASHBOARD_TOTAL_PRESCRIPTION.name());
      log.info("Redis connection available");
      return true;
    } catch (Exception e) {
      log.error("Redis connection not available !!!");
      return false;
    }
  }

  public String createHashKey(PrescriptionSearchDto searchDto, CacheEnum cacheEnum) {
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

package co.egen.somch.opd.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.service.cache.LookupDetailCacheService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/cache", produces = {"application/json"})
@Slf4j
@AllArgsConstructor
public class CacheController {

  private final ApiResponseEntityFactory responseFactory;
  private final LookupDetailCacheService lookupDetailCacheService;

  @PostMapping()
  public ResponseEntity<ApiResponse<List<String>>> getAllCacheKeys() {
    return responseFactory.getResponse(lookupDetailCacheService.getAllCacheKeys());
  }

  @DeleteMapping("/key")
  public ResponseEntity<ApiResponse<List<String>>> deleteByCacheKey(@RequestParam String cacheKey) {
    return responseFactory.getResponse(lookupDetailCacheService.deleteByCacheKey(cacheKey));
  }

  @DeleteMapping()
  public ResponseEntity<ApiResponse<List<String>>> deleteAllCacheKeys() {
    return responseFactory.getResponse(lookupDetailCacheService.deleteAllCacheKeys());
  }

}

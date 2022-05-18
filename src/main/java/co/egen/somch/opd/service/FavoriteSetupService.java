package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.FavoriteSetupSearchDto;
import co.egen.somch.opd.dto.FavoriteSetupDto;
import co.egen.somch.opd.entity.FavoriteSetup;
import co.egen.somch.opd.entity.QFavoriteSetup;
import co.egen.somch.opd.service.enums.FavoriteSetupSortKey;
import co.egen.somch.opd.proxy.registration_service.support.RegistrationSupport;
import co.egen.somch.opd.repository.FavoriteSetupRepository;
import co.egen.somch.opd.service.common.EntityValidationService;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.common.Utils.getPageable;
import static co.egen.somch.opd.service.predicate.FavoriteSetupPredicateService.getFavoriteSetupPredicate;
import static co.egen.somch.opd.service.transform.FavoriteSetupTransform.prepareFavoriteSetup;
import static co.egen.somch.opd.service.transform.FavoriteSetupTransform.prepareFavoriteSetupDto;

@Service
@Transactional
@AllArgsConstructor
public class FavoriteSetupService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;
  private final RegistrationSupport registrationSupport;
  private final FavoriteSetupRepository favoriteSetupRepository;

  public FavoriteSetupDto getFavoriteSetupById(String id) {
    var favoriteSetup = entityValidationService.validateFavoriteSetup(id);
    return prepareFavoriteSetupDto(favoriteSetup, FavoriteSetupDto.builder());
  }

  public FavoriteSetupDto saveFavoriteSetup(FavoriteSetupDto favoriteSetupDto) {
    String departmentName = registrationSupport.getDepartmentName(favoriteSetupDto.getDepartmentId());
    favoriteSetupDto.setDepartmentName(departmentName);
    FavoriteSetup favoriteSetup = prepareFavoriteSetup(FavoriteSetup.builder(), favoriteSetupDto);
    favoriteSetup = favoriteSetupRepository.save(favoriteSetup);
    return prepareFavoriteSetupDto(favoriteSetup, FavoriteSetupDto.builder());
  }

  public FavoriteSetupDto updateFavoriteSetupById(String id, FavoriteSetupDto favoriteSetupDto) {
    FavoriteSetup favoriteSetup = entityValidationService.validateFavoriteSetup(id);
    var ref = new Object() {
      FavoriteSetup updatedFavoriteSetup;
    };
    if (Objects.nonNull(favoriteSetup)) {
      favoriteSetup.setName(favoriteSetupDto.getName());
      favoriteSetup.setDepartmentId(favoriteSetupDto.getDepartmentId());
      favoriteSetup.setDepartmentName(registrationSupport.getDepartmentName(favoriteSetupDto.getDepartmentId()));
      favoriteSetup.setDoctorId(favoriteSetupDto.getDoctorId());
      favoriteSetup.setFavouriteItemId(favoriteSetupDto.getFavouriteItemId());
      favoriteSetup.setFavouriteValue(favoriteSetupDto.getFavouriteValue());
      favoriteSetup.setBrandNameId(favoriteSetupDto.getBrandNameId());
      favoriteSetup.setDosage(favoriteSetupDto.getDosage());
      favoriteSetup.setDuration(favoriteSetupDto.getDuration());
      favoriteSetup.setMedicineInstruction(favoriteSetupDto.getMedicineInstruction());
      favoriteSetup.setRoute(favoriteSetupDto.getRoute());
      favoriteSetup.setContinueIndicator(favoriteSetupDto.getContinueIndicator());
      favoriteSetup.setItemQuantity(favoriteSetupDto.getItemQuantity());
      favoriteSetup.setStrength(favoriteSetupDto.getStrength());
      favoriteSetup.setBrandNameUniqueId(favoriteSetupDto.getBrandNameUniqueId());
      favoriteSetup.setLookupId(favoriteSetupDto.getLookupId());
      favoriteSetup.setDepartmentStatus(favoriteSetupDto.getDepartmentStatus());
      favoriteSetup.setGenericBarcode(favoriteSetupDto.getGenericBarcode());
      favoriteSetup.setEnabled(true);
      ref.updatedFavoriteSetup = favoriteSetupRepository.save(favoriteSetup);
    }
    return prepareFavoriteSetupDto(ref.updatedFavoriteSetup, FavoriteSetupDto.builder());
  }

  public void disableFavoriteSetup(String id) {
    FavoriteSetup favoriteSetup = entityValidationService.validateFavoriteSetup(id);
    if (Objects.nonNull(favoriteSetup)) {
      favoriteSetup.setEnabled(false);
      favoriteSetupRepository.save(favoriteSetup);
    }
  }

  public Page<FavoriteSetupDto> searchFavoriteSetupPage(FavoriteSetupSearchDto searchDto) {
    Predicate predicate = getFavoriteSetupPredicate(searchDto);
    Pageable pageable = getPageable(searchDto, FavoriteSetupSortKey.sortKeyMap);

    final QFavoriteSetup fs = QFavoriteSetup.favoriteSetup;
    final JPAQuery<FavoriteSetup> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(FavoriteSetup.class));
    var favoriteSetupList = querydsl.applySorting(pageable.getSort(), query)
        .from(fs)
        .where(predicate)
        .limit(pageable.getPageSize())
        .offset(pageable.getOffset())
        .fetch();

    List<FavoriteSetupDto> resultList = favoriteSetupList.stream()
        .map(favoriteSetup -> prepareFavoriteSetupDto(favoriteSetup, FavoriteSetupDto.builder()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public Page<FavoriteSetupDto> searchFavoriteSetupList(FavoriteSetupSearchDto searchDto) {
    Predicate predicate = getFavoriteSetupPredicate(searchDto);

    final QFavoriteSetup fs = QFavoriteSetup.favoriteSetup;
    final JPAQuery<FavoriteSetup> query = new JPAQuery<>(entityManager);

    var favoriteSetupList = query.from(fs)
        .where(predicate)
        .fetch();

    List<FavoriteSetupDto> resultList = favoriteSetupList.stream()
        .map(favoriteSetup -> prepareFavoriteSetupDto(favoriteSetup, FavoriteSetupDto.builder()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }
}

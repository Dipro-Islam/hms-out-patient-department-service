package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.entity.QOpdLookupDetail;
import co.egen.somch.opd.controller.request_dto.OpdLookupDetailSearchDto;
import co.egen.somch.opd.entity.QOpdLookupDetail;
import co.egen.somch.opd.enums.OpdLookupEnum;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;

public class OpdLookupDetailPredicateService {

  private static final QOpdLookupDetail qLookupDetail = QOpdLookupDetail.opdLookupDetail;
	
	public static Predicate lookupDetailSearch (OpdLookupDetailSearchDto lookupDetailSearchDto) {
		String searchTerm = lookupDetailSearchDto.getSearchTerm();
		BooleanBuilder builder = new BooleanBuilder();
		if (!StringUtils.isEmpty(lookupDetailSearchDto.getSearchTerm())) {
			builder.or(qLookupDetail.name.containsIgnoreCase(searchTerm));
			builder.or(qLookupDetail.lookupEnumValue.containsIgnoreCase(searchTerm));

      boolean isValue = Arrays.stream(OpdLookupEnum.values()).anyMatch(t -> t.name().equals(searchTerm));
      if (isValue) {
        builder.or(qLookupDetail.lookupEnumKey.eq(OpdLookupEnum.valueOf(searchTerm)));
      }
    }
    builder.and(qLookupDetail.enabled.eq(true));
		return builder;
	}
}

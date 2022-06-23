package co.egen.somch.opd.controller.response_dto;

import co.egen.somch.common.enums.opd_service.FavoriteType;
import co.egen.somch.common.enums.opd_service.OpdLookupEnum;
import lombok.Data;

import java.util.List;

@Data
public class FavoriteByLookupEnumResponse<T> {
	
	// CHIEF_COMPLAINT
	private FavoriteType key;
	
	// [{id:1, name:"headache"},{id:2, name:"back pain"}]
	private List<T> list;
	
}

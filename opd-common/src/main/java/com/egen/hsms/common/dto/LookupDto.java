package com.egen.hsms.common.dto;

import javax.validation.constraints.NotEmpty;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LookupDto {

	private Long id;
	@NotEmpty
	private String lookupName;
	@NotEmpty
	private String lookupUid;
	private String lookupDescription;
	private String sqlWhereClause;
	private Integer status;

}

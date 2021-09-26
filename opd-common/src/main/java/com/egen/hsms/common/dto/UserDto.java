package com.egen.hsms.common.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.ColumnDefault;

import javax.persistence.Column;
import javax.validation.constraints.Email;
import java.time.LocalDateTime;

@Getter
@Setter
@ToString
public class UserDto {

	private Long id;
	private String keycloakUserId;
	private String username;
	private String email;
	private String mobile;
	private String name;
	private String designation;
	private LocalDateTime userExpireDate;
	private Integer userExpireInd;
	private Integer userLockInd;
	private Integer passwordExpireInd;
	private Long defaultModuleId;
	private String defaultPage;
	private String serviceUid;
	private Long personId;
	private Long absModuleId;
	private Long featureId;
	private String defaultModuleName;
	private String userRole;
	private Long userRoleId;
	private Integer status;

}

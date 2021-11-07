package com.egen.hsms.common.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.Email;
import org.hibernate.annotations.ColumnDefault;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

@Entity
@Table(name = "ssa_user")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class User extends Auditable<String>{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name ="user_pk_no")
	private Long id;
	
	@Column(name = "user_uid")
    private String keycloakUserId;

	@Column(name = "user_name")
	private String username;

	@Email
	private String email;

	@Column(name = "mobile")
	private String mobile;
	
	@Column(name = "name")
	private String name;
	
	@Column(name = "designation")
	private String designation;


	@Column(name = "user_expire_date")
	private LocalDateTime userExpireDate;

	@Column(name = "user_expire_ind")
	private Integer userExpireInd;

	@Column(name = "user_lock_ind")
	private Integer userLockInd;

	@Column(name = "pass_expiry_ind")
	private Integer passwordExpireInd;

	@Column(name = "default_module_pk_no")
	private Long defaultModuleId;

	@Column(name = "default_page")
	private String defaultPage;

	@Column(name = "service_uid")
	private String serviceUid;

	@Column(name = "person_pk_no")
	private Long personId;

	@Column(name = "abs_module_pk_no")
	private Long absModuleId;

	@Column(name = "features_pk_no")
	private Long featureId;

	@Column(name = "default_module_name")
	private String defaultModuleName;
	
	@Column(name = "user_role")
	private String userRole;

	@Column(name = "user_role_id")
	private Long userRoleId;


	/*@Column(name = "user_role")
	@ColumnDefault("1")
	private Integer status;*/


}
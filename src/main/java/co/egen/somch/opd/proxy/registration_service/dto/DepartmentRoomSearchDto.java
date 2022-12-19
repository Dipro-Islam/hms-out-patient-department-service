package co.egen.somch.opd.proxy.registration_service.dto;

import lombok.Data;

import java.util.List;

@Data
public class DepartmentRoomSearchDto {

  private List<String> departmentIdList;
  private List<String> roomIdList;

  private List<String> departmentTypeList;

  private String searchTerm;

  private Boolean enabled;

  private Boolean departmentEnabled;
  private Boolean roomEnabled;

  private Integer page;
  private Integer size = 10;
}

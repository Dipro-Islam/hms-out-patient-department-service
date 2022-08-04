package co.egen.somch.opd.proxy.registration_service.dto;

import lombok.Data;

import java.util.List;

@Data
public class DepartmentRoomSearchDto {

  private List<String> departmentIdLIst;
  private List<String> roomIdList;

  private String searchTerm;
  private Integer page;
  private Integer size = 10;
}

package co.egen.somch.opd.controller.request_dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SearchDto {
  public Integer page;
  public Integer size = 10;
  public String sortKey;
  public String sortOrder;
}

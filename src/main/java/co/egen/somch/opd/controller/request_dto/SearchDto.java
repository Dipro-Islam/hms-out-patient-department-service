package co.egen.somch.opd.controller.request_dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SearchDto {
  public Integer page;
  public Integer size = 10;
  public List<String> sortKeys;
  public String sortOrder;
}

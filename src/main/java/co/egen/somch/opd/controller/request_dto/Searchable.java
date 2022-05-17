package co.egen.somch.opd.controller.request_dto;

public interface Searchable {
  String getSortOrder();
  String getSortKey();
  Integer getPage();
  Integer getSize();
}

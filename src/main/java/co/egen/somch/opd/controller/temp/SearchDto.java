package co.egen.somch.opd.controller.temp;

public class SearchDto {
  private String searchTerm;
  private String propertyName;

  public SearchDto(String searchTerm, String propertyName) {
    this.searchTerm = searchTerm;
    this.propertyName = propertyName;
  }

  public String getSearchTerm() {
    return searchTerm;
  }

  public void setSearchTerm(String searchTerm) {
    this.searchTerm = searchTerm;
  }

  public String getPropertyName() {
    return propertyName;
  }

  public void setPropertyName(String propertyName) {
    this.propertyName = propertyName;
  }
}

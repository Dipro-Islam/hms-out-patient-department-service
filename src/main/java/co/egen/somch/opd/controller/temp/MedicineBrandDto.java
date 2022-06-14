package co.egen.somch.opd.controller.temp;

public class MedicineBrandDto {
  private String id;
  private String name;
  private String genericId;
  private String routeId;
  private String packTypeId;
  private String strength;

  public MedicineBrandDto(String id, String name, String genericId, String routeId, String packTypeId, String strength) {
    this.id = id;
    this.name = name;
    this.genericId = genericId;
    this.routeId = routeId;
    this.packTypeId = packTypeId;
    this.strength = strength;
  }

  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getGenericId() {
    return genericId;
  }

  public void setGenericId(String genericId) {
    this.genericId = genericId;
  }

  public String getRouteId() {
    return routeId;
  }

  public void setRouteId(String routeId) {
    this.routeId = routeId;
  }

  public String getPackTypeId() {
    return packTypeId;
  }

  public void setPackTypeId(String packTypeId) {
    this.packTypeId = packTypeId;
  }

  public String getStrength() {
    return strength;
  }

  public void setStrength(String strength) {
    this.strength = strength;
  }
}

package co.egen.somch.opd.enums;

import org.javatuples.Pair;

import java.util.ArrayList;
import java.util.List;

public enum EmployeeTypeEnum {
  ADMIN("Admin"),
  RECEPTIONIST("Receptionist"),
  DOCTOR("Doctor"),
  NURSE("Nurse"),
  BILLING_OFFICER("Billing officer");

  private final String value;

  EmployeeTypeEnum(String value){
    this.value=value;
  }

  public String getValue() {
    return value;
  }

  public static List<Pair<String, String>> getEnumListWithKeyAndValue() {
    List<Pair<String, String>> list = new ArrayList<>();
    for (EmployeeTypeEnum item : EmployeeTypeEnum.values()) {
      list.add(new Pair<>(item.toString(),item.getValue()));
    }
    return list;
  }
}

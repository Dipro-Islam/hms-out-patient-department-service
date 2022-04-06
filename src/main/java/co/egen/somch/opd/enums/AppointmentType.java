package co.egen.somch.opd.enums;

import org.javatuples.Pair;

import java.util.ArrayList;
import java.util.List;

public enum AppointmentType {
  PENDING("pending"),
  REFERRED("referred"),
  ABSENT("absent"),
  COMPLETED("completed"),
  REJECTED("rejected");

  private final String value;

  AppointmentType(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  public static List<Pair<String, String>> getEnumListWithKeyAndValue() {
    List<Pair<String, String>> list = new ArrayList<Pair<String, String>>();
    for (AppointmentType item : AppointmentType.values()) {
      list.add(new Pair<>(item.toString(), item.getValue()));
    }
    return list;
  }
}

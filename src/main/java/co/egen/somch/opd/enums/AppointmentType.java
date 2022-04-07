package co.egen.somch.opd.enums;

import org.javatuples.Pair;

import java.util.ArrayList;
import java.util.List;

public enum AppointmentType {
  Pending,
  Prescribed,
  Referred,
  Absent,
  Completed,
  Rejected;


  public static List<Pair<String, String>> getEnumListWithKeyAndValue() {
    List<Pair<String, String>> list = new ArrayList<Pair<String, String>>();
    for (AppointmentType item : AppointmentType.values()) {
      list.add(new Pair<>(item.toString(), item.toString()));
    }
    return list;
  }
}

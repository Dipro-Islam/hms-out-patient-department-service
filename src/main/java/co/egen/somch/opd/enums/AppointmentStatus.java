package co.egen.somch.opd.enums;

import org.javatuples.Pair;

import java.util.ArrayList;
import java.util.List;

public enum AppointmentStatus {
  Pending,
  Prescribing,
  Prescribed,
  Referred,
  Absent,
  Completed,
  Rejected;


  public static List<Pair<String, String>> getEnumListWithKeyAndValue() {
    List<Pair<String, String>> list = new ArrayList<Pair<String, String>>();
    for (AppointmentStatus item : AppointmentStatus.values()) {
      list.add(new Pair<>(item.toString(), item.toString()));
    }
    return list;
  }
}

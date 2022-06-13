package co.egen.somch.opd.enums;

import org.javatuples.Pair;

import java.util.ArrayList;
import java.util.List;

public enum TicketStatus {
  //todo: if update this please update the value in Backend enum as well

  Pending,
  Appointed,
  Invalid;


  public static List<Pair<String, String>> getEnumListWithKeyAndValue() {
    List<Pair<String, String>> list = new ArrayList<Pair<String, String>>();
    for (TicketStatus item : TicketStatus.values()) {
      list.add(new Pair<>(item.toString(), item.toString()));
    }
    return list;
  }
}

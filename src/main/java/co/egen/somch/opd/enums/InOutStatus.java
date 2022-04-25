package co.egen.somch.opd.enums;

import org.javatuples.Pair;

import java.util.ArrayList;
import java.util.List;

public enum InOutStatus {
  In,
  Out;

  public static List<Pair<String, String>> getEnumListWithKeyAndValue() {
    List<Pair<String, String>> list = new ArrayList<Pair<String, String>>();
    for (InOutStatus item : InOutStatus.values()) {
      list.add(new Pair<>(item.toString(), item.toString()));
    }
    return list;
  }
}

package co.egen.somch.opd.enums;

import org.javatuples.Pair;

import java.util.ArrayList;
import java.util.List;

public enum InvestigationType {
  CURRENT_INVESTIGATION("Current investigation"),
  PREVIOUS_INVESTIGATION("Previous investigation");

  private final String value;

  InvestigationType(String value){
    this.value=value;
  }

  public String getValue() {
    return value;
  }


  public static List<Pair<String, String>> getEnumListWithKeyAndValue() {
    List<Pair<String, String>> list = new ArrayList<Pair<String, String>>();
    for (InvestigationType item : InvestigationType.values()) {
      list.add(new Pair<>(item.toString(),item.getValue()));
    }
    return list;
  }
}

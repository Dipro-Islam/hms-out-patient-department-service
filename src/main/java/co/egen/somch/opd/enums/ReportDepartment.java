package co.egen.somch.opd.enums;

import org.javatuples.Pair;

import java.util.ArrayList;
import java.util.List;

public enum ReportDepartment {
  RADIOLOGY("Radiology"),
  PATHOLOGY("Pathology");


  private final String value;

  ReportDepartment(String value){
    this.value=value;
  }

  public String getValue() {
    return value;
  }


  public static List<Pair<String, String>> getEnumListWithKeyAndValue() {
    List<Pair<String, String>> list = new ArrayList<Pair<String, String>>();
    for (ReportDepartment item : ReportDepartment.values()) {
      list.add(new Pair<>(item.toString(),item.getValue()));
    }
    return list;
  }

}

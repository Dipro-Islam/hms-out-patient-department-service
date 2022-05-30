package co.egen.somch.opd.enums;

import org.javatuples.Pair;

import java.util.ArrayList;
import java.util.List;

public enum DiagnosisType {
  PROVISIONAL("Provisional"),
  FINAL("Final"),
  DIFFERENTIAL("Differential");

  private final String value;

  DiagnosisType(String value){
    this.value=value;
  }

  public String getValue() {
    return value;
  }


  public static List<Pair<String, String>> getEnumListWithKeyAndValue() {
    List<Pair<String, String>> list = new ArrayList<Pair<String, String>>();
    for (DiagnosisType item : DiagnosisType.values()) {
      list.add(new Pair<>(item.toString(),item.getValue()));
    }
    return list;
  }
}

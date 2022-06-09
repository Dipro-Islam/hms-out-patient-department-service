package co.egen.somch.opd.enums;

import org.javatuples.Pair;

import java.util.ArrayList;
import java.util.List;

public enum MedicationType {
  SINGLE_MEDICATION_SINGLE_DOSE ("single medication single dose"),
  SINGLE_MEDICATION_MULTI_DOSE ("single medication multi dose"),
  MULTI_MEDICATION_SINGLE_DOSE ("multi medication single dose");

  private final String value;

  MedicationType(String value){
    this.value=value;
  }

  public String getValue() {
    return value;
  }


  public static List<Pair<String, String>> getEnumListWithKeyAndValue() {
    List<Pair<String, String>> list = new ArrayList<Pair<String, String>>();
    for (MedicationType item : MedicationType.values()) {
      list.add(new Pair<>(item.toString(),item.getValue()));
    }
    return list;
  }
}

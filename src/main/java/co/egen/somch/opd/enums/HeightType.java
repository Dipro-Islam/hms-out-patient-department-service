package co.egen.somch.opd.enums;

import org.javatuples.Pair;

import java.util.ArrayList;
import java.util.List;

public enum HeightType {
  FEET("Feet"),
  CM("Cm");

  private final String value;

  HeightType(String value){
    this.value=value;
  }

  public String getValue() {
    return value;
  }


  public static List<Pair<String, String>> getEnumListWithKeyAndValue() {
    List<Pair<String, String>> list = new ArrayList<Pair<String, String>>();
    for (HeightType item : HeightType.values()) {
      list.add(new Pair<>(item.toString(),item.getValue()));
    }
    return list;
  }
}

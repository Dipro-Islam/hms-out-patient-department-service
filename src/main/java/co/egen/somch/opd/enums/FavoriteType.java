package co.egen.somch.opd.enums;

import org.javatuples.Pair;

import java.util.ArrayList;
import java.util.List;

public enum FavoriteType {
  
  INVESTIGATION("Investigation"),
  DIAGNOSIS("Diagnosis"),
  CHIEF_COMPLAINT("Chief complaint"),
  CLINICAL_HISTORY("Clinical history"),
  SURGICAL("Surgical");

  private final String value;

  FavoriteType(String value){
    this.value=value;
  }

  public String getValue() {
    return value;
  }


  public static List<Pair<String, String>> getEnumListWithKeyAndValue() {
    List<Pair<String, String>> list = new ArrayList<Pair<String, String>>();
    for (FavoriteType item : FavoriteType.values()) {
      list.add(new Pair<>(item.toString(),item.getValue()));
    }
    return list;
  }

}

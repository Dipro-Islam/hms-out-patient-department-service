package co.egen.somch.opd.enums;

import org.javatuples.Pair;

import java.util.ArrayList;
import java.util.List;

public enum OtNoteType {
  Pre_Ot,
  Post_Ot;

  public static List<Pair<String, String>> getEnumListWithKeyAndValue() {
    List<Pair<String, String>> list = new ArrayList<Pair<String, String>>();
    for (OtNoteType item : OtNoteType.values()) {
      list.add(new Pair<>(item.toString(), item.toString()));
    }
    return list;
  }
}

package co.egen.somch.opd.enums;

import org.javatuples.Pair;

import java.util.ArrayList;
import java.util.List;

public enum PatientRelationTypeEnum {
  //todo: if update this please update the value in Frontend enum as well

	SELF("Self"),
	FATHER("Father"),
	MOTHER("Mother"),
	BROTHER("Brother"),
	SISTER("Sister"),
	SON("Son"),
	DAUGHTER("Daughter"),
	HUSBAND("Husband"),
  WIFE("Wife"),
  COUSIN("Cousin"),
  UNCLE("Uncle"),
  AUNT("Aunt"),
  NEPHEW("Nephew"),
  NIECE("Niece"),
  GRANDFATHER("Grand father"),
  GRANDMOTHER("Grand mother"),
  GRANDSON("Grand son"),
  GRANDDAUGHTER("Grand daughter"),
  FATHER_IN_LAW("Father in law"),
  MOTHER_IN_LAW("Mother in law"),
  BROTHER_IN_LAW("Brother in law"),
  FRIEND("Friend"),
  NEIGHBOUR("Neighbour"),
  OTHER("Other");

	private final String value;

	PatientRelationTypeEnum(String value){
		this.value=value;
	}
	
	public String getValue() {
		return value;
	}


  public static List<Pair<String, String>> getEnumListWithKeyAndValue() {
    List<Pair<String, String>> list = new ArrayList<Pair<String, String>>();
    for (PatientRelationTypeEnum item : PatientRelationTypeEnum.values()) {
      list.add(new Pair<>(item.toString(),item.getValue()));
    }
    return list;
  }

}

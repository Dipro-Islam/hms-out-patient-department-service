package co.egen.somch.opd.enums;

import org.javatuples.Pair;

import java.util.ArrayList;
import java.util.List;

public enum PatientTypeEnum {
  //todo: if update this please update the value in Frontend enum as well

	GENERAL("general"),
	VIP("V.I.P."),
	FREEDOM_FIGHTER("freedom fighter"),
  GOVT_SERVICE_HOLDER("govt service holder"),
  MEDICAL_STUDENT("medical student"),
  STUDENT("student"),
  HOSPITAL_STAFF("hospital staff");

	private final String value;
	
	PatientTypeEnum(String value){
		this.value=value;
	}
	
	public String getValue() {
		return value;
	}


  public static List<Pair<String, String>> getEnumListWithKeyAndValue() {
    List<Pair<String, String>> list = new ArrayList<Pair<String, String>>();
    for (PatientTypeEnum item : PatientTypeEnum.values()) {
      list.add(new Pair<>(item.toString(),item.getValue()));
    }
    return list;
  }


}

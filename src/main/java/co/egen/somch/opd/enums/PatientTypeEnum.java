package co.egen.somch.opd.enums;

import org.javatuples.Pair;

import java.util.ArrayList;
import java.util.List;

public enum PatientTypeEnum {
  //todo: if update this please update the value in Frontend enum as well

  GENERAL("General"),
  VIP("VIP"),
  FREEDOM_FIGHTER("Freedom Fighter"),
  GOVT_SERVICE_HOLDER("Govt service holder"),
  MEDICAL_STUDENT("Medical Student"),
  STUDENT("Student"),
  NURSE("Nurse"),
  WARD_BOY("Ward Boy"),
  HOSPITAL_STAFF("Hospital staff"),
  DOCTOR("Doctor");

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

package co.egen.somch.opd.enums;

import org.javatuples.Pair;

import java.util.ArrayList;
import java.util.List;

public enum RegistrationTypeEnum {
  //todo: if update this please update the value in Frontend enum as well

	WALK_IN("walk-in"),
	KIOSK("kiosk"),
	ONLINE("online"),
	MOBILE("mobile"),
	EMERGENCY("emergency"),
	FREE("free/privilege"),
	LABOR("laborRoom"),
	DEATH("death");
	
	private final String value;
	
	RegistrationTypeEnum(String value){
		this.value=value;
	}
	
	public String getValue() {
		return value;
	}


  public static List<Pair<String, String>> getEnumListWithKeyAndValue() {
    List<Pair<String, String>> list = new ArrayList<Pair<String, String>>();
    for (RegistrationTypeEnum item : RegistrationTypeEnum.values()) {
      list.add(new Pair<>(item.toString(),item.getValue()));
    }
    return list;
  }

}

package co.egen.somch.opd.enums;

import co.egen.somch.common.exception.InvalidEnumKeyException;
import co.egen.somch.common.exception.InvalidEnumValueException;
import org.javatuples.Pair;
import org.javatuples.Triplet;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public enum OpdLookupEnum {
    //todo: if update this please update the value in Frontend enum as well
    
    CHIEF_COMPLAINT ("Chief complaint", null),
    DURATION ("Duration", null),
    CLINICAL_HISTORY ("Clinical history", null),
    ALLERGY_SEVERITY ("Allergy severity", null),
    PACK_TYPE("Pack type", null),
    DISPOSAL ("Disposal", null),
    INSTRUCTION ("Instruction", null),
    REFERRED_HOSPITAL ("Referred Hospital", null),
    PROVISIONAL_DIAGNOSIS  ("Provisional Diagnosis", null),
    DISEASE ("Disease", null),
    CHRONIC_DISEASE ("Chronic Disease", null),
    NON_MEDICINE_ALLERGY ("Non Medicine Allergy", null),
    ADVICE ("Advice", null),
    PROCEDURE ("Procedure", null);

    private final String value;
    private final String parentKey;
    
    OpdLookupEnum(String value, String parentKey) {
        this.value = value;
        this.parentKey = parentKey;
    }
    
    public String getValue() {
        return value;
    }
    
    public String getParentKey() {
        return parentKey;
    }
    
    public static OpdLookupEnum getEnumByKey(String key) {
        for (OpdLookupEnum item : OpdLookupEnum.values()) {
            if (item.toString().equals(key)) {
                return item;
            }
        }
        throw new InvalidEnumKeyException();
    }
    
    public static OpdLookupEnum getEnumByValue(String value) {
        for (OpdLookupEnum item : OpdLookupEnum.values()) {
            if (item.getValue().equals(value)) {
                return item;
            }
        }
        throw new InvalidEnumValueException();
    }
    
    public static OpdLookupEnum getEnumByParentKey(String parentKey) {
        for (OpdLookupEnum item : OpdLookupEnum.values()) {
            if (item.getParentKey().equals(parentKey)) {
                return item;
            }
        }
        throw new InvalidEnumValueException();
    }
    
    public static List<OpdLookupEnum> getAllEnumList() {
        return Arrays.asList(OpdLookupEnum.values());
    }
    
    public static List<String> getAllEnumListInString() {
        List<String> list = new ArrayList<String>();
        for (OpdLookupEnum item : OpdLookupEnum.values()) {
            list.add(item.toString());
        }
        return list;
    }
    
    public static boolean isValidKey(String key) {
        for (OpdLookupEnum item : OpdLookupEnum.values()) {
            if (item.toString().equals(key)) {
                return true;
            }
        }
        throw new InvalidEnumKeyException();
    }
    
    public static boolean isValidValue(String value) {
        for (OpdLookupEnum item : OpdLookupEnum.values()) {
            if (item.getValue().equals(value)) {
                return true;
            }
        }
        throw new InvalidEnumValueException();
    }
    
    public static List<Pair<String, String>> getEnumListWithKeyAndValue() {
        List<Pair<String, String>> list = new ArrayList<Pair<String, String>>();
        for (OpdLookupEnum item : OpdLookupEnum.values()) {
            list.add(new Pair<>(item.toString(), item.getValue()));
        }
        return list;
    }
    
    public static List<Triplet<String, String, String>> getEnumListWithKeyAndValueAndParentKey() {
        List<Triplet<String, String, String>> list = new ArrayList<>();
        for (OpdLookupEnum item : OpdLookupEnum.values()) {
            list.add(new Triplet<>(item.toString(), item.getValue(), item.getParentKey()));
        }
        return list;
    }
}

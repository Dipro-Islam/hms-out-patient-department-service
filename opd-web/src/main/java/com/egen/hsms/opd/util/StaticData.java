package com.egen.hsms.opd.util;

public interface StaticData {

    static final String HOSPITAL_DATA_SAVE_MESSAGE = "Hospital data saved successfully";

    static final String LOGGER_SAVE_ERROR_MESSAGE = "Error while save hospital data {}";

    static final String LOGGER_GET_ALL_DATA = "Error while get all hospital data {}";

    static final String LOGGER_GET_DATA = "Error while get hospital data {}";

    static final String HOSPITAL_DATA_UPDATE = "Hospital Data updated successfully";

    static final String LOGGER_UPDATE_HOSPITAL_DATA = "Error while update hospital data {}";

    static final String HOSPITAL_DATA_DELETE = "Hospital Data deleted!";

    static final String LOGGER_UPDATE_ERROR = "Error while delete hospital data {}";

    static final String ERROR = "Error";

    //====================== Service Error Message =========================
    static final String HOSPITAL_DATA_SAVE_ERROR_MESSAGE = "Entered HospitalPk/email values are null";

    static final String ENTITY_NOT_FOUND = "Hospital Entity with this Id is not found";


    //===================== DMP Sample ============
    String DMP_SAVE_MESSAGE = "DMP Sample data save successfully";
    String DMP_SAVE_ERROR_MESSAGE = "Error while saving DMP sample data  {}";
    String DMP_UPDATE_MESSAGE = "DMP Sample data update successfully";
    String DMP_UPDATE_ERROR_MESSAGE = "Error while updating DMP sample data  {}";
    String DMP_DATA_RETRIEVE_ERROR_MESSAGE = "Error while retrieving DMP sample data  {}";
    String DMP_ALL_DATA_RETRIEVE_ERROR_MESSAGE = "Error while retrieving all DMP sample data  {}";

    //================== SGC Item type ================
    String SGC_SAVE_MESSAGE = "SGC itemType data save successfully";
    String SGC_SAVE_ERROR_MESSAGE = "Error while saving SGC itemType data  {}";
    String SGC_UPDATE_MESSAGE = "SGC itemType data update successfully";
    String SGC_DELETE_MESSAGE = "SGC itemType data delete successfully";
    String SGC_ERROR_UPDATE_MESSAGE = "Error while updating SGC itemType data  {}";
    String SGC_ERROR_DELETE_MESSAGE = "Error while delete SGC itemType data  {}";
    String SGC_RETRIEVE_ERROR_MESSAGE = "Error while retrieving SGC itemType data  {}";
    String SGC_ALL_DATA_RETRIEVE_ERROR = "Error while retrieving all SGC itemType data  {}";


    //====================== Ward Api ===================
    String WARD_EMPTY_VALUE_RECEIVED = "Empty data received for saving ward data!";
    String WARD_EMPTY_ID_RECEIVED = "Empty id received for retrieving ward data!";
    String WARD_NOT_FOUND_MESSAGE = "Ward with this id is not found";
    String WARD_DATA_SAVE_MESSAGE = "ward data saved success!";
    String WARD_SAVE_ERROR_MESSAGE = "Error occurred while save ward data {}";
    String WARD_ALL_DATA_RETRIEVE_ERROR_MESSAGE = "Error occurred while get all ward data {}";
    String WARD_SINGLE_DATA_RETRIEVE_ERROR_MESSAGE = "Error occurred while get ward data {} by id";
    String WARD_DATA_SEARCH_ERROR_MESSAGE = "Error occurred while search ward data by ward name {}";
    String WARD_DATA_UPDATE = "Ward data updated successfully";
    String WARD_DATA_UPDATE_ERROR_MESSAGE = "Error occurred while update ward data {}";

}

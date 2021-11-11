package com.egen.hsms.opd.util;

public interface StaticData {

     String HOSPITAL_DATA_SAVE_MESSAGE = "Hospital data saved successfully";

     String LOGGER_SAVE_ERROR_MESSAGE = "Error while save hospital data {}";

     String LOGGER_GET_ALL_DATA = "Error while get all hospital data {}";

     String LOGGER_GET_DATA = "Error while get hospital data {}";

     String HOSPITAL_DATA_UPDATE = "Hospital Data updated successfully";

     String LOGGER_UPDATE_HOSPITAL_DATA = "Error while update hospital data {}";

     String HOSPITAL_DATA_DELETE = "Hospital Data deleted!";

     String LOGGER_UPDATE_ERROR = "Error while delete hospital data {}";

     String ERROR = "Error";

    //====================== Service Error Message =========================
     String HOSPITAL_DATA_SAVE_ERROR_MESSAGE = "Entered HospitalPk/email values are null";

     String ENTITY_NOT_FOUND = "Hospital Entity with this Id is not found";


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


    //========================Radiology Test, Radiology Modality and Modality Type=====================
    String RADIOLOGY_SAVE = "Radiology test data saved successfully";
    String RADIOLOGY_UPDATE = "Radiology test data update successfully";
    String RADIOLOGY_DELETE = "Radiology test data deleted";
    String RADIOLOGY_SAVE_ERROR = "Error occurred while saving radiology test data {}!";
    String RADIOLOGY_UPDATE_ERROR = "Error occurred while updating radiology test data {}!";
    String RADIOLOGY_DELETE_ERROR = "Error occurred while deleting radiology test data {}!";
    String RADIOLOGY_DATA_RETRIEVE_ERROR_MESSAGE = "Error while retrieving Radiology test data {}";
    String RADIOLOGY_NOT_FOUND = "Radiology Item with this ID is not fond";
    String RADIOLOGY_ALREADY_DELETED = "This Radiology item already deleted";

    String RADIOLOGY_MODALITY_SAVE = "Radiology modality data saved successfully";
    String RADIOLOGY_MODALITY_UPDATE = "Radiology modality data update successfully";
    String RADIOLOGY_MODALITY_DELETE = "Radiology modality data deleted";
    String RADIOLOGY_MODALITY_SAVE_ERROR = "Error occurred while saving radiology modality data {}!";
    String RADIOLOGY_MODALITY_UPDATE_ERROR = "Error occurred while updating radiology modality data {}!";
    String RADIOLOGY_MODALITY_DELETE_ERROR = "Error occurred while deleting radiology modality data {}!";
    String RADIOLOGY_MODALITY_DATA_RETRIEVE_ERROR_MESSAGE = "Error while retrieving Radiology modality data {}";
    String RADIOLOGY_MODALITY_NOT_FOUND = "Radiology Modality with this id is not found!";
    String SERVICE_ITEM_NOT_FOUND = "Item with this ID is not found!";

    String RADIOLOGY_MODALITY_TYPE_SAVE = "Radiology modality type data saved successfully";
    String RADIOLOGY_MODALITY_TYPE_UPDATE = "Radiology modality Type data update successfully";
    String RADIOLOGY_MODALITY_TYPE_DELETE = "Radiology modality type data deleted";
    String RADIOLOGY_MODALITY_TYPE_SAVE_ERROR = "Error occurred while saving radiology modality type data {}!";
    String RADIOLOGY_MODALITY_TYPE_UPDATE_ERROR = "Error occurred while updating radiology modality type data {}!";
    String RADIOLOGY_MODALITY_TYPE_DELETE_ERROR = "Error occurred while deleting radiology modality type data {}!";

    String RADIOLOGY_MODALITY_TYPE_DATA_RETRIEVE_ERROR_MESSAGE = "Error while retrieving Radiology modality type data {}";



    //================================= Department =========================

    String DEPARTMENT_NOT_FOUND = "Department with this id is not found!";

    //=============== Drug Disease interaction ====================
    //================== SGC Item type ================
    String DRUG_DISEASE_INTERACTION_SAVE = "Drug disease interaction data save successfully";
    String DRUG_DISEASE_INTERACTION_SAVE_ERROR_MESSAGE = "Error while saving Drug disease interaction data  {}";
    String DRUG_DISEASE_INTERACTION_UPDATE_MESSAGE = "Drug disease interaction data update successfully";
    String DRUG_DISEASE_INTERACTION_DELETE_MESSAGE = "Drug disease interaction data delete successfully";
    String DRUG_DISEASE_INTERACTION_ERROR_UPDATE_MESSAGE = "Error while updating Drug disease interaction data  {}";
    String DRUG_DISEASE_INTERACTION_ERROR_DELETE_MESSAGE = "Error while delete Drug disease interaction data  {}";
    String DRUG_DISEASE_INTERACTION_RETRIEVE_ERROR_MESSAGE = "Error while retrieving Drug disease interaction data  {}";
    String DRUG_DISEASE_INTERACTION_ALL_DATA_RETRIEVE_ERROR = "Error while retrieving all Drug disease interaction data  {}";




}

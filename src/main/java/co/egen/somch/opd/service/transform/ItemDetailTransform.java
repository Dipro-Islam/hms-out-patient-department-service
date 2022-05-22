package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.ItemDetailDto;
import co.egen.somch.opd.dto.ItemTypeDto;
import co.egen.somch.opd.entity.ItemDetail;

import java.util.Objects;

import static co.egen.somch.opd.service.transform.ItemTypeTransform.prepareItemTypeDto;

public class ItemDetailTransform {
  public static ItemDetailDto prepareItemDetailResponse(ItemDetail itemDetail, ItemDetailDto.ItemDetailDtoBuilder builderDto) {
    return builderDto
        .id(itemDetail.getId())
        .itemName(itemDetail.getItemName())
        .itemTypeDto(Objects.nonNull(itemDetail.getItemType()) ?
            prepareItemTypeDto(itemDetail.getItemType(), ItemTypeDto.builder()) : null)
        .itemTypeId(itemDetail.getItemTypeId())
        .departmentId(itemDetail.getDepartmentId())
        .activeStatus(itemDetail.getActiveStatus())
        .salesPrice(itemDetail.getSalesPrice())
        .salesPricePrevious(itemDetail.getSalesPricePrevious())
        .purchasePrice(itemDetail.getPurchasePrice())
        .purchasePricePrevious(itemDetail.getPurchasePricePrevious())
        .vat(itemDetail.getVat())
        .discApplicable(itemDetail.getDiscApplicable())
        .maximumDiscountPercent(itemDetail.getMaximumDiscountPercent())
        .maximumDiscountAmount(itemDetail.getMaximumDiscountAmount())
        .urgentFeeAmount(itemDetail.getUrgentFeeAmount())
        .ipdUrgAmount(itemDetail.getIpdUrgAmount())
        .statFeePercent(itemDetail.getStatFeePercent())
        .normalDeliveryHour(itemDetail.getNormalDeliveryHour())
        .urgentDeliveryHour(itemDetail.getUrgentDeliveryHour())
        .statDeliveryHour(itemDetail.getStatDeliveryHour())
        .referenceHeadNo(itemDetail.getReferenceHeadNo())
        .unitOfMeasureId(itemDetail.getUnitOfMeasureId())
        .manufacturerId(itemDetail.getManufacturerId())
        .inBoxQuantity(itemDetail.getInBoxQuantity())
        .genericId(itemDetail.getGenericId())
        .routeId(itemDetail.getRouteId())
        .containerInd(itemDetail.getContainerInd())
        .analyzerInd(itemDetail.getAnalyzerInd())
        .modalityInd(itemDetail.getModalityInd())
        .dynamicRateInd(itemDetail.getDynamicRateInd())
        .emergencyItemInd(itemDetail.getEmergencyItemInd())
        .daycareInd(itemDetail.getDaycareInd())
        .testShortName(itemDetail.getTestShortName())
        .testSampleId(itemDetail.getTestSampleId())
        .defaultAnalyzerNo(itemDetail.getDefaultAnalyzerNo())
        .testTemplateId(itemDetail.getTestTemplateId())
        .testMethod(itemDetail.getTestMethod())
        .reportHeader(itemDetail.getReportHeader())
        .comments(itemDetail.getComments())
        .reportGroup(itemDetail.getReportGroup())
        .noSampleCollReq(itemDetail.getNoSampleCollReq())
        .noSamColl(itemDetail.getNoSamColl())
        .singleTestInd(itemDetail.getSingleTestInd())
        .reOrderLevel(itemDetail.getReOrderLevel())
        .otServiceInd(itemDetail.getOtServiceInd())
        .brand(itemDetail.getBrand())
        .modelInfo(itemDetail.getModelInfo())
        .origin(itemDetail.getOrigin())
        .expirable(itemDetail.getExpirable())
        .batchIssueType(itemDetail.getBatchIssueType())
        .purAccountId(itemDetail.getPurAccountId())
        .purRetAccountId(itemDetail.getPurRetAccountId())
        .itemUomName(itemDetail.getItemUomName())
        .itemCategory(itemDetail.getItemCategory())
        .packType(itemDetail.getPackType())
        .genericName(itemDetail.getGenericName())
        .routeName(itemDetail.getRouteName())
        .otDuration(itemDetail.getOtDuration())
        .medicinePower(itemDetail.getMedicinePower())
        .medicineUnit(itemDetail.getMedicineUnit())
        .createdDate(itemDetail.getCreatedDate())
        .lastModifiedDate(itemDetail.getLastModifiedDate())
        .build();
  }
}

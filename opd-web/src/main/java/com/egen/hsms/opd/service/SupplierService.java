package com.egen.hsms.opd.service;

import com.egen.hsms.opd.dto.SupplierDTO;
import com.egen.hsms.opd.entity.Supplier;
import com.egen.hsms.opd.repository.SupplierRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;

@Service
@Transactional
@Slf4j
@RequiredArgsConstructor
public class SupplierService {
    private final SupplierRepository supplierRepository;


    public Supplier saveOrUpdateSupplier(SupplierDTO supplierDTO) {
        Supplier supplier = null;
        if (!supplierDTO.getId().equals("")) {
            supplier = supplierRepository.findById(Long.parseLong(supplierDTO.getId())).get();
        } else {
            supplier = new Supplier();
        }
        supplier.setSupplierUid(supplierDTO.getSupplierUid());
        supplier.setSupplierName(supplierDTO.getSupplierName());
        supplier.setCompanyName(supplierDTO.getSupplierName());
        supplier.setDescription(supplierDTO.getDescription());
        supplier.setAddress1(supplierDTO.getAddress1());
        supplier.setAddress12(supplierDTO.getAddress2());
        supplier.setMobile(supplierDTO.getMobile());
        supplier.setPhone1(supplierDTO.getPhone1());
        supplier.setPhone2(supplierDTO.getPhone2());
        supplier.setFax(supplierDTO.getFax());
        supplier.setEmail(supplierDTO.getEmail());
        supplier.setWeb(supplierDTO.getWeb());
        supplier.setContactPerson(supplierDTO.getContactPerson());
        supplier.setContactPersonJobtitle(supplierDTO.getContactPersonJobtitle());
        supplier.setContactPersonPhone(supplierDTO.getContactPersonPhone());
        supplier.setForeignInd(supplierDTO.getForeignInd()? 0 : 1);
        supplier.setManufecturerInd(supplierDTO.getManufecturerInd()? 0 : 1);
        supplier.setSupplierIndicator(supplierDTO.getSupplierIndicator()? 0 : 1);
        supplier.setBiddingCapableInd(supplierDTO.getBiddingCapableInd()? 0 : 1);
        supplier.setCountryName(supplierDTO.getCountryName());
        supplier.setStatus(supplierDTO.getStatus() ? 0 : 1);
        return supplierRepository.save(supplier);
    }

    public Page<Supplier> getAllWithPagination(Integer page, Integer size) {
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by("id").descending());
        Page<Supplier> supplierPage = supplierRepository.findAll(pageRequest);
        return supplierPage;
    }
}

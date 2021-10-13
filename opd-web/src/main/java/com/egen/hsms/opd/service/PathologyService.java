package com.egen.hsms.opd.service;

import com.egen.hsms.opd.repository.PathologyItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PathologyService {
    @Autowired
    private PathologyItemRepository pathologyItemRepository;

}

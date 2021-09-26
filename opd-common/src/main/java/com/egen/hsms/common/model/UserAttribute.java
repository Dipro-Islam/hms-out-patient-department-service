package com.egen.hsms.common.model;

import java.util.List;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@Accessors(chain = true)
public class UserAttribute {

    private String keycloakUserId;
    private String emailAddress;
    private List<String> serviceUnit;
    private List<String> rooms;
    private List<String> hospital;
    
}

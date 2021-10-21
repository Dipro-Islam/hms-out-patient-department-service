package com.egen.hsms.opd.entity;

import lombok.Data;

import javax.persistence.*;

@Entity
@Table(name = "emrip_s_ward")
@Data
public class Ward {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long departmentId;
    private Long roomId;
    @Enumerated(value = EnumType.STRING)
    private GenderEnum genderEnum;

}

package com.egen.hsms.opd.entity;

import com.egen.hsms.common.entity.Auditable;
import com.egen.hsms.common.entity.Department;
import com.egen.hsms.opd.dto.BedCategory;
import com.egen.hsms.opd.dto.BedStatus;
import lombok.*;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "emrip_s_bed")
@Getter
@Setter
@ToString
public class Bed  extends Auditable<String> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "bed_pk_no")
    private Long id;

    @Column(name = "bed_uid")
    private String bedUid;

    @Column(name = "bed_name")
    private String bedName;

    @ManyToOne
    @JoinColumn(name = "ward_pk_no")
    private Ward ward;

    @ManyToOne
    @JoinColumn(name = "su_pk_no")
    private Department department;

    @Column(name = "bed_status")
    private Integer bedStatus;

    @Column(name = "bed_category")
    private Integer bedCategory;

    @Column(name = "selected_datetime")
    private Date selectedDateTime;

    @Column(name = "remarks")
    private String remarks;

    @Column(name = "status")
    private Integer status;

}

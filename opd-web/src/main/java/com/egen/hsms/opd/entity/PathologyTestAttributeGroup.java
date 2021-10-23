package com.egen.hsms.opd.entity;

import com.egen.hsms.common.entity.Auditable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;


@Entity
@Table(name = "dmp_s_testattrgroup")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PathologyTestAttributeGroup extends Auditable<String> {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "test_group_pk_no")
    private Long id;
    @Column(name = "test_group_uid")
    private String testGroupUid;
    @Column(name = "attriroup_sl")
    private Integer attriroupSl;
    @Column(name = "attrgroup")
    private String attrgroup;
    @Column(name = "status")
    private Integer status;
}

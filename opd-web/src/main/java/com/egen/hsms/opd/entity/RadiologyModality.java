package com.egen.hsms.opd.entity;

import com.egen.hsms.common.entity.Auditable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import javax.persistence.*;

@Entity
@Table(name = "dmr_s_modality")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class RadiologyModality extends Auditable<String> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "modality_pk_no")
    private Long id;
    @Column(name = "modality_uid")
    private String modalityUid;
    @Column(name = "modality_name")
    private String modalityName;
    @Column(name = "description")
    private String description;



}

package com.egen.hsms.opd.entity;

import com.egen.hsms.common.entity.Auditable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import javax.persistence.*;

@Entity
@Table(name = "dmr_s_modality_item")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class RadiologyModalityType extends Auditable<String> {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "modality_map_pk_no")
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "modality_pk_no")
    private RadiologyModality radiologyModality;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "item_pk_no")
    private PathologyItem pathologyItem ;


}

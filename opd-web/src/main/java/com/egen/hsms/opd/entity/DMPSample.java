package com.egen.hsms.opd.entity;

import com.egen.hsms.common.entity.Auditable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import javax.persistence.*;


@ToString
@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "dmp_s_sample")
public class DMPSample extends Auditable<String> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "sam_pk_no", nullable = false)
    private Long id;
    @Column(name = "sam_uid")
    private String sampleUid;
    @Column(name = "sam_name")
    private String sampleName;

    public DMPSample(String sampleUid, String sampleName) {
        this.sampleUid = sampleUid;
        this.sampleName = sampleName;
    }
}

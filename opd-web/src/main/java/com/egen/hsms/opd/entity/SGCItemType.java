package com.egen.hsms.opd.entity;

import com.egen.hsms.common.entity.Auditable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import javax.persistence.*;
import java.util.Date;


@ToString
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "sgc_itemtype")
public class SGCItemType extends Auditable<String> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "itemtype_pk_no", nullable = false)
    private Long id;
    @Column(name = "par_itemtype_no")
    private Double parItemTypeNo;
    @Column(name = "item_type_name")
    private String itemTypeName;
    @Column(name = "sl_no")
    private Double slNo;
    @Column(name = "acc_ledger_no")
    private Double accountLedgerNo;
    @Column(name = "acc_par_itemtype_no")
    private Double accountItemTypeNo;
    @Column(name = "type_auto_con_ind")
    private Integer autoConInd;
    @Column(name = "itemtype_uid")
    private String itemTypeUid;
    @Column(name = "au_entry_session")
    private String entrySession;
    @Column(name = "au_entry_hospital_pk_no")
    private Long entryHospitalPk;
    @Column(name = "au_update_session")
    private String auUpdateSession;
    @Column(name = "au_update_hospital_pk_no")
    private Long updateHospitalPkNo;
    @Column(name = "au_sync_hospital_pk_no")
    private Long syncHospitalPkNo;
    @Column(name = "au_sync_at")
    @Temporal(TemporalType.DATE)
    private Date syncAt;

    public SGCItemType(Double parItemTypeNo, String itemTypeName, Double slNo, Double accountLedgerNo,
                       Double accountItemTypeNo, Integer autoConInd, String itemTypeUid, String entrySession,
                       Long entryHospitalPk, String auUpdateSession, Long updateHospitalPkNo,
                       Long syncHospitalPkNo, Date syncAt) {

        this.parItemTypeNo = parItemTypeNo;
        this.itemTypeName = itemTypeName;
        this.slNo = slNo;
        this.accountLedgerNo = accountLedgerNo;
        this.accountItemTypeNo = accountItemTypeNo;
        this.autoConInd = autoConInd;
        this.itemTypeUid = itemTypeUid;
        this.entrySession = entrySession;
        this.entryHospitalPk = entryHospitalPk;
        this.auUpdateSession = auUpdateSession;
        this.updateHospitalPkNo = updateHospitalPkNo;
        this.syncHospitalPkNo = syncHospitalPkNo;
        this.syncAt = syncAt;
    }
}


package com.egen.hsms.common.entity;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.persistence.*;

@Entity
@Table(name = "ssa_room")
@Getter
@Setter
@ToString
public class Room extends Auditable<String> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "room_pk_no")
    private Long id;

    @Column(name = "room_uid")
    private String roomUid;

    @Column(name = "room_name")
    private String roomName;

    @Column(name = "room_description")
    private String roomDescription;

    @Column(name = "floor_lup_pk_no")
    private Long floorLookupListId;

    @Column(name = "room_capacity")
    private Integer roomCapacity;

    @Column(name = "room_size")
    private String size;

    @ManyToOne(optional = false)
    @JoinColumn(name = "su_pk_no")
    private Department department;

    @Column(name = "waiting_room_display")
    private Integer waitingRoomDisplay;

    @Column(name = "room_category_lup_pk_no")
    private Long roomCategoryLookupListId;

    @Column(name = "floor_name")
    private String floorName;

    @Column(name = "ot_ind")
    private Integer otInd;

    @Column(name = "opd_ind")
    private Integer opdInd;

    @Column(name = "status")
    private Integer status;

}

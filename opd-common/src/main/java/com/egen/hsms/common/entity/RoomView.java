package com.egen.hsms.common.entity;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "ssa_room_view")
@Getter
@Setter
public class RoomView {

    @Id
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

    @Column(name = "su_pk_no")
    private Long serviceUnitId;

    @Column(name = "su_name")
    private String suName;

    @Column(name = "waiting_room_display")
    private Integer waitingRoomDisplay;

    @Column(name = "room_category_lup_pk_no")
    private Long roomCategoryLookupListId;

    @Column(name = "status")
    private Integer status;
}

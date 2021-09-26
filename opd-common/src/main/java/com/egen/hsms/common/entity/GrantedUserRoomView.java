package com.egen.hsms.common.entity;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "granted_user_room_vw")
@Getter
@Setter
public class GrantedUserRoomView {

    @Id
    @Column(name = "serial_number")
    private Long id;

    @Column(name = "user_pk_no")
    private Long userId;

    @Column(name = "user_name")
    private String username;

    @Column(name = "room_pk_no")
    private Long roomId;

    @Column(name = "room_name")
    private String roomName;

    @Column(name = "su_pk_no")
    private Long serviceUnitId;

    @Column(name = "su_name")
    private String serviceUnitName;

    @Column(name = "mapping_pk_no1")
    private Long mappingPkNo1;

    @Column(name = "mapping_pk_no2")
    private Long mappingPkNo2;

    @Column(name = "lookup_pk_no")
    private Long lookupId;

    @Column(name = "lookupmap_pk_no")
    private Long lookupMapId;

    @Column(name = "cash_point_ind")
    private Long cashPointInd;

}

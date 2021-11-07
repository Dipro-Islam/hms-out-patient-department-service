package com.egen.hsms.common.repository;

import com.egen.hsms.common.dto.DoctorRoom;
import com.egen.hsms.common.entity.Department;
import com.egen.hsms.common.entity.Room;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {

    Optional<Room> findByRoomUid(String uid);
    
    List<Room> findAllByStatus(Integer status);
    
    Page<Room> findAllByStatus(Integer status, Pageable pageable);
    
    List<Room> findAllByDepartmentId(Long id);
    
    List<Room> findAllByDepartmentAndStatus(Department department, Integer status);
    //and r.roomUid IN (:rooms)
//    @Query("SELECT new com.egen.hsms.common.dto.DoctorRoom(r.roomUid, r.roomName, d.departmentName, u.name) "
//            + " FROM Room r Left JOIN DoctorVisitLog dv on r.id = dv.room.id"
//            + " Left JOIN Department d on r.department.id = d.id"
//            + " Left JOIN User u on dv.user.id = u.id"
//            + " where r.status = 1 "
//            + " ORDER BY r.department.departmentName")
//    List<DoctorRoom> findAllRoomWithAssignDoctor(@Param("rooms") Set<String> rooms);
    
    List<Room> findByRoomUidIn(Set<String> roomUidList);
}

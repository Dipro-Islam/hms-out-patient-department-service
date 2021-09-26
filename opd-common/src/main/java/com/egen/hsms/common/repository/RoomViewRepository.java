package com.egen.hsms.common.repository;

import com.egen.hsms.common.entity.Room;
import com.egen.hsms.common.entity.RoomView;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoomViewRepository extends JpaRepository<RoomView, Long> {

    Page<RoomView> findAllByStatus(Integer status, Pageable pageable);
}

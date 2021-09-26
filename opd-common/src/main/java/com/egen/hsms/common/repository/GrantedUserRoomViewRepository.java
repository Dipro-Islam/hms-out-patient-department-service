package com.egen.hsms.common.repository;

import com.egen.hsms.common.entity.GrantedUserRoomView;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GrantedUserRoomViewRepository extends JpaRepository<GrantedUserRoomView, Long> {
}

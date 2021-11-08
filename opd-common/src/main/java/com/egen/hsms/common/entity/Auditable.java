package com.egen.hsms.common.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.EntityListeners;
import javax.persistence.MappedSuperclass;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;


@MappedSuperclass
@Data
@EntityListeners(AuditingEntityListener.class)
@Setter
@Getter
public class Auditable<T> {

    @CreatedBy
    @Column(name = "au_entry_by", updatable = false)
    protected T createdBy;

    @CreatedDate
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "au_entry_at", updatable = false)
    protected Date createdDate;

    @LastModifiedBy
    @Column(name = "au_update_by", insertable = false)
    protected T lastModifiedBy;

    @LastModifiedDate
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "au_update_at")
    protected Date lastModifiedDate;
    
    @Column(name = "status")
    protected Integer status;

}

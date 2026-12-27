package com.recipick.common;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;

@MappedSuperclass
public class BaseTimeEntity {

    @Column(name = "created_at", nullable = false, updatable = false)
    private OffsetDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime upadatedAt;

    @PrePersist
    protected void oncreated(){
        OffsetDateTime now = OffsetDateTime.now(ZoneOffset.UTC);
        createdAt = now;
        upadatedAt = now;
    }

    @PreUpdate
    protected  void onupdated(){
        upadatedAt = OffsetDateTime.now(ZoneOffset.UTC);
    }

    public OffsetDateTime getcreatedAt(){
        return createdAt;
    }

    public OffsetDateTime getUpadateAt(){
        return upadatedAt;
    }
}



package com.researchvault.commons.entity;

import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import java.io.Serializable;
import org.hibernate.validator.constraints.UUID;

@MappedSuperclass
public abstract class BaseEntity implements Serializable {

    @Id
    @UUID
    private String id;

    public String getId() {
        return id;
    }

    @Override
    public String toString() {
        return "BaseEntity{" +
            "id='" + id + '\'' +
            '}';
    }
}

package org.vasanth.bookmyshow.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;

@MappedSuperclass
@Getter
@Setter
public class BaseModel {
    @CreationTimestamp
    private Date createdAt;

    @UpdateTimestamp
    private Date updateAt;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
}

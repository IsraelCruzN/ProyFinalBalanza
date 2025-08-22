package models;

import java.time.LocalDateTime;

public abstract class BaseEntity {
    private Integer id; // Encapsulado
    private LocalDateTime createdAt = LocalDateTime.now();


    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}

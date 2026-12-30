
package com.kartel.admin.entity;

import jakarta.persistence.*;

@Entity
@Table(
    name = "admin_bootstrap_state",
    schema = "admin"
)
public class AdminBootstrapState {

    @Id
    private Long id;

    @Column(nullable = false)
    private boolean completed;

    protected AdminBootstrapState() {}

    public Long getId() {
        return id;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}

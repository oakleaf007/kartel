
package com.kartel.admin.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import org.springframework.stereotype.Repository;

import jakarta.persistence.LockModeType;

import com.kartel.admin.entity.AdminBootstrapState;

@Repository
public interface AdminBootstrapStateRepository
        extends JpaRepository<AdminBootstrapState, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
        SELECT s
        FROM AdminBootstrapState s
        WHERE s.id = :id
    """)
    Optional<AdminBootstrapState> findForUpdate(
            @Param("id") Long id
    );
}

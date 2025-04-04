package com.ssafy.s12p21d206.achu.storage.db.core;

import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

public interface MemoryJpaRepository extends JpaRepository<MemoryEntity, Long> {

  Optional<MemoryEntity> findByIdAndEntityStatus(Long memoryId, EntityStatus entityStatus);

  List<MemoryEntity> findByBabyIdAndEntityStatus(
      Long babyId, Pageable pageable, EntityStatus entityStatus);

  boolean existsByIdAndEntityStatus(Long memoryId, EntityStatus entityStatus);

  @Modifying
  @Query(
      "update MemoryEntity m set m.entityStatus = :status where m.babyId in :babyIds and m.entityStatus = :currentStatus")
  int bulkUpdateEntityStatusByUserId(
      List<Long> babyIds, EntityStatus currentStatus, EntityStatus status);
}

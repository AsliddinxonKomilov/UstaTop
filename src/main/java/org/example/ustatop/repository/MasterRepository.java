package org.example.ustatop.repository;

import org.example.ustatop.entity.Master;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface MasterRepository extends JpaRepository<Master, UUID> {
    List<Master> findByCategoryId(UUID categoryId);
}

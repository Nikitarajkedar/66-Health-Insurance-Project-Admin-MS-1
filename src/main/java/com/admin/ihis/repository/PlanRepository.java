package com.admin.ihis.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.admin.ihis.entity.PlanEntity;
@Repository
public interface PlanRepository extends JpaRepository<PlanEntity, Integer> {

}

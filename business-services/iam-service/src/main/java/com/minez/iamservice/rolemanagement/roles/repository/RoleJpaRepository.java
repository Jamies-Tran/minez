package com.minez.iamservice.rolemanagement.roles.repository;

import org.springframework.data.jpa.repository.JpaRepository;

interface RoleJpaRepository extends JpaRepository<RoleJpaEntity, Long> {
    Boolean existsByRoleCode(String roleCode);
}

package com.minez.iamservice.rolemanagement.reference.scopes.repository;

import com.minez.iamservice.rolemanagement.reference.rolescopes.domain.argument.RoScopeSearchInRole;
import com.minez.iamservice.rolemanagement.reference.scopes.domain.RoScope;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Repository;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class RoScopeRepository {
    RoScopeJpaRepository repository;

    public Boolean existsAllScopeByScopeUuidIn(List<UUID> scopeUuids) {
        List<UUID> existUuids = repository.findAllScopeUuidByScopeUuidInAndIsEnabledTrue(scopeUuids);
        Set<UUID> existUuidSet = new HashSet<>(existUuids);
        return existUuidSet.containsAll(scopeUuids);
    }

    public Page<RoScope> findAll(RoScopeSearchInRole search, PageRequest pageRequest) {
        return repository.findAll(search, pageRequest)
                .map(RoScopeJpaEntity::convertDomain);
    }
}

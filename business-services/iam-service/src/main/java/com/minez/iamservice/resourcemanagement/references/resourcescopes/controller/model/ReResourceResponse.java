package com.minez.iamservice.resourcemanagement.references.resourcescopes.controller.model;

import com.minez.iamservice.resourcemanagement.references.resourcescopes.domain.ReResource;
import com.minez.iamservice.resourcemanagement.references.scopes.domain.ReScope;
import lombok.Builder;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

@Builder
public record ReResourceResponse(
        Long resourceId,
        UUID parentUuid,
        UUID resourceUuid,
        String resourceCode,
        String resourceName,
        String resourceType,
        String description,
        Boolean isEnabled,
        List<ReScopeResponse> scopes
) {
    public static ReResourceResponse applyDomain(ReResource domain) {
        List<ReScopeResponse> scopes;
        List<ReScope> scopeDomains = domain.scopes();
        if(CollectionUtils.isEmpty(scopeDomains)) {
            scopes = List.of();
        } else {
            scopes = scopeDomains.stream()
                    .map(ReScopeResponse::applyDomain)
                    .toList();
        }
        return ReResourceResponse.builder()
                .resourceId(domain.resourceId())
                .resourceUuid(domain.resourceUuid())
                .resourceCode(domain.resourceCode())
                .resourceName(domain.resourceName())
                .resourceType(domain.resourceType())
                .description(domain.description())
                .isEnabled(domain.isEnabled())
                .scopes(scopes)
                .build();
    }
}

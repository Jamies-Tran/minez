package com.minez.iamservice.resourcemanagement.references.resourcescopes.domain;

import com.minez.iamservice.resourcemanagement.references.scopes.domain.ReScope;
import com.minez.iamservice.resourcemanagement.resources.domain.Resource;
import lombok.Builder;

import java.util.List;
import java.util.UUID;

@Builder
public record ReResource(
        Long resourceId,
        UUID parentUuid,
        UUID resourceUuid,
        String resourceCode,
        String resourceName,
        String resourceType,
        String description,
        Boolean isEnabled,
        List<ReScope> scopes
) {
    public static ReResource apply(Resource resource, List<ReScope> scopes) {
        return ReResource.builder()
                .resourceId(resource.resourceId())
                .parentUuid(resource.parentUuid())
                .resourceUuid(resource.resourceUuid())
                .resourceCode(resource.resourceCode())
                .resourceName(resource.resourceName())
                .resourceType(resource.resourceType())
                .description(resource.description())
                .isEnabled(resource.isEnabled())
                .scopes(scopes)
                .build();
    }
}

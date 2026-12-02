package com.minez.iamservice.resourcemanagement.references.resourcescopes.service.query;

import com.minez.corestarter.template.Query;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.resourcemanagement.references.resourcescopes.domain.ReResource;
import com.minez.iamservice.resourcemanagement.references.resourcescopes.domain.argument.ReScopeSearchInResource;
import com.minez.iamservice.resourcemanagement.references.scopes.domain.ReScope;
import com.minez.iamservice.resourcemanagement.references.scopes.service.query.ReScopeSearchPageUseCase;
import com.minez.iamservice.resourcemanagement.resources.domain.Resource;
import com.minez.iamservice.resourcemanagement.resources.domain.argument.ResourceUuid;
import com.minez.iamservice.resourcemanagement.resources.service.query.ResourceSearchDetailUseCase;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ReScopeSearchInResourceUseCase extends Query<ReScopeSearchInResource, ReResource> {
    ResourceSearchDetailUseCase resourceSearchDetailUseCase;
    ReScopeSearchPageUseCase scopeSearchPageUseCase;

    @Override
    public Result<ReResource> handle(ReScopeSearchInResource query) {
        UUID resourceUuid = query.resourceUuid();
        Resource resource = getResource(resourceUuid);
        List<ReScope> scopes = getScopes(query);
        ReResource apply = ReResource.apply(resource, scopes);
        return Result.value(apply);
    }

    private Resource getResource(UUID resourceUuid) {
        ResourceUuid query = new ResourceUuid(resourceUuid);
        Result<Resource> find = resourceSearchDetailUseCase.handle(query);
        return find.data();
    }

    private List<ReScope> getScopes(ReScopeSearchInResource query) {
        Result<Page<ReScope>> page = scopeSearchPageUseCase.handle(query);
        return page.data().getContent();
    }
}

package com.minez.iamservice.resourcemanagement.references.resourcescopes.service.query;

import com.minez.corestarter.template.Query;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.resourcemanagement.references.resourcescopes.domain.ReExistResource;
import com.minez.iamservice.resourcemanagement.references.resourcescopes.domain.argument.ReResourceUuid;
import com.minez.iamservice.resourcemanagement.references.resourcescopes.repository.ReResourceScopeRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ReResourceExistWithScopeCase extends Query<ReResourceUuid, ReExistResource> {
    ReResourceScopeRepository resourceScopes;

    @Override
    public Result<ReExistResource> handle(ReResourceUuid query) {
        UUID resourceUuid = query.resourceUuid();
        Boolean exist = resourceScopes.existsByResourceUuid(resourceUuid);
        return Result.value(new ReExistResource(exist));
    }
}

package com.minez.iamservice.scopemanagement.references.resourcescopes.service.query;

import com.minez.corestarter.template.Query;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.scopemanagement.references.resourcescopes.domain.ScExistScope;
import com.minez.iamservice.scopemanagement.references.resourcescopes.domain.argument.ScScopeUuid;
import com.minez.iamservice.scopemanagement.references.resourcescopes.repository.ScResourceScopeRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ScScopeExistWithResourceUseCase extends Query<ScScopeUuid, ScExistScope> {
    ScResourceScopeRepository resourceScopes;

    @Override
    public Result<ScExistScope> handle(ScScopeUuid query) {
        UUID scopeUuid = query.scopeUuid();
        Boolean exist = resourceScopes.existsByScopeUuid(scopeUuid);
        return Result.value(new ScExistScope(exist));
    }
}

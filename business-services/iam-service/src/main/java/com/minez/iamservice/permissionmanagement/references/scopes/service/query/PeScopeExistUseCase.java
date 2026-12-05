package com.minez.iamservice.permissionmanagement.references.scopes.service.query;

import com.minez.corestarter.template.Query;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.permissionmanagement.references.scopes.domain.PeExistScope;
import com.minez.iamservice.permissionmanagement.references.scopes.domain.argument.PeScopeUuid;
import com.minez.iamservice.permissionmanagement.references.scopes.repository.PeScopeRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class PeScopeExistUseCase extends Query<PeScopeUuid, PeExistScope> {
    PeScopeRepository scopes;

    @Override
    public Result<PeExistScope> handle(PeScopeUuid query) {
        UUID scopeUuid = query.scopeUuid();
        Boolean exist = scopes.existsByScopeUuidAndIsEnabledTrue(scopeUuid);
        return Result.value(new PeExistScope(exist));
    }
}

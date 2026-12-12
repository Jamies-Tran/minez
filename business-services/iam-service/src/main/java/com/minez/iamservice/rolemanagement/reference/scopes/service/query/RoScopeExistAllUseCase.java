package com.minez.iamservice.rolemanagement.reference.scopes.service.query;

import com.minez.corestarter.template.Query;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.rolemanagement.reference.scopes.domain.RoExistAllScope;
import com.minez.iamservice.rolemanagement.reference.scopes.domain.argument.RoScopeUuidList;
import com.minez.iamservice.rolemanagement.reference.scopes.repository.RoScopeRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class RoScopeExistAllUseCase extends Query<RoScopeUuidList, RoExistAllScope> {
    RoScopeRepository roleScopes;

    @Override
    public Result<RoExistAllScope> handle(RoScopeUuidList query) {
        List<UUID> scopeUuids = query.scopeUuids();
        Boolean existAll = roleScopes.existsAllScopeByScopeUuidIn(scopeUuids);
        return Result.value(new RoExistAllScope(existAll));
    }
}

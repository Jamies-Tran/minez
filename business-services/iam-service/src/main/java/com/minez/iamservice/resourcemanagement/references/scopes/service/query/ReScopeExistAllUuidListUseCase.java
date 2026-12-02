package com.minez.iamservice.resourcemanagement.references.scopes.service.query;

import com.minez.corestarter.template.Query;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.resourcemanagement.references.scopes.domain.ReScopeExistAllByList;
import com.minez.iamservice.resourcemanagement.references.scopes.domain.argument.ReScopeUuidList;
import com.minez.iamservice.resourcemanagement.references.scopes.repository.ReScopeRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ReScopeExistAllUuidListUseCase extends Query<ReScopeUuidList, ReScopeExistAllByList> {
    ReScopeRepository scopes;

    @Override
    public Result<ReScopeExistAllByList> handle(ReScopeUuidList query) {
        List<UUID> scopeUuids = query.scopeUuids();
        Boolean existAll = scopes.existAllByScopeUuidInAndIsEnabledTrue(scopeUuids);
        return Result.value(new ReScopeExistAllByList(existAll));
    }
}

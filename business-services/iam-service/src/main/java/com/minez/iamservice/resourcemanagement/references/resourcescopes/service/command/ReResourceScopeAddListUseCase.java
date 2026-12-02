package com.minez.iamservice.resourcemanagement.references.resourcescopes.service.command;

import com.minez.corestarter.template.Command;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.resourcemanagement.references.resourcescopes.domain.ReResourceScope;
import com.minez.iamservice.resourcemanagement.references.resourcescopes.domain.argument.ReResourceAddScopeList;
import com.minez.iamservice.resourcemanagement.references.resourcescopes.domain.error.ReResourceScopeException;
import com.minez.iamservice.resourcemanagement.references.resourcescopes.repository.ReResourceScopeRepository;
import com.minez.iamservice.resourcemanagement.references.scopes.domain.ReScopeExistAllByList;
import com.minez.iamservice.resourcemanagement.references.scopes.domain.argument.ReScopeUuidList;
import com.minez.iamservice.resourcemanagement.references.scopes.service.query.ReScopeExistAllUuidListUseCase;
import com.minez.iamservice.resourcemanagement.resources.domain.ResourceExistByUuid;
import com.minez.iamservice.resourcemanagement.resources.domain.argument.ResourceUuid;
import com.minez.iamservice.resourcemanagement.resources.service.query.ResourceExistByUuidUseCase;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ReResourceScopeAddListUseCase extends Command<ReResourceAddScopeList, Void> {
    ReResourceScopeRepository resourceScopes;
    ResourceExistByUuidUseCase resourceExistByUuidUseCase;
    ReScopeExistAllUuidListUseCase scopeExistAllUuidListUseCase;

    @Override
    public Result<Void> handle(ReResourceAddScopeList command) {
        validateCommand(command);
        List<ReResourceScope> createList = command.createList();
        resourceScopes.saveAll(createList);
        return null;
    }

    private void validateCommand(ReResourceAddScopeList command) {
        UUID resourceUuid = command.resourceUuid();
        Boolean existResourceUuid = existResourceUuid(resourceUuid);
        if (!existResourceUuid) {
            throw ReResourceScopeException.exception(ReResourceScopeException.ExceptionType.RESOURCE_NOT_FOUND);
        }
        List<UUID> scopeUuids = command.scopeUuids();
        Boolean existAllScopeUuid = existAllScopeUuidList(scopeUuids);
        if(!existAllScopeUuid) {
            throw ReResourceScopeException.exception(ReResourceScopeException.ExceptionType.SCOPE_NOT_FOUND);
        }
        Boolean dup = resourceScopes.existsByResourceUuidAndScopeUuidIn(resourceUuid, scopeUuids);
        if(dup) {
            throw  ReResourceScopeException.exception(ReResourceScopeException.ExceptionType.DUPLICATE);
        }
    }

    private Boolean existResourceUuid(UUID resourceUuid) {
        ResourceUuid query = new ResourceUuid(resourceUuid);
        Result<ResourceExistByUuid> result = resourceExistByUuidUseCase.handle(query);
        ResourceExistByUuid data = result.data();
        return data.exist();
    }

    private Boolean existAllScopeUuidList(List<UUID> scopeUuids) {
        ReScopeUuidList query = new ReScopeUuidList(scopeUuids);
        Result<ReScopeExistAllByList> result = scopeExistAllUuidListUseCase.handle(query);
        ReScopeExistAllByList data = result.data();
        return data.exist();
    }
}

package com.minez.iamservice.resourcemanagement.references.resourcescopes.service.command;

import com.minez.corestarter.template.Command;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.resourcemanagement.references.resourcescopes.domain.argument.ReScopeDeleteInResource;
import com.minez.iamservice.resourcemanagement.references.resourcescopes.repository.ReResourceScopeRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ReScopeDeleteInResourceUseCase extends Command<ReScopeDeleteInResource, Void> {
    ReResourceScopeRepository resourceScopes;

    @Override
    public Result<Void> handle(ReScopeDeleteInResource command) {
        UUID resourceUuid = command.resourceUuid();
        List<UUID> scopeUuids = command.scopeUuids();
        resourceScopes.deleteAllByResourceUuidAndScopeUuidIn(resourceUuid, scopeUuids);
        return null;
    }
}

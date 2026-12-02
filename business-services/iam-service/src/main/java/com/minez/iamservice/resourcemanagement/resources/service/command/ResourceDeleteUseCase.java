package com.minez.iamservice.resourcemanagement.resources.service.command;

import com.minez.corestarter.template.Command;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.resourcemanagement.references.resourcescopes.domain.ReExistResource;
import com.minez.iamservice.resourcemanagement.references.resourcescopes.domain.argument.ReResourceUuid;
import com.minez.iamservice.resourcemanagement.references.resourcescopes.service.query.ReResourceInUseUseCase;
import com.minez.iamservice.resourcemanagement.resources.domain.argument.ResourceUuid;
import com.minez.iamservice.resourcemanagement.resources.domain.error.ResourceException;
import com.minez.iamservice.resourcemanagement.resources.repository.ResourceRepository;
import com.minez.iamservice.scopemanagement.scopes.domain.error.ScopeException;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ResourceDeleteUseCase extends Command<ResourceUuid, Void> {
    ResourceRepository resources;
    ReResourceInUseUseCase resourceInUseUseCase;

    @Override
    public Result<Void> handle(ResourceUuid command) {
        validateCommand(command);
        UUID resourceUuid = command.resourceUuid();
        resources.deleteByResourceUuid(resourceUuid);
        return null;
    }

    private void validateCommand(ResourceUuid command) {
        UUID resourceUuid = command.resourceUuid();
        Boolean exist = resources.existsResourceUuid(resourceUuid);
        if(!exist) {
            throw ResourceException.exception(ResourceException.ExceptionType.NOT_FOUND);
        }
        Boolean inUse = resourceInUse(resourceUuid);
        Boolean hasChild = resources.existsChild(resourceUuid);
        if(inUse || hasChild) {
            throw ResourceException.exception(ResourceException.ExceptionType.IN_USE);
        }
    }

    private Boolean resourceInUse(UUID resourceUuid) {
        ReResourceUuid query =  new ReResourceUuid(resourceUuid);
        Result<ReExistResource> check = resourceInUseUseCase.handle(query);
        return check.data().exist();
    }
}

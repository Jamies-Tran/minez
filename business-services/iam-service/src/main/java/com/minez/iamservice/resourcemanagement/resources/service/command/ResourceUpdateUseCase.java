package com.minez.iamservice.resourcemanagement.resources.service.command;

import com.minez.corestarter.template.Command;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.resourcemanagement.resources.domain.Resource;
import com.minez.iamservice.resourcemanagement.resources.domain.argument.ResourceUpdate;
import com.minez.iamservice.resourcemanagement.resources.domain.error.ResourceException;
import com.minez.iamservice.resourcemanagement.resources.repository.ResourceRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ResourceUpdateUseCase extends Command<ResourceUpdate, Resource> {
    ResourceRepository resources;

    @Override
    public Result<Resource> handle(ResourceUpdate command) {
        validateCommand(command);
        UUID resourceUuid = command.resourceUuid();
        Resource newResource = Resource.applyCommand(command);
        Resource updated = update(resourceUuid, newResource);
        return Result.value(updated);
    }

    private void validateCommand(ResourceUpdate command) {
        String resourceType = command.resourceType();
        validateResourceType(resourceType);
        UUID resourceUuid = command.resourceUuid();
        String resourceCode = command.resourceCode();
        validateExistResourceCode(resourceUuid, resourceCode);
    }

    private Resource update(UUID resourceUuid, Resource newResource) {
        return resources.update(resourceUuid, newResource)
                .orElseThrow(() -> ResourceException.exception(ResourceException.ExceptionType.NOT_FOUND));
    }

    private void validateResourceType(String resourceType) {
        boolean valid = Stream.of(Resource.ResourceType.values())
                .anyMatch(type -> Objects.equals(type.name().toLowerCase(), resourceType.toLowerCase()));
        if(!valid) {
            throw ResourceException.exception(ResourceException.ExceptionType.INVALID_TYPE);
        }
    }

    private void validateExistResourceCode(UUID resourceUuid, String newCode) {
        Optional<Resource> find = resources.findByResourceUuid(resourceUuid);
        if(find.isPresent()) {
            Resource resource = find.get();
            String oldCode = resource.resourceCode();
            if(!Objects.equals(oldCode, newCode)) {
                Boolean dup = resources.existsResourceCode(newCode);
                if(dup) {
                    throw ResourceException.exception(ResourceException.ExceptionType.DUPLICATED);
                }
            }
        }
    }
}

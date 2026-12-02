package com.minez.iamservice.resourcemanagement.resources.service.query;

import com.minez.corestarter.template.Query;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.resourcemanagement.resources.domain.ResourceExistByUuid;
import com.minez.iamservice.resourcemanagement.resources.domain.argument.ResourceUuid;
import com.minez.iamservice.resourcemanagement.resources.repository.ResourceRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ResourceExistByUuidUseCase extends Query<ResourceUuid, ResourceExistByUuid> {
    ResourceRepository resources;

    @Override
    public Result<ResourceExistByUuid> handle(ResourceUuid query) {
        UUID resourceUuid = query.resourceUuid();
        Boolean exist = resources.existsResourceUuidAndIsEnabledTrue(resourceUuid);
        return Result.value(new ResourceExistByUuid(exist));
    }
}

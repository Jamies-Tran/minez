package com.minez.iamservice.applicationmanagement.references.roles.service.query;

import com.minez.corestarter.template.Query;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.applicationmanagement.references.roles.domain.ApRole;
import com.minez.iamservice.applicationmanagement.references.roles.domain.argument.ApApplicationUuid;
import com.minez.iamservice.applicationmanagement.references.roles.repository.ApRoleRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ApRoleInApplicationUseCase extends Query<ApApplicationUuid, List<ApRole>> {
    ApRoleRepository roles;

    @Override
    public Result<List<ApRole>> handle(ApApplicationUuid query) {
        UUID applicationUuid = query.applicationUuid();
        List<ApRole> find = roles.findAllByApplicationUuid(applicationUuid);
        return Result.list(find);
    }
}

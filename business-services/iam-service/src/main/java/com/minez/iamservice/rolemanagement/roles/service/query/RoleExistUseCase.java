package com.minez.iamservice.rolemanagement.roles.service.query;

import com.minez.corestarter.template.Query;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.rolemanagement.roles.domain.RoleExistByUuid;
import com.minez.iamservice.rolemanagement.roles.domain.argument.RoleUuid;
import com.minez.iamservice.rolemanagement.roles.repository.RoleRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class RoleExistUseCase extends Query<RoleUuid, RoleExistByUuid> {
    RoleRepository roles;

    @Override
    public Result<RoleExistByUuid> handle(RoleUuid query) {
        UUID roleUuid = query.roleUuid();
        Boolean exist = roles.existsByRoleUuidAndIsEnabledTrue(roleUuid);
        return Result.value(new RoleExistByUuid(exist));
    }
}

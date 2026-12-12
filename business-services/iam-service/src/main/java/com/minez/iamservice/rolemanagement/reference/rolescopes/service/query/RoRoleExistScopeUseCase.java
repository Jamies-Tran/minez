package com.minez.iamservice.rolemanagement.reference.rolescopes.service.query;

import com.minez.corestarter.template.Query;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.rolemanagement.reference.rolescopes.domain.RoRoleExistScope;
import com.minez.iamservice.rolemanagement.reference.rolescopes.repository.RoRoleScopeRepository;
import com.minez.iamservice.rolemanagement.roles.domain.argument.RoleUuid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class RoRoleExistScopeUseCase extends Query<RoleUuid, RoRoleExistScope> {
    RoRoleScopeRepository roleScopes;

    @Override
    public Result<RoRoleExistScope> handle(RoleUuid query) {
        UUID roleUuid = query.roleUuid();
        Boolean exist = roleScopes.existsByRoleUuid(roleUuid);
        return Result.value(new RoRoleExistScope(exist));
    }
}

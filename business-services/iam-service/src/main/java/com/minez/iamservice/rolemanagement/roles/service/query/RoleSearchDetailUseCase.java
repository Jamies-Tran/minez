package com.minez.iamservice.rolemanagement.roles.service.query;

import com.minez.corestarter.template.Query;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.rolemanagement.roles.domain.Role;
import com.minez.iamservice.rolemanagement.roles.domain.argument.RoleUuid;
import com.minez.iamservice.rolemanagement.roles.domain.error.RoleException;
import com.minez.iamservice.rolemanagement.roles.repository.RoleRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class RoleSearchDetailUseCase extends Query<RoleUuid, Role> {
    RoleRepository roles;

    @Override
    public Result<Role> handle(RoleUuid query) {
        UUID roleUuid = query.roleUuid();
        Role role = getRole(roleUuid);
        return Result.value(role);
    }

    private Role getRole(UUID roleUuid) {
        return roles.findByRoleUuid(roleUuid)
                .orElseThrow(() -> RoleException.exception(RoleException.ExceptionType.NOT_FOUND));
    }
}

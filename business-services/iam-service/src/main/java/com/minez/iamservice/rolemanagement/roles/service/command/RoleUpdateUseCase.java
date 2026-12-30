package com.minez.iamservice.rolemanagement.roles.service.command;

import com.minez.corestarter.template.Command;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.rolemanagement.roles.domain.Role;
import com.minez.iamservice.rolemanagement.roles.domain.argument.RoleUpdate;
import com.minez.iamservice.rolemanagement.roles.domain.error.RoleException;
import com.minez.iamservice.rolemanagement.roles.repository.RoleRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class RoleUpdateUseCase extends Command<RoleUpdate, Role> {
    RoleRepository roles;

    @Override
    public Result<Role> handle(RoleUpdate command) {
        validateCommand(command);
        UUID roleUuid = command.roleUuid();
        Role role = Role.applyCommand(command);
        Role updated = update(roleUuid, role);
        return Result.value(updated);
    }

    private void validateCommand(RoleUpdate command) {
        UUID roleUUid = command.roleUuid();
        UUID applicationUuid = command.applicationUuid();
        String newCode = command.roleCode();
        Boolean dup = roles.existsByRoleCodeAndApplicationUuidAndRoleUuidNot(newCode, applicationUuid, roleUUid);
        if (dup) {
            throw RoleException.exception(RoleException.ExceptionType.DUPLICATED);
        }
    }

    private Role update(UUID roleUuid, Role role) {
        return roles.update(roleUuid, role)
                .orElseThrow(() -> RoleException.exception(RoleException.ExceptionType.NOT_FOUND));
    }
}

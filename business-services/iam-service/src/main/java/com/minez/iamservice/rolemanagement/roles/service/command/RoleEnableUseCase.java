package com.minez.iamservice.rolemanagement.roles.service.command;

import com.minez.corestarter.template.Command;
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
public class RoleEnableUseCase extends Command<RoleUuid, Role> {
    RoleRepository roles;

    @Override
    public Result<Role> handle(RoleUuid command) {
        UUID roleUuid = command.roleUuid();
        Role enabled = enable(roleUuid);
        return Result.value(enabled);
    }

    public Role enable(UUID roleUuid) {
        return roles.enable(roleUuid)
                .orElseThrow(() -> RoleException.exception(RoleException.ExceptionType.NOT_FOUND));
    }
}

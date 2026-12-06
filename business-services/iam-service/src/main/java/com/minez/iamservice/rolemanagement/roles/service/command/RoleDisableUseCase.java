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
public class RoleDisableUseCase extends Command<RoleUuid, Role> {
    RoleRepository roles;

    @Override
    public Result<Role> handle(RoleUuid command) {
        UUID roleUuid = command.roleUuid();
        Role disabled = disable(roleUuid);
        return Result.value(disabled);
    }

    public Role disable(UUID roleUuid) {
        return roles.disable(roleUuid)
                .orElseThrow(() -> RoleException.exception(RoleException.ExceptionType.NOT_FOUND));
    }
}

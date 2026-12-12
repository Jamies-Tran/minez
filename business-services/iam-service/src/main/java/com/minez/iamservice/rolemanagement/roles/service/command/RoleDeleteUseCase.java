package com.minez.iamservice.rolemanagement.roles.service.command;

import com.minez.corestarter.template.Command;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.rolemanagement.reference.rolescopes.domain.RoRoleExistScope;
import com.minez.iamservice.rolemanagement.reference.rolescopes.service.query.RoRoleExistScopeUseCase;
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
public class RoleDeleteUseCase extends Command<RoleUuid, Void> {
    RoleRepository roles;
    RoRoleExistScopeUseCase roleExistScopeUseCase;

    @Override
    public Result<Void> handle(RoleUuid command) {
        validateCommand(command);
        UUID roleUuid = command.roleUuid();
        roles.delete(roleUuid);
        return null;
    }

    private void validateCommand(RoleUuid command) {
        UUID roleUuid = command.roleUuid();
        Boolean exist = roles.existsByRoleUuid(roleUuid);
        if (!exist) {
            throw RoleException.exception(RoleException.ExceptionType.NOT_FOUND);
        }
        Boolean inUse = inUse(roleUuid);
        if (inUse) {
            throw RoleException.exception(RoleException.ExceptionType.IN_USE);
        }
    }

    private Boolean inUse(UUID roleUuid) {
        Boolean checkScope = roleExistScope(roleUuid);
        return checkScope;
    }

    private Boolean roleExistScope(UUID roleUuid) {
        RoleUuid query = new RoleUuid(roleUuid);
        Result<RoRoleExistScope> check = roleExistScopeUseCase.handle(query);
        return check.data().exist();
    }
}

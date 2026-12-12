package com.minez.iamservice.rolemanagement.reference.rolescopes.service.command;

import com.minez.corestarter.template.Command;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.rolemanagement.reference.rolescopes.domain.RoRoleScope;
import com.minez.iamservice.rolemanagement.reference.rolescopes.domain.argument.RoRoleAddScopeList;
import com.minez.iamservice.rolemanagement.reference.rolescopes.domain.error.RoRoleScopeException;
import com.minez.iamservice.rolemanagement.reference.rolescopes.repository.RoRoleScopeRepository;
import com.minez.iamservice.rolemanagement.reference.scopes.domain.RoExistAllScope;
import com.minez.iamservice.rolemanagement.reference.scopes.domain.argument.RoScopeUuidList;
import com.minez.iamservice.rolemanagement.reference.scopes.repository.RoScopeRepository;
import com.minez.iamservice.rolemanagement.reference.scopes.service.query.RoScopeExistAllUseCase;
import com.minez.iamservice.rolemanagement.roles.domain.RoleExistByUuid;
import com.minez.iamservice.rolemanagement.roles.domain.argument.RoleUuid;
import com.minez.iamservice.rolemanagement.roles.service.query.RoleExistUseCase;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class RoRoleScopeAddListUseCase extends Command<RoRoleAddScopeList, Void> {
    RoRoleScopeRepository roleScopes;
    RoScopeExistAllUseCase scopeExistAllUseCase;
    RoleExistUseCase roleExistUseCase;

    @Override
    public Result<Void> handle(RoRoleAddScopeList command) {
        validateCommand(command);
        List<RoRoleScope> createList = command.createList();
        roleScopes.saveAll(createList);
        return null;
    }

    private void validateCommand(RoRoleAddScopeList command) {
        UUID roleUuid = command.roleUuid();
        Boolean checkRoleUuid = checkRoleUuid(roleUuid);
        if(!checkRoleUuid) {
            throw RoRoleScopeException.exception(RoRoleScopeException.ExceptionType.ROLE_NOT_FOUND);
        }
        List<UUID> scopeUuids = command.scopeUuids();
        Boolean checkScopeUuids = checkScopeUuids(scopeUuids);
        if(!checkScopeUuids) {
            throw RoRoleScopeException.exception(RoRoleScopeException.ExceptionType.SCOPE_NOT_FOUND);
        }
    }

    private Boolean checkRoleUuid(UUID roleUuid) {
        RoleUuid query = new RoleUuid(roleUuid);
        Result<RoleExistByUuid> check = roleExistUseCase.handle(query);
        return check.data().exist();
    }

    private Boolean checkScopeUuids(List<UUID> scopeUuids) {
        RoScopeUuidList query = new RoScopeUuidList(scopeUuids);
        Result<RoExistAllScope> check =  scopeExistAllUseCase.handle(query);
        return check.data().exist();
    }
}

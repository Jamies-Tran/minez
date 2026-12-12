package com.minez.iamservice.rolemanagement.reference.rolescopes.service.command;

import com.minez.corestarter.template.Command;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.rolemanagement.reference.rolescopes.domain.argument.RoRoleScopeDelete;
import com.minez.iamservice.rolemanagement.reference.rolescopes.repository.RoRoleScopeRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class RoScopeDeleteInRoleUseCase extends Command<RoRoleScopeDelete, Void> {
    RoRoleScopeRepository roleScopes;

    @Override
    public Result<Void> handle(RoRoleScopeDelete command) {
        UUID roleUuid = command.roleUuid();
        List<UUID> scopeUuids = command.scopeUuids();
        roleScopes.deleteAll(roleUuid, scopeUuids);
        return null;
    }
}

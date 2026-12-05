package com.minez.iamservice.permissionmanagement.permissions.service.command;

import com.minez.corestarter.template.Command;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.permissionmanagement.permissions.domain.Permission;
import com.minez.iamservice.permissionmanagement.permissions.domain.argument.PermissionCreate;
import com.minez.iamservice.permissionmanagement.permissions.domain.error.PermissionException;
import com.minez.iamservice.permissionmanagement.permissions.repository.PermissionRepository;
import com.minez.iamservice.permissionmanagement.references.scopes.domain.PeExistScope;
import com.minez.iamservice.permissionmanagement.references.scopes.domain.argument.PeScopeUuid;
import com.minez.iamservice.permissionmanagement.references.scopes.service.query.PeScopeExistUseCase;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class PermissionCreateUseCase extends Command<PermissionCreate, Permission> {
    PermissionRepository permissions;
    PeScopeExistUseCase scopeExistUseCase;

    @Override
    public Result<Permission> handle(PermissionCreate command) {
        validateCommand(command);
        Permission permission = Permission.applyCommand(command);
        Permission saved = permissions.save(permission);
        return Result.value(saved);
    }

    private void validateCommand(PermissionCreate command) {
        UUID scopeUuid = command.scopeUuid();
        Boolean existScope = existScope(scopeUuid);
        if (!existScope) {
            throw PermissionException.exception(PermissionException.ExceptionType.SCOPE_NOT_VALID);
        }
        String permissionCode = command.permissionCode();
        Boolean dup = permissions.existByPermissionCode(permissionCode);
        if (dup) {
            throw PermissionException.exception(PermissionException.ExceptionType.DUPLICATED);
        }
    }

    private Boolean existScope(UUID scopeUuid) {
        PeScopeUuid query = new PeScopeUuid(scopeUuid);
        Result<PeExistScope> check = scopeExistUseCase.handle(query);
        return check.data().exist();
    }
}

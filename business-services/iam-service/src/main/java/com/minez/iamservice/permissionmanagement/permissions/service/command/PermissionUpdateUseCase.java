package com.minez.iamservice.permissionmanagement.permissions.service.command;

import com.minez.corestarter.template.Command;
import com.minez.corestarter.template.Query;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.permissionmanagement.permissions.domain.Permission;
import com.minez.iamservice.permissionmanagement.permissions.domain.argument.PermissionUpdate;
import com.minez.iamservice.permissionmanagement.permissions.domain.error.PermissionException;
import com.minez.iamservice.permissionmanagement.permissions.repository.PermissionRepository;
import com.minez.iamservice.permissionmanagement.references.scopes.domain.PeExistScope;
import com.minez.iamservice.permissionmanagement.references.scopes.domain.argument.PeScopeUuid;
import com.minez.iamservice.permissionmanagement.references.scopes.service.query.PeScopeExistUseCase;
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
public class PermissionUpdateUseCase extends Command<PermissionUpdate, Permission> {
    PermissionRepository permissions;
    PeScopeExistUseCase scopeExistUseCase;

    @Override
    public Result<Permission> handle(PermissionUpdate command) {
        validateCommand(command);
        UUID permissionUuid = command.permissionUuid();
        Permission permission = Permission.applyCommand(command);
        Permission updated = update(permissionUuid, permission);
        return Result.value(updated);
    }

    private void validateCommand(PermissionUpdate command) {
        UUID scopeUuid = command.scopeUuid();
        validateScopeUuid(scopeUuid);
        String permissionCode = command.permissionCode();
        UUID permissionUuid = command.permissionUuid();
        validatePermissionCode(permissionUuid, permissionCode);
    }

    private void validateScopeUuid(UUID scopeUuid) {
        PeScopeUuid query = new PeScopeUuid(scopeUuid);
        Result<PeExistScope> check = scopeExistUseCase.handle(query);
        Boolean exist = check.data().exist();
        if(!exist) {
            throw PermissionException.exception(PermissionException.ExceptionType.NOT_FOUND);
        }
    }

    private void validatePermissionCode(UUID permissionUuid, String newCode) {
        Optional<Permission> find = permissions.findByPermissionUuid(permissionUuid);
        if(find.isPresent()) {
            Permission exist = find.get();
            String oldCode = exist.permissionCode();
            if(!Objects.equals(oldCode, newCode)) {
                Boolean dup = permissions.existByPermissionCode(newCode);
                if(dup) {
                    throw PermissionException.exception(PermissionException.ExceptionType.DUPLICATED);
                }
            }
        }
    }

    private Permission update(UUID permissionUuid, Permission permission) {
        return permissions.update(permissionUuid, permission)
                .orElseThrow(() -> PermissionException.exception(PermissionException.ExceptionType.NOT_FOUND));
    }
}

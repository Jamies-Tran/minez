package com.minez.iamservice.permissionmanagement.permissions.service.command;

import com.minez.corestarter.template.Command;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.permissionmanagement.permissions.domain.Permission;
import com.minez.iamservice.permissionmanagement.permissions.domain.argument.PermissionUuid;
import com.minez.iamservice.permissionmanagement.permissions.domain.error.PermissionException;
import com.minez.iamservice.permissionmanagement.permissions.repository.PermissionRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class PermissionEnableUseCase extends Command<PermissionUuid, Permission> {
    PermissionRepository permissions;

    @Override
    public Result<Permission> handle(PermissionUuid command) {
        UUID permissionUuid = command.permissionUuid();
        Permission enable = enable(permissionUuid);
        return Result.value(enable);
    }

    private Permission enable(UUID permissionUuid) {
        return permissions.enable(permissionUuid)
                .orElseThrow(() -> PermissionException.exception(PermissionException.ExceptionType.NOT_FOUND));
    }
}

package com.minez.iamservice.permissionmanagement.permissions.service.query;

import com.minez.corestarter.template.Query;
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
public class PermissionSearchDetailUseCase extends Query<PermissionUuid, Permission> {
    PermissionRepository permissions;

    @Override
    public Result<Permission> handle(PermissionUuid query) {
        UUID permissionUuid = query.permissionUuid();
        Permission permission = getPermission(permissionUuid);
        return Result.value(permission);
    }

    private Permission getPermission(UUID permissionUuid) {
        return permissions.findByPermissionUuid(permissionUuid)
                .orElseThrow(() -> PermissionException.exception(PermissionException.ExceptionType.NOT_FOUND));
    }
}

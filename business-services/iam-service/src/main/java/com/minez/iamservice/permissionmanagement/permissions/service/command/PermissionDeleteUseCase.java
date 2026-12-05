package com.minez.iamservice.permissionmanagement.permissions.service.command;

import com.minez.corestarter.template.Command;
import com.minez.corestarter.template.Result;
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
public class PermissionDeleteUseCase extends Command<PermissionUuid, Void> {
    PermissionRepository permissions;

    @Override
    public Result<Void> handle(PermissionUuid command) {
        validateCommand(command);
        UUID permissionUuid = command.permissionUuid();
        permissions.delete(permissionUuid);
        return null;
    }

    private void validateCommand(PermissionUuid command) {
        UUID permissionUuid = command.permissionUuid();
        Boolean exist = permissions.existByPermissionUuid(permissionUuid);
        if(!exist) {
            throw PermissionException.exception(PermissionException.ExceptionType.NOT_FOUND);
        }
    }
}

package com.minez.iamservice.applicationmanagement.applications.service.command;

import com.minez.corestarter.template.ApplicationErrorCode;
import com.minez.corestarter.template.Command;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.applicationmanagement.applications.domain.argument.ApplicationUuid;
import com.minez.iamservice.applicationmanagement.applications.domain.error.ApplicationsException;
import com.minez.iamservice.applicationmanagement.applications.repository.ApplicationRepository;
import com.minez.iamservice.applicationmanagement.references.roles.domain.ApRole;
import com.minez.iamservice.applicationmanagement.references.roles.domain.ApRoleExist;
import com.minez.iamservice.applicationmanagement.references.roles.domain.argument.ApApplicationUuid;
import com.minez.iamservice.applicationmanagement.references.roles.service.query.ApRoleInApplicationUseCase;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ApplicationDeleteUseCase extends Command<ApplicationUuid, Void> {
    ApplicationRepository applications;
    ApRoleInApplicationUseCase roleInApplicationUseCase;

    @Override
    public Result<Void> handle(ApplicationUuid command) {
        validateCommand(command);
        UUID applicationUuid = command.applicationUuid();
        applications.delete(applicationUuid);
        Void noReturn = null;
        return Result.value(noReturn);
    }

    private void validateCommand(ApplicationUuid command) {
        UUID applicationUuid = command.applicationUuid();
        Boolean exist = applications.existsByApplicationUuid(applicationUuid);
        if (!exist) {
            throw ApplicationsException.exception(ApplicationsException.ExceptionType.APPLICATION_NOT_FOUND);
        }
        inUse(applicationUuid);
    }

    private void inUse(UUID applicationUuid) {
        ApApplicationUuid query = new ApApplicationUuid(applicationUuid);
        Result<List<ApRole>> find = roleInApplicationUseCase.handle(query);
        List<ApRole> roles = find.data();
        if(!CollectionUtils.isEmpty(roles)){
            List<String> roleUuidString = roles.stream()
                    .map(role -> role.roleUuid().toString())
                    .toList();
            String roleJoin = String.join(";", roleUuidString);
            String code = "APPLICATION_IN_USE";
            String message = "Application still contain roles: %s".formatted(roleJoin);
            throw ApplicationsException.exception(ApplicationsException.ExceptionType.APPLICATION_IN_USE, new ApplicationErrorCode() {
                @Override
                public String getCode() {
                    return code;
                }

                @Override
                public String getMessage() {
                    return message;
                }
            });
        }
    }


}

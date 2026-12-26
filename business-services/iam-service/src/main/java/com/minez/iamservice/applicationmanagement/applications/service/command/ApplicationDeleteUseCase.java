package com.minez.iamservice.applicationmanagement.applications.service.command;

import com.minez.corestarter.template.Command;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.applicationmanagement.applications.domain.argument.ApplicationUuid;
import com.minez.iamservice.applicationmanagement.applications.domain.error.ApplicationsException;
import com.minez.iamservice.applicationmanagement.applications.repository.ApplicationRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ApplicationDeleteUseCase extends Command<ApplicationUuid, Void> {
    ApplicationRepository applications;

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
    }
}

package com.minez.iamservice.applicationmanagement.applications.service.command;

import com.minez.corestarter.template.Command;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.applicationmanagement.applications.domain.Application;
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
public class ApplicationEnableUseCase extends Command<ApplicationUuid, Application> {
    ApplicationRepository applications;

    @Override
    public Result<Application> handle(ApplicationUuid command) {
        UUID applicationUuid = command.applicationUuid();
        Application enable = enable(applicationUuid);
        return Result.value(enable);
    }

    private Application enable(UUID applicationUuid) {
        return applications.enable(applicationUuid)
                .orElseThrow(() -> ApplicationsException.exception(ApplicationsException.ExceptionType.APPLICATION_NOT_FOUND));
    }
}

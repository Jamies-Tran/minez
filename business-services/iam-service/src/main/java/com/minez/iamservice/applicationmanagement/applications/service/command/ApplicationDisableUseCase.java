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
public class ApplicationDisableUseCase extends Command<ApplicationUuid, Application> {
    ApplicationRepository applications;

    @Override
    public Result<Application> handle(ApplicationUuid command) {
        UUID applicationUuid = command.applicationUuid();
        Application disabled = disable(applicationUuid);
        return Result.value(disabled);
    }

    private Application disable(UUID applicationUuid) {
        return applications.disable(applicationUuid)
                .orElseThrow(() -> ApplicationsException.exception(ApplicationsException.ExceptionType.APPLICATION_NOT_FOUND));
    }
}

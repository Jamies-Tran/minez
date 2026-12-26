package com.minez.iamservice.applicationmanagement.applications.service.command;

import com.minez.corestarter.template.Command;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.applicationmanagement.applications.domain.Application;
import com.minez.iamservice.applicationmanagement.applications.domain.argument.ApplicationUpdate;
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
public class ApplicationUpdateUseCase extends Command<ApplicationUpdate, Application> {
    ApplicationRepository applications;

    @Override
    public Result<Application> handle(ApplicationUpdate command) {
        validateCommand(command);
        UUID applicationUuid = command.applicationUuid();
        Application application = Application.applyCommand(command);
        Application update = update(applicationUuid, application);
        return Result.value(update);
    }

    private void validateCommand(ApplicationUpdate command) {
        UUID applicationUuid = command.applicationUuid();
        String applicationName = command.applicationName();
        Boolean dupApplicationName = applications.existsByApplicationNameAndApplicationUuidNot(applicationName, applicationUuid);
        if (dupApplicationName) {
            throw ApplicationsException.exception(ApplicationsException.ExceptionType.APPLICATION_NAME_DUPLICATED);
        }
        String baseUrl = command.baseUrl();
        Boolean dupBaseUrl = applications.existsByBaseUrlAndApplicationUuidNot(baseUrl, applicationUuid);
        if (dupBaseUrl) {
            throw ApplicationsException.exception(ApplicationsException.ExceptionType.BASEURL_DUPLICATED);
        }
    }

    private Application update(UUID applicationUuid, Application application) {
        return applications.update(applicationUuid, application)
                .orElseThrow(() -> ApplicationsException.exception(ApplicationsException.ExceptionType.APPLICATION_NOT_FOUND));
    }
}

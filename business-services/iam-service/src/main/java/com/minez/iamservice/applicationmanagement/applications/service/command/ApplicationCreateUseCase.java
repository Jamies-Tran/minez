package com.minez.iamservice.applicationmanagement.applications.service.command;

import com.minez.corestarter.template.Command;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.applicationmanagement.applications.domain.Application;
import com.minez.iamservice.applicationmanagement.applications.domain.argument.ApplicationCreate;
import com.minez.iamservice.applicationmanagement.applications.domain.error.ApplicationsException;
import com.minez.iamservice.applicationmanagement.applications.repository.ApplicationRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ApplicationCreateUseCase extends Command<ApplicationCreate, Application> {
    ApplicationRepository applications;

    @Override
    public Result<Application> handle(ApplicationCreate command) {
        validateCommand(command);
        Application application = Application.applyCommand(command);
        Application saved = applications.save(application);
        return Result.value(saved);
    }

    private void validateCommand(ApplicationCreate command) {
        String applicationName = command.applicationName();
        Boolean dupApplicationName = applications.existsByApplicationName(applicationName);
        if (dupApplicationName) {
            throw ApplicationsException.exception(ApplicationsException.ExceptionType.APPLICATION_NAME_DUPLICATED);
        }
        String baseUrl = command.baseUrl();
        Boolean dupBaseUrl = applications.existsByBaseUrl(baseUrl);
        if (dupBaseUrl) {
            throw ApplicationsException.exception(ApplicationsException.ExceptionType.BASEURL_DUPLICATED);
        }
    }
}

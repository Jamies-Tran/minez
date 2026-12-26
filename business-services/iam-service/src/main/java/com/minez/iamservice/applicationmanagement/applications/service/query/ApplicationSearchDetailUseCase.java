package com.minez.iamservice.applicationmanagement.applications.service.query;

import com.minez.corestarter.template.Query;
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
public class ApplicationSearchDetailUseCase extends Query<ApplicationUuid, Application> {
    ApplicationRepository applications;

    @Override
    public Result<Application> handle(ApplicationUuid query) {
        UUID applicationUuid = query.applicationUuid();
        Application find = getApplication(applicationUuid);
        return Result.value(find);
    }

    private Application getApplication(UUID applicationUuid) {
        return applications.findByApplicationUuid(applicationUuid)
                .orElseThrow(() -> ApplicationsException.exception(ApplicationsException.ExceptionType.APPLICATION_NOT_FOUND));
    }
}

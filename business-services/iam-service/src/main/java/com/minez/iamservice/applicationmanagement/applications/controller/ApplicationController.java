package com.minez.iamservice.applicationmanagement.applications.controller;

import com.minez.corestarter.template.ApiResponse;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.applicationmanagement.applications.controller.model.ApplicationCreateRequest;
import com.minez.iamservice.applicationmanagement.applications.controller.model.ApplicationResponse;
import com.minez.iamservice.applicationmanagement.applications.controller.model.ApplicationUpdateRequest;
import com.minez.iamservice.applicationmanagement.applications.domain.Application;
import com.minez.iamservice.applicationmanagement.applications.domain.argument.ApplicationCreate;
import com.minez.iamservice.applicationmanagement.applications.domain.argument.ApplicationSearch;
import com.minez.iamservice.applicationmanagement.applications.domain.argument.ApplicationUpdate;
import com.minez.iamservice.applicationmanagement.applications.domain.argument.ApplicationUuid;
import com.minez.iamservice.applicationmanagement.applications.service.command.*;
import com.minez.iamservice.applicationmanagement.applications.service.query.ApplicationSearchDetailUseCase;
import com.minez.iamservice.applicationmanagement.applications.service.query.ApplicationSearchPageUseCase;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/v1/api/applications")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ApplicationController {
    ApplicationCreateUseCase applicationCreateUseCase;
    ApplicationSearchPageUseCase applicationSearchPageUseCase;
    ApplicationSearchDetailUseCase applicationSearchDetailUseCase;
    ApplicationUpdateUseCase applicationUpdateUseCase;
    ApplicationEnableUseCase applicationEnableUseCase;
    ApplicationDisableUseCase applicationDisableUseCase;
    ApplicationDeleteUseCase applicationDeleteUseCase;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    ApiResponse<ApplicationResponse> save(@RequestBody @Validated ApplicationCreateRequest request) {
        ApplicationCreate command = ApplicationCreate.applyRequest(request);
        Result<Application> create = applicationCreateUseCase.handle(command);
        Application application = create.data();
        ApplicationResponse response = ApplicationResponse.applyDomain(application);
        return ApiResponse.value(response);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    ApiResponse<ApplicationResponse> findAll(
            @RequestParam(required = false, defaultValue = "") String search,
            @RequestParam(required = false, defaultValue = "") Boolean isEnabled,
            @RequestParam(required = false, defaultValue = "") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) List<LocalDateTime> timeRange,
            @RequestParam(required = false, defaultValue = "updatedAt_desc") String sorter,
            @RequestParam(required = false, defaultValue = "0") Integer current,
            @RequestParam(required = false, defaultValue = "25") Integer pageSize
    ) {
        ApplicationSearch query = new ApplicationSearch(search, isEnabled, timeRange, sorter, current, pageSize);
        Result<Page<Application>> page = applicationSearchPageUseCase.handle(query);
        Page<Application> applications = page.data();
        Page<ApplicationResponse> responses = applications.map(ApplicationResponse::applyDomain);
        return ApiResponse.page(responses);
    }

    @GetMapping("/{applicationUuid}")
    @ResponseStatus(HttpStatus.OK)
    ApiResponse<ApplicationResponse> findByApplicationUuid(@PathVariable UUID applicationUuid) {
        ApplicationUuid query = new ApplicationUuid(applicationUuid);
        Result<Application> find = applicationSearchDetailUseCase.handle(query);
        Application application = find.data();
        ApplicationResponse response = ApplicationResponse.applyDomain(application);
        return ApiResponse.value(response);
    }

    @PutMapping("/{applicationUuid}")
    @ResponseStatus(HttpStatus.OK)
    ApiResponse<ApplicationResponse> update(@PathVariable UUID applicationUuid, @RequestBody @Validated ApplicationUpdateRequest request) {
        ApplicationUpdate command = ApplicationUpdate.applyRequest(applicationUuid, request);
        Result<Application> update = applicationUpdateUseCase.handle(command);
        Application application = update.data();
        ApplicationResponse response = ApplicationResponse.applyDomain(application);
        return ApiResponse.value(response);
    }

    @PatchMapping("/{applicationUuid}/enable")
    @ResponseStatus(HttpStatus.OK)
    ApiResponse<ApplicationResponse> enable(@PathVariable UUID applicationUuid) {
        ApplicationUuid command = new ApplicationUuid(applicationUuid);
        Result<Application> enabled = applicationEnableUseCase.handle(command);
        Application application = enabled.data();
        ApplicationResponse response = ApplicationResponse.applyDomain(application);
        return ApiResponse.value(response);
    }

    @PatchMapping("/{applicationUuid}/disable")
    @ResponseStatus(HttpStatus.OK)
    ApiResponse<ApplicationResponse> disable(@PathVariable UUID applicationUuid) {
        ApplicationUuid command = new ApplicationUuid(applicationUuid);
        Result<Application> disabled = applicationDisableUseCase.handle(command);
        Application application = disabled.data();
        ApplicationResponse response = ApplicationResponse.applyDomain(application);
        return ApiResponse.value(response);
    }

    @DeleteMapping("/{applicationUuid}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void delete(@PathVariable UUID applicationUuid) {
        ApplicationUuid command = new ApplicationUuid(applicationUuid);
        applicationDeleteUseCase.handle(command);
    }
}

package com.minez.iamservice.permissionmanagement.permissions.controller;

import com.minez.corestarter.template.ApiResponse;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.permissionmanagement.permissions.controller.model.PermissionCreateRequest;
import com.minez.iamservice.permissionmanagement.permissions.controller.model.PermissionResponse;
import com.minez.iamservice.permissionmanagement.permissions.controller.model.PermissionUpdateRequest;
import com.minez.iamservice.permissionmanagement.permissions.domain.Permission;
import com.minez.iamservice.permissionmanagement.permissions.domain.argument.PermissionCreate;
import com.minez.iamservice.permissionmanagement.permissions.domain.argument.PermissionSearch;
import com.minez.iamservice.permissionmanagement.permissions.domain.argument.PermissionUpdate;
import com.minez.iamservice.permissionmanagement.permissions.domain.argument.PermissionUuid;
import com.minez.iamservice.permissionmanagement.permissions.service.command.*;
import com.minez.iamservice.permissionmanagement.permissions.service.query.PermissionSearchDetailUseCase;
import com.minez.iamservice.permissionmanagement.permissions.service.query.PermissionSearchPageUseCase;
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
@RequestMapping("/v1/api/permissions")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class PermissionController {
    PermissionCreateUseCase createUseCase;
    PermissionSearchPageUseCase searchPageUseCase;
    PermissionSearchDetailUseCase searchDetailUseCase;
    PermissionUpdateUseCase updateUseCase;
    PermissionEnableUseCase enableUseCase;
    PermissionDisableUseCase disableUseCase;
    PermissionDeleteUseCase deleteUseCase;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    ApiResponse<PermissionResponse> create(@RequestBody @Validated PermissionCreateRequest request) {
        PermissionCreate command = PermissionCreate.applyRequest(request);
        Result<Permission> create = createUseCase.handle(command);
        Permission permission = create.data();
        PermissionResponse response = PermissionResponse.applyDomain(permission);
        return ApiResponse.value(response);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    ApiResponse<PermissionResponse> findAll(
            @RequestParam(required = false, defaultValue = "") UUID scopeUuid,
            @RequestParam(required = false, defaultValue = "") String search,
            @RequestParam(required = false, defaultValue = "") List<String> permissionCodes,
            @RequestParam(required = false, defaultValue = "") Boolean isEnabled,
            @RequestParam(required = false, defaultValue = "") @DateTimeFormat List<LocalDateTime> createdAtRange,
            @RequestParam(required = false, defaultValue = "updatedAt_desc") String sorter,
            @RequestParam(required = false, defaultValue = "0") Integer current,
            @RequestParam(required = false, defaultValue = "25") Integer pageSize
    ) {
        PermissionSearch query = new PermissionSearch(scopeUuid, search, permissionCodes, createdAtRange, isEnabled, sorter, current, pageSize);
        Result<Page<Permission>> page = searchPageUseCase.handle(query);
        Page<Permission> permissions = page.data();
        Page<PermissionResponse> responses = permissions.map(PermissionResponse::applyDomain);
        return ApiResponse.page(responses);
    }

    @GetMapping("/{permissionUuid}")
    @ResponseStatus(HttpStatus.OK)
    ApiResponse<PermissionResponse> findByPermissionUuid(@PathVariable UUID permissionUuid) {
        PermissionUuid query = new PermissionUuid(permissionUuid);
        Result<Permission> find = searchDetailUseCase.handle(query);
        Permission permission = find.data();
        PermissionResponse response = PermissionResponse.applyDomain(permission);
        return ApiResponse.value(response);
    }

    @PutMapping("/{permissionUuid}")
    @ResponseStatus(HttpStatus.OK)
    ApiResponse<PermissionResponse> update(@PathVariable UUID permissionUuid, @RequestBody @Validated PermissionUpdateRequest request) {
        PermissionUpdate command = PermissionUpdate.applyRequest(permissionUuid, request);
        Result<Permission> update = updateUseCase.handle(command);
        Permission permission = update.data();
        PermissionResponse response = PermissionResponse.applyDomain(permission);
        return ApiResponse.value(response);
    }

    @PatchMapping("/{permissionUuid}/enable")
    @ResponseStatus(HttpStatus.OK)
    ApiResponse<PermissionResponse> enable(@PathVariable UUID permissionUuid) {
        PermissionUuid command = new PermissionUuid(permissionUuid);
        Result<Permission> enable = enableUseCase.handle(command);
        Permission permission = enable.data();
        PermissionResponse response = PermissionResponse.applyDomain(permission);
        return ApiResponse.value(response);
    }

    @PatchMapping("/{permissionUuid}/disable")
    @ResponseStatus(HttpStatus.OK)
    ApiResponse<PermissionResponse> disable(@PathVariable UUID permissionUuid) {
        PermissionUuid command = new PermissionUuid(permissionUuid);
        Result<Permission> disable = disableUseCase.handle(command);
        Permission permission = disable.data();
        PermissionResponse response = PermissionResponse.applyDomain(permission);
        return ApiResponse.value(response);
    }

    @DeleteMapping("/{permissionUuid}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void delete(@PathVariable UUID permissionUuid) {
        PermissionUuid command = new PermissionUuid(permissionUuid);
        deleteUseCase.handle(command);
    }
}

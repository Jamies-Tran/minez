package com.minez.iamservice.rolemanagement.roles.controller;

import com.minez.corestarter.template.ApiResponse;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.rolemanagement.roles.controller.model.RoleCreateRequest;
import com.minez.iamservice.rolemanagement.roles.controller.model.RoleResponse;
import com.minez.iamservice.rolemanagement.roles.controller.model.RoleUpdateRequest;
import com.minez.iamservice.rolemanagement.roles.domain.Role;
import com.minez.iamservice.rolemanagement.roles.domain.argument.RoleCreate;
import com.minez.iamservice.rolemanagement.roles.domain.argument.RoleSearch;
import com.minez.iamservice.rolemanagement.roles.domain.argument.RoleUpdate;
import com.minez.iamservice.rolemanagement.roles.domain.argument.RoleUuid;
import com.minez.iamservice.rolemanagement.roles.service.command.*;
import com.minez.iamservice.rolemanagement.roles.service.query.RoleSearchDetailUseCase;
import com.minez.iamservice.rolemanagement.roles.service.query.RoleSearchPageUseCase;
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
@RequestMapping("/v1/api/roles")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class RoleController {
    RoleCreateUseCase createUseCase;
    RoleSearchPageUseCase searchPageUseCase;
    RoleSearchDetailUseCase searchDetailUseCase;
    RoleUpdateUseCase updateUseCase;
    RoleEnableUseCase enableUseCase;
    RoleDisableUseCase disableUseCase;
    RoleDeleteUseCase deleteUseCase;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    ApiResponse<RoleResponse> create(@RequestBody @Validated RoleCreateRequest request) {
        RoleCreate command = RoleCreate.applyRequest(request);
        Result<Role> create = createUseCase.handle(command);
        Role role = create.data();
        RoleResponse response = RoleResponse.applyDomain(role);
        return ApiResponse.value(response);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    ApiResponse<RoleResponse> findAll(
            @RequestParam(required = false, defaultValue = "") String search,
            @RequestParam(required = false, defaultValue = "") List<UUID> applicationUuids,
            @RequestParam(required = false, defaultValue = "") List<String> roleCodes,
            @RequestParam(required = false, defaultValue = "") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) List<LocalDateTime> createdAtRange,
            @RequestParam(required = false, defaultValue = "") Boolean isEnabled,
            @RequestParam(required = false, defaultValue = "updatedAt_desc") String sorter,
            @RequestParam(required = false, defaultValue = "0") Integer current,
            @RequestParam(required = false, defaultValue = "25") Integer pageSize
    ) {
        RoleSearch query = new RoleSearch(search, applicationUuids, roleCodes, createdAtRange, isEnabled, sorter, current, pageSize);
        Result<Page<Role>> page =  searchPageUseCase.handle(query);
        Page<Role> roles = page.data();
        Page<RoleResponse> responses = roles.map(RoleResponse::applyDomain);
        return ApiResponse.page(responses);
    }

    @GetMapping("/{roleUuid}")
    @ResponseStatus(HttpStatus.OK)
    ApiResponse<RoleResponse> findByRoleUuid(@PathVariable UUID roleUuid) {
        RoleUuid query = new RoleUuid(roleUuid);
        Result<Role> find = searchDetailUseCase.handle(query);
        Role role = find.data();
        RoleResponse response = RoleResponse.applyDomain(role);
        return ApiResponse.value(response);
    }

    @PutMapping("/{roleUuid}")
    @ResponseStatus(HttpStatus.OK)
    ApiResponse<RoleResponse> update(@PathVariable UUID roleUuid, @RequestBody @Validated RoleUpdateRequest request) {
        RoleUpdate command = RoleUpdate.applyRequest(roleUuid, request);
        Result<Role> update = updateUseCase.handle(command);
        Role role = update.data();
        RoleResponse response = RoleResponse.applyDomain(role);
        return ApiResponse.value(response);
    }

    @PatchMapping("/{roleUuid}/enable")
    @ResponseStatus(HttpStatus.OK)
    ApiResponse<RoleResponse> enable(@PathVariable UUID roleUuid) {
        RoleUuid command = new RoleUuid(roleUuid);
        Result<Role> enable = enableUseCase.handle(command);
        Role role = enable.data();
        RoleResponse response = RoleResponse.applyDomain(role);
        return ApiResponse.value(response);
    }

    @PatchMapping("/{roleUuid}/disable")
    @ResponseStatus(HttpStatus.OK)
    ApiResponse<RoleResponse> disable(@PathVariable UUID roleUuid) {
        RoleUuid command = new RoleUuid(roleUuid);
        Result<Role> disable = disableUseCase.handle(command);
        Role role = disable.data();
        RoleResponse response = RoleResponse.applyDomain(role);
        return ApiResponse.value(response);
    }

    @DeleteMapping("/{roleUuid}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void delete(@PathVariable UUID roleUuid) {
        RoleUuid command = new RoleUuid(roleUuid);
        deleteUseCase.handle(command);
    }
}

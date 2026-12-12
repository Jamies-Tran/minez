package com.minez.iamservice.rolemanagement.reference.rolescopes.controller;

import com.minez.corestarter.template.ApiResponse;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.rolemanagement.reference.rolescopes.controller.model.RoRoleResponse;
import com.minez.iamservice.rolemanagement.reference.rolescopes.controller.model.RoScopeUuidListRequest;
import com.minez.iamservice.rolemanagement.reference.rolescopes.domain.RoRole;
import com.minez.iamservice.rolemanagement.reference.rolescopes.domain.argument.RoRoleAddScopeList;
import com.minez.iamservice.rolemanagement.reference.rolescopes.domain.argument.RoRoleScopeDelete;
import com.minez.iamservice.rolemanagement.reference.rolescopes.domain.argument.RoScopeSearchInRole;
import com.minez.iamservice.rolemanagement.reference.rolescopes.service.command.RoRoleScopeAddListUseCase;
import com.minez.iamservice.rolemanagement.reference.rolescopes.service.command.RoScopeDeleteInRoleUseCase;
import com.minez.iamservice.rolemanagement.reference.rolescopes.service.query.RoScopeSearchInRoleUseCase;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/v1/api/role-scopes")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class RoRoleScopeController {
    RoRoleScopeAddListUseCase roleScopeAddListUseCase;
    RoScopeSearchInRoleUseCase scopeSearchInRoleUseCase;
    RoScopeDeleteInRoleUseCase scopeDeleteInRoleUseCase;

    @PostMapping("/add-scopes")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void createList(@RequestParam UUID roleUuid, @RequestBody @Validated RoScopeUuidListRequest request) {
        RoRoleAddScopeList command = RoRoleAddScopeList.applyRequest(roleUuid, request);
        roleScopeAddListUseCase.handle(command);
    }

    @GetMapping("/search-scopes")
    @ResponseStatus(HttpStatus.OK)
    ApiResponse<RoRoleResponse> findScopeInRole(
            @RequestParam UUID roleUuid,
            @RequestParam(required = false, defaultValue = "") String search,
            @RequestParam(required = false, defaultValue = "") List<String> scopeCodes,
            @RequestParam(required = false, defaultValue = "") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) List<LocalDateTime> createdAtRange,
            @RequestParam(required = false, defaultValue = "updatedAt_desc") String sorter,
            @RequestParam(required = false, defaultValue = "0") Integer current,
            @RequestParam(required = false, defaultValue = "25") Integer pageSize
    ) {
        RoScopeSearchInRole query = new RoScopeSearchInRole(roleUuid, search, scopeCodes, createdAtRange, sorter, current, pageSize);
        Result<RoRole> find = scopeSearchInRoleUseCase.handle(query);
        RoRole role = find.data();
        RoRoleResponse response = RoRoleResponse.applyDomain(role);
        return ApiResponse.value(response);
    }

    @DeleteMapping("/{roleUuid}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deleteAll(@PathVariable UUID roleUuid, @RequestBody @Validated RoScopeUuidListRequest request) {
        List<UUID> scopeUuids = request.scopeUuids();
        RoRoleScopeDelete command = RoRoleScopeDelete.applyRequest(roleUuid, scopeUuids);
        scopeDeleteInRoleUseCase.handle(command);
    }
}

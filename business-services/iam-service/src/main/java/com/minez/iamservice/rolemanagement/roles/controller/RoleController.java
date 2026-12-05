package com.minez.iamservice.rolemanagement.roles.controller;

import com.minez.corestarter.template.ApiResponse;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.rolemanagement.roles.controller.domain.RoleCreateRequest;
import com.minez.iamservice.rolemanagement.roles.controller.domain.RoleResponse;
import com.minez.iamservice.rolemanagement.roles.domain.Role;
import com.minez.iamservice.rolemanagement.roles.domain.argument.RoleCreate;
import com.minez.iamservice.rolemanagement.roles.service.command.RoleCreateUseCase;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/api/roles")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class RoleController {
    RoleCreateUseCase createUseCase;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    ApiResponse<RoleResponse> create(@RequestBody @Validated RoleCreateRequest request) {
        RoleCreate command = RoleCreate.applyRequest(request);
        Result<Role> create = createUseCase.handle(command);
        Role role = create.data();
        RoleResponse response = RoleResponse.applyDomain(role);
        return ApiResponse.value(response);
    }
}

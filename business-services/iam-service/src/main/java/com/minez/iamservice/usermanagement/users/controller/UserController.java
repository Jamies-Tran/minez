package com.minez.iamservice.usermanagement.users.controller;

import com.minez.corestarter.template.ApiResponse;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.usermanagement.users.controller.models.UserCreateRequest;
import com.minez.iamservice.usermanagement.users.controller.models.UserResponse;
import com.minez.iamservice.usermanagement.users.controller.models.UserUpdateRequest;
import com.minez.iamservice.usermanagement.users.domain.User;
import com.minez.iamservice.usermanagement.users.domain.argument.UserCreate;
import com.minez.iamservice.usermanagement.users.domain.argument.UserSearch;
import com.minez.iamservice.usermanagement.users.domain.argument.UserUpdate;
import com.minez.iamservice.usermanagement.users.domain.argument.UserUuid;
import com.minez.iamservice.usermanagement.users.service.command.UserCreateUseCase;
import com.minez.iamservice.usermanagement.users.service.command.UserDisableUseCase;
import com.minez.iamservice.usermanagement.users.service.command.UserEnableUseCase;
import com.minez.iamservice.usermanagement.users.service.command.UserUpdateUseCase;
import com.minez.iamservice.usermanagement.users.service.query.UserSearchDetailUseCase;
import com.minez.iamservice.usermanagement.users.service.query.UserSearchPageUseCase;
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
@RequestMapping("/v1/api/users")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UserController {
    UserCreateUseCase userCreateUseCase;
    UserSearchPageUseCase userSearchPageUseCase;
    UserSearchDetailUseCase userSearchDetailUseCase;
    UserUpdateUseCase userUpdateUseCase;
    UserDisableUseCase userDisableUseCase;
    UserEnableUseCase userEnableUseCase;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    ApiResponse<UserResponse> create(@RequestBody @Validated UserCreateRequest request) {
        UserCreate command = UserCreate.applyRequest(request);
        Result<User> create = userCreateUseCase.handle(command);
        User user = create.data();
        UserResponse response = UserResponse.applyDomain(user);
        return ApiResponse.value(response);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    ApiResponse<UserResponse> findAll(
            @RequestParam(required = false, defaultValue = "") String search,
            @RequestParam(required = false, defaultValue = "") Boolean isEnabled,
            @RequestParam(required = false, defaultValue = "") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) List<LocalDateTime> createdAtRange,
            @RequestParam(required = false, defaultValue = "updatedAt_desc") String sorter,
            @RequestParam(required = false, defaultValue = "0") Integer current,
            @RequestParam(required = false, defaultValue = "25") Integer pageSize
    ) {
        UserSearch query = new UserSearch(search, isEnabled, createdAtRange, sorter, current, pageSize);
        Result<Page<User>> page = userSearchPageUseCase.handle(query);
        Page<User> users = page.data();
        Page<UserResponse> responses = users.map(UserResponse::applyDomain);
        return ApiResponse.page(responses);
    }

    @GetMapping("/{userUuid}")
    @ResponseStatus(HttpStatus.OK)
    ApiResponse<UserResponse> findByUserUuid(@PathVariable UUID userUuid) {
        UserUuid query = new UserUuid(userUuid);
        Result<User> find = userSearchDetailUseCase.handle(query);
        User user = find.data();
        UserResponse response = UserResponse.applyDomain(user);
        return ApiResponse.value(response);
    }

    @PutMapping("/{userUuid}")
    @ResponseStatus(HttpStatus.OK)
    ApiResponse<UserResponse> update(@PathVariable UUID userUuid, @RequestBody @Validated UserUpdateRequest request) {
        UserUpdate command = UserUpdate.applyRequest(userUuid, request);
        Result<User> update = userUpdateUseCase.handle(command);
        User user = update.data();
        UserResponse response = UserResponse.applyDomain(user);
        return ApiResponse.value(response);
    }

    @PatchMapping("/{userUuid}/disable")
    @ResponseStatus(HttpStatus.OK)
    ApiResponse<UserResponse> disable(@PathVariable UUID userUuid) {
        UserUuid command = new UserUuid(userUuid);
        Result<User> disabled = userDisableUseCase.handle(command);
        User user = disabled.data();
        UserResponse response = UserResponse.applyDomain(user);
        return ApiResponse.value(response);
    }

    @PatchMapping("/{userUuid}/enable")
    @ResponseStatus(HttpStatus.OK)
    ApiResponse<UserResponse> enable(@PathVariable UUID userUuid) {
        UserUuid command = new UserUuid(userUuid);
        Result<User> enabled = userEnableUseCase.handle(command);
        User user = enabled.data();
        UserResponse response = UserResponse.applyDomain(user);
        return ApiResponse.value(response);
    }
}

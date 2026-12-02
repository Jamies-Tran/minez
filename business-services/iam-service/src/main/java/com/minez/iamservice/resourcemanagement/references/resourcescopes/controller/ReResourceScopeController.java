package com.minez.iamservice.resourcemanagement.references.resourcescopes.controller;

import com.minez.corestarter.template.ApiResponse;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.resourcemanagement.references.resourcescopes.controller.model.ReResourceAddScopeListRequest;
import com.minez.iamservice.resourcemanagement.references.resourcescopes.controller.model.ReResourceResponse;
import com.minez.iamservice.resourcemanagement.references.resourcescopes.controller.model.ReScopeUuidListRequest;
import com.minez.iamservice.resourcemanagement.references.resourcescopes.domain.ReResource;
import com.minez.iamservice.resourcemanagement.references.resourcescopes.domain.argument.ReResourceAddScopeList;
import com.minez.iamservice.resourcemanagement.references.resourcescopes.domain.argument.ReScopeSearchInResource;
import com.minez.iamservice.resourcemanagement.references.resourcescopes.domain.argument.ReScopeDeleteInResource;
import com.minez.iamservice.resourcemanagement.references.resourcescopes.service.command.ReResourceScopeAddListUseCase;
import com.minez.iamservice.resourcemanagement.references.resourcescopes.service.command.ReScopeDeleteInResourceUseCase;
import com.minez.iamservice.resourcemanagement.references.resourcescopes.service.query.ReScopeSearchInResourceUseCase;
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
@RequestMapping("/v1/api/resource/resource-scope")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ReResourceScopeController {
    ReResourceScopeAddListUseCase resourceScopeAddListUseCase;
    ReScopeSearchInResourceUseCase scopeSearchInResourceUseCase;
    ReScopeDeleteInResourceUseCase scopeDeleteInResourceUseCase;

    @PostMapping("/add-scopes")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void createList(@RequestParam UUID resourceUuid, @RequestBody @Validated ReResourceAddScopeListRequest request) {
        ReResourceAddScopeList command = ReResourceAddScopeList.applyRequest(resourceUuid, request);
        resourceScopeAddListUseCase.handle(command);
    }

    @GetMapping("/search-scopes")
    @ResponseStatus(HttpStatus.OK)
    ApiResponse<ReResourceResponse> findScopeInResource(
            @RequestParam UUID resourceUuid,
            @RequestParam(required = false, defaultValue = "") String search,
            @RequestParam(required = false, defaultValue = "") List<String> scopeCodes,
            @RequestParam(required = false, defaultValue = "") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) List<LocalDateTime> timeRange,
            @RequestParam(required = false, defaultValue = "updatedAt_desc") String sorter,
            @RequestParam(required = false, defaultValue = "0") Integer current,
            @RequestParam(required = false, defaultValue = "25") Integer pageSize
    ) {
        ReScopeSearchInResource query = new ReScopeSearchInResource(resourceUuid, search, scopeCodes, timeRange, sorter, current, pageSize);
        Result<ReResource> find = scopeSearchInResourceUseCase.handle(query);
        ReResource resource = find.data();
        ReResourceResponse response = ReResourceResponse.applyDomain(resource);
        return ApiResponse.value(response);
    }

    @DeleteMapping("/delete-scope-list")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deleteAllByScopeUuidIn(@RequestParam UUID resourceUuid, @RequestBody @Validated ReScopeUuidListRequest request) {
        ReScopeDeleteInResource command = ReScopeDeleteInResource.applyRequest(resourceUuid, request);
        scopeDeleteInResourceUseCase.handle(command);
    }
}

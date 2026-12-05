package com.minez.iamservice.permissionmanagement.permissions.service.query;

import com.minez.corestarter.template.Query;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.permissionmanagement.permissions.domain.Permission;
import com.minez.iamservice.permissionmanagement.permissions.domain.argument.PermissionSearch;
import com.minez.iamservice.permissionmanagement.permissions.repository.PermissionRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class PermissionSearchPageUseCase extends Query<PermissionSearch, Page<Permission>> {
    PermissionRepository permissions;

    @Override
    public Result<Page<Permission>> handle(PermissionSearch query) {
        PageRequest pageRequest = query.pageRequest();
        Page<Permission> found = permissions.findAll(query, pageRequest);
        return Result.page(found);
    }
}

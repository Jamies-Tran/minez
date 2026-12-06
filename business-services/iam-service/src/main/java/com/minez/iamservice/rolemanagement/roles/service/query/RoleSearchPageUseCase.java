package com.minez.iamservice.rolemanagement.roles.service.query;

import com.minez.corestarter.template.Query;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.rolemanagement.roles.domain.Role;
import com.minez.iamservice.rolemanagement.roles.domain.argument.RoleSearch;
import com.minez.iamservice.rolemanagement.roles.repository.RoleRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class RoleSearchPageUseCase extends Query<RoleSearch, Page<Role>> {
    RoleRepository roles;

    @Override
    public Result<Page<Role>> handle(RoleSearch query) {
        PageRequest pageRequest = query.pageRequest();
        Page<Role> page = roles.findAll(query, pageRequest);
        return Result.page(page);
    }
}

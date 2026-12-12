package com.minez.iamservice.rolemanagement.reference.rolescopes.service.query;

import com.minez.corestarter.template.Query;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.rolemanagement.reference.rolescopes.domain.RoRole;
import com.minez.iamservice.rolemanagement.reference.rolescopes.domain.argument.RoScopeSearchInRole;
import com.minez.iamservice.rolemanagement.reference.scopes.domain.RoScope;
import com.minez.iamservice.rolemanagement.reference.scopes.service.query.RoScopeSearchPageUseCase;
import com.minez.iamservice.rolemanagement.roles.domain.Role;
import com.minez.iamservice.rolemanagement.roles.domain.argument.RoleUuid;
import com.minez.iamservice.rolemanagement.roles.service.query.RoleSearchDetailUseCase;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class RoScopeSearchInRoleUseCase extends Query<RoScopeSearchInRole, RoRole> {
    RoleSearchDetailUseCase roleSearchDetailUseCase;
    RoScopeSearchPageUseCase scopeSearchPageUseCase;

    @Override
    public Result<RoRole> handle(RoScopeSearchInRole query) {
        UUID roleUuid = query.roleUuid();
        Role role = getRole(roleUuid);
        List<RoScope> scopes = getScopes(query);
        RoRole result = RoRole.apply(role, scopes);
        return Result.value(result);
    }

    private List<RoScope> getScopes(RoScopeSearchInRole query) {
        Result<Page<RoScope>> pages = scopeSearchPageUseCase.handle(query);
        Page<RoScope> scopes = pages.data();
        return scopes.getContent();
    }

    private Role getRole(UUID roleUuid) {
        RoleUuid query = new RoleUuid(roleUuid);
        Result<Role> find = roleSearchDetailUseCase.handle(query);
        return find.data();
    }
}

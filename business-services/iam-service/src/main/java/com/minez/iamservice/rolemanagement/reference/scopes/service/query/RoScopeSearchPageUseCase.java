package com.minez.iamservice.rolemanagement.reference.scopes.service.query;

import com.minez.corestarter.template.Query;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.rolemanagement.reference.rolescopes.domain.argument.RoScopeSearchInRole;
import com.minez.iamservice.rolemanagement.reference.scopes.domain.RoScope;
import com.minez.iamservice.rolemanagement.reference.scopes.repository.RoScopeRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class RoScopeSearchPageUseCase extends Query<RoScopeSearchInRole, Page<RoScope>> {
    RoScopeRepository scopes;

    @Override
    public Result<Page<RoScope>> handle(RoScopeSearchInRole query) {
        PageRequest pageRequest = query.pageRequest();
        Page<RoScope> pages = scopes.findAll(query, pageRequest);
        return Result.page(pages);
    }
}

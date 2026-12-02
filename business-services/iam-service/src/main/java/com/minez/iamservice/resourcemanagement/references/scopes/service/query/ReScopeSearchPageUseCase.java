package com.minez.iamservice.resourcemanagement.references.scopes.service.query;

import com.minez.corestarter.template.Query;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.resourcemanagement.references.resourcescopes.domain.argument.ReScopeSearchInResource;
import com.minez.iamservice.resourcemanagement.references.scopes.domain.ReScope;
import com.minez.iamservice.resourcemanagement.references.scopes.repository.ReScopeRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ReScopeSearchPageUseCase extends Query<ReScopeSearchInResource, Page<ReScope>> {
    ReScopeRepository scopes;

    @Override
    public Result<Page<ReScope>> handle(ReScopeSearchInResource query) {
        PageRequest pageRequest = query.pageRequest();
        Page<ReScope> page = scopes.findAll(query, pageRequest);
        return Result.page(page);
    }
}

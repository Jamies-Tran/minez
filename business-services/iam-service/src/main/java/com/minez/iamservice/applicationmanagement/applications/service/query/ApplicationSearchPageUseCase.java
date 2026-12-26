package com.minez.iamservice.applicationmanagement.applications.service.query;

import com.minez.corestarter.template.Query;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.applicationmanagement.applications.domain.Application;
import com.minez.iamservice.applicationmanagement.applications.domain.argument.ApplicationSearch;
import com.minez.iamservice.applicationmanagement.applications.repository.ApplicationRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ApplicationSearchPageUseCase extends Query<ApplicationSearch, Page<Application>> {
    ApplicationRepository applications;

    @Override
    public Result<Page<Application>> handle(ApplicationSearch query) {
        PageRequest pageRequest = query.pageRequest();
        Page<Application> find = applications.findAll(query, pageRequest);
        return Result.page(find);
    }
}

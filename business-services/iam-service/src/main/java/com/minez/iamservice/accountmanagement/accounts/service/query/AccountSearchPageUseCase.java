package com.minez.iamservice.accountmanagement.accounts.service.query;

import com.minez.corestarter.template.Query;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.accountmanagement.accounts.domain.Account;
import com.minez.iamservice.accountmanagement.accounts.domain.argument.AccountSearch;
import com.minez.iamservice.accountmanagement.accounts.repository.AccountRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AccountSearchPageUseCase extends Query<AccountSearch, Page<Account>> {
    AccountRepository accounts;

    @Override
    public Result<Page<Account>> handle(AccountSearch query) {
        PageRequest pageRequest = query.pageRequest();
        Page<Account> page = accounts.findAll(query, pageRequest);
        return Result.page(page);
    }
}

package com.minez.iamservice.usermanagement.references.accounts.service.query;

import com.minez.corestarter.template.Query;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.usermanagement.references.accounts.domain.UsAccount;
import com.minez.iamservice.usermanagement.references.accounts.domain.argument.UsUserUuid;
import com.minez.iamservice.usermanagement.references.accounts.repository.UsAccountRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UsAccountSearchListUseCase extends Query<UsUserUuid, List<UsAccount>> {
    UsAccountRepository accounts;

    @Override
    public Result<List<UsAccount>> handle(UsUserUuid query) {
        UUID userUuid = query.userUuid();
        List<UsAccount> list = accounts.findAllByUserUuid(userUuid);
        return Result.list(list);
    }
}

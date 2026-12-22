package com.minez.iamservice.accountmanagement.references.users.service.query;

import com.minez.corestarter.template.Query;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.accountmanagement.references.users.domain.AcExistUser;
import com.minez.iamservice.accountmanagement.references.users.domain.argument.AcAccountUuid;
import com.minez.iamservice.accountmanagement.references.users.repository.AcUserRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.UUID;


@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AcUserOfAccountCheckExistUseCase extends Query<AcAccountUuid, AcExistUser> {
    AcUserRepository users;

    @Override
    public Result<AcExistUser> handle(AcAccountUuid query) {
        UUID accountUuid = query.accountUuid();
        Boolean exist = users.existsByAccountUuidAndIsEnabledTrue(accountUuid);
        return Result.value(new AcExistUser(exist));
    }
}

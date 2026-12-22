package com.minez.iamservice.accountmanagement.references.users.service.query;

import com.minez.corestarter.template.Query;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.accountmanagement.references.users.domain.AcExistUser;
import com.minez.iamservice.accountmanagement.references.users.domain.argument.AcUserUuid;
import com.minez.iamservice.accountmanagement.references.users.repository.AcUserRepository;
import com.minez.iamservice.usermanagement.users.domain.argument.UserUuid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AcUserCheckExistUseCase extends Query<AcUserUuid, AcExistUser> {
    AcUserRepository users;

    @Override
    public Result<AcExistUser> handle(AcUserUuid query) {
        UUID userUuid = query.userUuid();
        Boolean exist = users.existsByUserUuid(userUuid);
        return Result.value(new AcExistUser(exist));
    }
}

package com.minez.iamservice.usermanagement.references.accounts.service.command;

import com.minez.corestarter.template.Command;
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
public class UsAccountDisableListUseCase extends Command<UsUserUuid, List<UsAccount>> {
    UsAccountRepository accounts;

    @Override
    public Result<List<UsAccount>> handle(UsUserUuid command) {
        UUID userUuid = command.userUuid();
        List<UsAccount> disabledList = accounts.disableByUserUuid(userUuid);
        return Result.list(disabledList);
    }
}

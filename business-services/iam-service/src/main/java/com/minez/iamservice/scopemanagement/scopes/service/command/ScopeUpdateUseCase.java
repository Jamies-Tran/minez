package com.minez.iamservice.scopemanagement.scopes.service.command;

import com.minez.corestarter.template.Command;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.scopemanagement.scopes.domain.Scope;
import com.minez.iamservice.scopemanagement.scopes.domain.argument.ScopeUpdate;
import com.minez.iamservice.scopemanagement.scopes.domain.error.ScopeException;
import com.minez.iamservice.scopemanagement.scopes.repository.ScopeRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ScopeUpdateUseCase extends Command<ScopeUpdate, Scope> {
    ScopeRepository scopes;

    @Override
    public Result<Scope> handle(ScopeUpdate command) {
        validateCommand(command);
        UUID scopeUuid = command.scopeUuid();
        Scope newScope = Scope.applyCommand(command);
        Scope update = update(scopeUuid, newScope);
        return Result.value(update);
    }

    private void validateCommand(ScopeUpdate command) {
        UUID scopeUuid = command.scopeUuid();
        String scopeCode = command.scopeCode();
        validateScopeCode(scopeUuid, scopeCode);
    }

    private void validateScopeCode(UUID scopeUuid, String newCode) {
        Optional<Scope> find = scopes.findByScopeUuid(scopeUuid);
        if(find.isPresent()) {
            Scope scope = find.get();
            String oldCode = scope.scopeCode();
            if(!Objects.equals(oldCode, newCode)) {
                Boolean dup = scopes.existsScopeCode(newCode);
                if(dup) {
                    throw ScopeException.exception(ScopeException.ExceptionType.DUPLICATED);
                }
            }
        }
    }

    private Scope update(UUID scopeUuid, Scope newScope) {
        return scopes.update(scopeUuid, newScope)
                .orElseThrow(() -> ScopeException.exception(ScopeException.ExceptionType.NOT_FOUND));
    }
}

package com.minez.iamservice.scopemanagement.scopes.service.command;

import com.minez.corestarter.template.Command;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.scopemanagement.references.resourcescopes.domain.ScExistScope;
import com.minez.iamservice.scopemanagement.references.resourcescopes.domain.argument.ScScopeUuid;
import com.minez.iamservice.scopemanagement.references.resourcescopes.service.query.ScScopeInUseUseCase;
import com.minez.iamservice.scopemanagement.scopes.domain.Scope;
import com.minez.iamservice.scopemanagement.scopes.domain.argument.ScopeUuid;
import com.minez.iamservice.scopemanagement.scopes.domain.error.ScopeException;
import com.minez.iamservice.scopemanagement.scopes.repository.ScopeRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ScopeDeleteUseCase extends Command<ScopeUuid, Void> {
    ScopeRepository scopes;
    ScScopeInUseUseCase scopeInUseUseCase;

    @Override
    public Result<Void> handle(ScopeUuid command) {
        validateCommand(command);
        UUID scopeUuid = command.scopeUuid();
        scopes.deleteByScopeUuid(scopeUuid);
        return null;
    }

    private void validateCommand(ScopeUuid command) {
        UUID scopeUuid = command.scopeUuid();
        Boolean exist = scopes.existsScopeUuid(scopeUuid);
        if (!exist) {
            throw ScopeException.exception(ScopeException.ExceptionType.NOT_FOUND);
        }
        Boolean inUse = scopeInUse(scopeUuid);
        if(inUse) {
            throw ScopeException.exception(ScopeException.ExceptionType.IN_USE);
        }
    }

    private Boolean scopeInUse(UUID scopeUuid) {
        ScScopeUuid query = new ScScopeUuid(scopeUuid);
        Result<ScExistScope> check = scopeInUseUseCase.handle(query);
        return check.data().exist();
    }
}

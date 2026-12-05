package com.minez.iamservice.rolemanagement.roles.service.command;

import com.minez.corestarter.template.Command;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.rolemanagement.roles.domain.Role;
import com.minez.iamservice.rolemanagement.roles.domain.argument.RoleCreate;
import com.minez.iamservice.rolemanagement.roles.domain.error.RoleException;
import com.minez.iamservice.rolemanagement.roles.repository.RoleRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class RoleCreateUseCase extends Command<RoleCreate, Role> {
    RoleRepository roles;

    @Override
    public Result<Role> handle(RoleCreate command) {
        validateCommand(command);
        Role role = Role.applyCommand(command);
        Role saved = roles.save(role);
        return Result.value(saved);
    }

    private void validateCommand(RoleCreate command) {
        String roleCode = command.roleCode();
        Boolean dup = roles.existsByRoleCode(roleCode);
        if (dup) {
            throw RoleException.exception(RoleException.ExceptionType.DUPLICATED);
        }
    }
}

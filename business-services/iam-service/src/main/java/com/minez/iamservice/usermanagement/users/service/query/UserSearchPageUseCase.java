package com.minez.iamservice.usermanagement.users.service.query;

import com.minez.corestarter.template.Query;
import com.minez.corestarter.template.Result;
import com.minez.iamservice.usermanagement.users.domain.User;
import com.minez.iamservice.usermanagement.users.domain.argument.UserSearch;
import com.minez.iamservice.usermanagement.users.repository.UserRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UserSearchPageUseCase extends Query<UserSearch, Page<User>> {
    UserRepository users;

    @Override
    public Result<Page<User>> handle(UserSearch query) {
        PageRequest pageRequest = query.pageRequest();
        Page<User> page = users.findAll(query, pageRequest);
        return Result.page(page);
    }
}

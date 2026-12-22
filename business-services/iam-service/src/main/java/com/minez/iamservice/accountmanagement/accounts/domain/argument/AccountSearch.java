package com.minez.iamservice.accountmanagement.accounts.domain.argument;

import com.minez.corestarter.utils.SorterUtils;
import com.minez.corestarter.utils.StringConvertUtils;
import org.springframework.data.domain.PageRequest;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public record AccountSearch(
        String search,
        Boolean isEnabled,
        List<UUID> userUuids,
        List<LocalDateTime> createdAtRange,
        String sorter,
        Integer current,
        Integer pageSize
) {
    public AccountSearch {
        search = StringConvertUtils.normalizeWhiteSpace(search);
        userUuids = Objects.isNull(userUuids) ? List.of() : userUuids;
        createdAtRange = Objects.isNull(createdAtRange) ? List.of() : createdAtRange;
    }

    public Boolean searchEmpty() {
        return !StringUtils.hasText(search);
    }

    public Boolean isEnabledEmpty() {
        return Objects.isNull(isEnabled);
    }

    public Boolean createdAtRangeEmpty() {
        return CollectionUtils.isEmpty(createdAtRange);
    }

    public LocalDateTime createdAtRangeBegin() {
        if(CollectionUtils.isEmpty(createdAtRange)){
            return null;
        }
        return createdAtRange.getFirst();
    }

    public LocalDateTime createdAtRangeEnd() {
        if(CollectionUtils.isEmpty(createdAtRange)){
            return null;
        }
        return createdAtRange.getLast();
    }

    public Boolean userUuidsEmpty() {
        return CollectionUtils.isEmpty(userUuids);
    }

    public PageRequest pageRequest() {
        return PageRequest.of(current, pageSize, SorterUtils.handleSorter(sorter));
    }
}

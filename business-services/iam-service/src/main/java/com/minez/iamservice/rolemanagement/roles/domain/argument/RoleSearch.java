package com.minez.iamservice.rolemanagement.roles.domain.argument;

import com.minez.corestarter.utils.SorterUtils;
import com.minez.corestarter.utils.StringConvertUtils;
import org.springframework.data.domain.PageRequest;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public record RoleSearch(
        String search,
        List<UUID> applicationUuids,
        List<String> roleCodes,
        List<LocalDateTime> createdAtRange,
        Boolean isEnabled,
        String sorter,
        Integer current,
        Integer pageSize
) {
    public RoleSearch {
        search = StringConvertUtils.normalizeWhiteSpace(search);
        roleCodes = Objects.isNull(roleCodes) ? List.of() : roleCodes;
        applicationUuids = Objects.isNull(applicationUuids) ? List.of() : applicationUuids;
        createdAtRange = Objects.isNull(createdAtRange) ? List.of() : createdAtRange;
    }

    public Boolean searchEmpty() {
        return !StringUtils.hasText(search);
    }

    public Boolean applicationUuidsEmpty() {
        return CollectionUtils.isEmpty(applicationUuids);
    }

    public Boolean roleCodesEmpty() {
        return CollectionUtils.isEmpty(roleCodes);
    }

    public Boolean createdAtRangeEmpty() {
        return CollectionUtils.isEmpty(createdAtRange);
    }

    public Boolean isEnabledEmpty() {
        return Objects.isNull(isEnabled);
    }

    public LocalDateTime createdAtRangeBegin() {
        if(CollectionUtils.isEmpty(createdAtRange)) {
            return null;
        }
        return createdAtRange.getFirst();
    }

    public LocalDateTime createdAtRangeEnd() {
        if(CollectionUtils.isEmpty(createdAtRange)) {
            return null;
        }
        return createdAtRange.getLast();
    }

    public PageRequest pageRequest() {
        return PageRequest.of(current, pageSize, SorterUtils.handleSorter(sorter));
    }
}

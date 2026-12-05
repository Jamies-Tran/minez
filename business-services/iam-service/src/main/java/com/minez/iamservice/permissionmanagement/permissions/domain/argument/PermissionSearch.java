package com.minez.iamservice.permissionmanagement.permissions.domain.argument;

import com.minez.corestarter.utils.SorterUtils;
import com.minez.corestarter.utils.StringConvertUtils;
import org.springframework.data.domain.PageRequest;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public record PermissionSearch(
        UUID scopeUuid,
        String search,
        List<String> permissionCodes,
        List<LocalDateTime> createdAtRange,
        Boolean isEnabled,
        String sorter,
        Integer current,
        Integer pageSize
) {
    public PermissionSearch {
        search = StringConvertUtils.normalizeWhiteSpace(search);
        permissionCodes = Objects.isNull(permissionCodes) ? List.of() : permissionCodes;
        createdAtRange = Objects.isNull(createdAtRange) ? List.of() : createdAtRange;
    }

    public Boolean scopeUuidEmpty() {
        return Objects.isNull(scopeUuid);
    }

    public Boolean searchEmpty() {
        return !StringUtils.hasText(search);
    }

    public Boolean permissionCodesEmpty() {
        return CollectionUtils.isEmpty(permissionCodes);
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

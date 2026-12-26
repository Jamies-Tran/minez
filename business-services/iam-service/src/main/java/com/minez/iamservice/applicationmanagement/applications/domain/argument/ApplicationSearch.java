package com.minez.iamservice.applicationmanagement.applications.domain.argument;

import com.minez.corestarter.utils.SorterUtils;
import com.minez.corestarter.utils.StringConvertUtils;
import org.springframework.data.domain.PageRequest;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

public record ApplicationSearch(
        String search,
        Boolean isEnabled,
        List<LocalDateTime> createdAtRange,
        String sorter,
        Integer current,
        Integer pageSize
) {
    public ApplicationSearch {
        search = StringConvertUtils.normalizeWhiteSpace(search);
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
        if (CollectionUtils.isEmpty(createdAtRange)) {
            return null;
        }
        return createdAtRange.getFirst();
    }

    public LocalDateTime createdAtRangeEnd() {
        if (CollectionUtils.isEmpty(createdAtRange)) {
            return null;
        }
        return createdAtRange.getLast();
    }

    public PageRequest pageRequest() {
        return PageRequest.of(current, pageSize, SorterUtils.handleSorter(sorter));
    }
}

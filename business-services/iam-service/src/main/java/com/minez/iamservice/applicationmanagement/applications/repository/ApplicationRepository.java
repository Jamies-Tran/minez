package com.minez.iamservice.applicationmanagement.applications.repository;

import com.minez.iamservice.applicationmanagement.applications.domain.Application;
import com.minez.iamservice.applicationmanagement.applications.domain.argument.ApplicationSearch;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ApplicationRepository {
    ApplicationJpaRepository repository;

    public Boolean existsByApplicationName(String applicationName) {
        return repository.existsByApplicationName(applicationName);
    }

    public Boolean existsByBaseUrl(String baseUrl) {
        return repository.existsByBaseUrl(baseUrl);
    }

    public Boolean existsByApplicationNameAndApplicationUuidNot(String applicationName, UUID applicationUuid) {
        return repository.existsByApplicationNameAndApplicationUuidNot(applicationName, applicationUuid);
    }

    public Boolean existsByBaseUrlAndApplicationUuidNot(String baseUrl, UUID applicationUuid) {
        return repository.existsByBaseUrlAndApplicationUuidNot(baseUrl, applicationUuid);
    }

    public Boolean existsByApplicationUuid(UUID applicationUuid) {
        return repository.existsByApplicationUuid(applicationUuid);
    }

    public Application save(Application application) {
        ApplicationJpaEntity entity = new ApplicationJpaEntity();
        entity.applyDomain(application);
        ApplicationJpaEntity saved =  repository.save(entity);
        return saved.convertDomain();
    }

    public Page<Application> findAll(ApplicationSearch search, PageRequest pageRequest) {
        return repository.findAll(search, pageRequest)
                .map(ApplicationJpaEntity::convertDomain);
    }

    public Optional<Application> findByApplicationUuid(UUID applicationUuid) {
        return repository.findByApplicationUuid(applicationUuid)
                .map(ApplicationJpaEntity::convertDomain);
    }

    public Optional<Application> update(UUID applicationUuid, Application application) {
        Optional<ApplicationJpaEntity> find = repository.findByApplicationUuid(applicationUuid);
        if (find.isEmpty()) {
            return Optional.empty();
        }
        ApplicationJpaEntity entity = find.get();
        entity.applyDomain(application);
        ApplicationJpaEntity saved = repository.save(entity);
        return Optional.of(saved.convertDomain());
    }

    public Optional<Application> enable(UUID applicationUuid) {
        Optional<ApplicationJpaEntity> find = repository.findByApplicationUuid(applicationUuid);
        if (find.isEmpty()) {
            return Optional.empty();
        }
        ApplicationJpaEntity entity = find.get();
        entity.enable();
        ApplicationJpaEntity saved = repository.save(entity);
        return Optional.of(saved.convertDomain());
    }

    public Optional<Application> disable(UUID applicationUuid) {
        Optional<ApplicationJpaEntity> find = repository.findByApplicationUuid(applicationUuid);
        if (find.isEmpty()) {
            return Optional.empty();
        }
        ApplicationJpaEntity entity = find.get();
        entity.disable();
        ApplicationJpaEntity saved = repository.save(entity);
        return Optional.of(saved.convertDomain());
    }

    public void delete(UUID applicationUuid) {
        repository.deleteByApplicationUuid(applicationUuid);
    }
}

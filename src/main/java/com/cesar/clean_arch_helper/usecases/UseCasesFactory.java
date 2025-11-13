package com.cesar.clean_arch_helper.usecases;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Objects;

@Component
@RequiredArgsConstructor
public class UseCasesFactory {

    private final List<UseCase> useCases;

    public UseCase getUseCase(UseCaseUsage usage) {
        return useCases.stream()
                .filter(useCase -> Objects.equals(useCase.getUsage(), usage))
                .findFirst()
                .orElseThrow();
    }

}

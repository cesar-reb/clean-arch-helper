package com.cesar.clean_arch_helper.usecases;

public interface UseCase <IN, OUT> {

    UseCaseUsage getUsage();

    OUT execute(IN input);
}

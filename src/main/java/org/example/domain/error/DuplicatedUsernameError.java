package org.example.domain.error;


import org.example.common.Constantes;

public final class DuplicatedUsernameError extends RuntimeException {
    public DuplicatedUsernameError() {
        super(Constantes.DUPLICATED_USERNAME_ERROR);
    }
}

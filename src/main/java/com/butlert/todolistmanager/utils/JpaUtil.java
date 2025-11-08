package com.butlert.todolistmanager.utils;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public final class JpaUtil {
    private static final EntityManagerFactory EMF = Persistence.createEntityManagerFactory("default");

    private JpaUtil() {

    }

    public static EntityManagerFactory getEmf() {
        return EMF;
    }
}

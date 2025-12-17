package com.example;

import lombok.SneakyThrows;

import java.util.HashMap;
import java.util.Map;

public class ObjectFactory {

    private static ObjectFactory instance = new ObjectFactory();
    private Config config;

    public static ObjectFactory getInstance() {
        return instance;
    }

    private ObjectFactory() {
        config = new JavaConfig("com.example",
                                new HashMap<>(Map.of(Policeman.class, SecondPolicemanImpl.class)));
    }

    @SneakyThrows
    public <T> T createObject(Class<T> clazz) {
        Class<? extends T> implClass = clazz;
        if (implClass.isInterface()) {
            implClass = config.getImplClass(clazz);
        }
        T t = implClass.getDeclaredConstructor().newInstance();
        // todo
        return t;
    }
}

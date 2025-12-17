package com.example;

import lombok.SneakyThrows;

public class ObjectFactory {

    private static ObjectFactory instance = new ObjectFactory();
    private Config config = new JavaConfig("com.example");

    public static ObjectFactory getInstance() {
        return instance;
    }

    public ObjectFactory() {}

    @SneakyThrows
    public <T> T createObject(Class<T> clazz) {
        Class<? extends T> implClass = clazz;
        if (implClass.isInterface()) {
            implClass = config.getImplClass(clazz);
        }
        T t =  implClass.getDeclaredConstructor().newInstance();
        // todo
        return t;
    }
}

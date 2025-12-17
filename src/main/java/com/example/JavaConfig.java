package com.example;

import org.reflections.Reflections;

import java.util.Set;

public class JavaConfig implements Config {

    private Reflections scanner;

    public JavaConfig(String packagePathToScan) {
        this.scanner = new Reflections(packagePathToScan);
    }

    @Override
    public <T> Class<? extends T> getImplClass(Class<T> classToImplement) {
        Set<Class<? extends T>> classes = scanner.getSubTypesOf(classToImplement);
        if (classes.size() != 1) {
            throw new RuntimeException(classToImplement + " has 0 or more than one implementation!");
        }
        return classes.iterator().next();
    }
}

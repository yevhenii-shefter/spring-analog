package com.example;

import org.reflections.Reflections;

import java.util.Map;
import java.util.Set;

public class JavaConfig implements Config {

    private Reflections scanner;
    private Map<Class, Class> interfaceToImplClass;

    public JavaConfig(String packagePathToScan, Map<Class, Class> interfaceToImplClass) {
        this.interfaceToImplClass = interfaceToImplClass;
        this.scanner = new Reflections(packagePathToScan);
    }

    @Override
    public <T> Class<? extends T> getImplClass(Class<T> classToImplement) {
        return interfaceToImplClass.computeIfAbsent(classToImplement, aClass -> {
            Set<Class<? extends T>> classes = scanner.getSubTypesOf(classToImplement);
            if (classes.size() != 1) {
                throw new RuntimeException(
                        classToImplement + " has 0 or more than one implementation! Please update your config."
                );
            }
            return classes.iterator().next();
        });
    }
}

package com.example.petstore;

import com.example.petstore.client.PetApiClient;
import com.example.petstore.config.PetstoreConfig;
import org.junit.jupiter.api.extension.BeforeEachCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.ParameterContext;
import org.junit.jupiter.api.extension.ParameterResolutionException;
import org.junit.jupiter.api.extension.ParameterResolver;
import org.picocontainer.DefaultPicoContainer;
import org.picocontainer.MutablePicoContainer;

public class PicoContainerExtension implements BeforeEachCallback, ParameterResolver {

    private MutablePicoContainer container;

    @Override
    public void beforeEach(ExtensionContext context) {
        container = new DefaultPicoContainer();
        container.addComponent(PetstoreConfig.class);
        container.addComponent(PetApiClient.class);
    }

    @Override
    public boolean supportsParameter(ParameterContext parameterContext, ExtensionContext extensionContext) {
        return container != null
            && container.getComponentAdapter(parameterContext.getParameter().getType()) != null;
    }

    @Override
    public Object resolveParameter(ParameterContext parameterContext, ExtensionContext extensionContext) throws ParameterResolutionException {
        return container.getComponent(parameterContext.getParameter().getType());
    }
}

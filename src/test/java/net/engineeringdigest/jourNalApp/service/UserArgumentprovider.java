package net.engineeringdigest.jourNalApp.service;

import net.engineeringdigest.jourNalApp.Entity.Users;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;

import java.util.stream.Stream;

public class UserArgumentprovider implements ArgumentsProvider{

    @Override
    public Stream<? extends Arguments> provideArguments(ExtensionContext extensionContext) throws Exception {
        return Stream.of(
                Arguments.of(Users.builder().userName("shyam").password("shyam").build()),
                Arguments.of(Users.builder().userName("suraj").password("").build())


        );
    }
}

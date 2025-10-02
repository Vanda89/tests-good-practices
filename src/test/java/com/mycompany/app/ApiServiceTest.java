package com.mycompany.app;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class ApiServiceTest {

    @Mock
    ApiClient mockClient;

    @InjectMocks
    ApiService service;


    @Test
    void shouldReturnDataToUppercase() {
        when(mockClient.getData()).thenReturn("Bienvenue sur le cours de Tests Unitaires et bonnes pratiques!");


        String result = service.fetchUppercasedData();


        assertEquals("BIENVENUE SUR LE COURS DE TESTS UNITAIRES ET BONNES PRATIQUES!", result);
        verify(mockClient, times(1)).getData();
    }

    @Test
    void shouldCallGetDataTwice_whenFetchCalledTwice() {
        when(mockClient.getData()).thenReturn("Bienvenue sur le cours de Tests Unitaires et bonnes pratiques!");

        service.fetchUppercasedData();
        service.fetchUppercasedData();

        verify(mockClient, times(2)).getData();
    }

    @Test
    void shouldReturnTrue_whenDataIsNotNull() {
        when(mockClient.getData()).thenReturn("Data présentes");

        boolean result = service.hasData();

        assertTrue(result);
        verify(mockClient, times(1)).getData();
    }

    @Test
    void shouldReturnFalse_whenDataIsNull() {
        when(mockClient.getData()).thenReturn(null);

        boolean result = service.hasData();

        assertFalse(result);
        verify(mockClient, times(1)).getData();
    }
}

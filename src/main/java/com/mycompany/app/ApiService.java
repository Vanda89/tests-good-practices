package com.mycompany.app;

public class ApiService {
    private final ApiClient apiClient;

    public ApiService(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public String fetchUppercasedData() {
        return apiClient.getData().toUpperCase();
    }

    public boolean hasData() {
        return apiClient.getData() != null;
    }

}

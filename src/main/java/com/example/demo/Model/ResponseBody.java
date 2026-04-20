package com.example.demo.Model;

public class ResponseBody {

    private String webhook;
    private String accessToken;

    public ResponseBody() {}

    public String getWebhook() {
        return webhook;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setWebhook(String webhook) {
        this.webhook = webhook;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }
}
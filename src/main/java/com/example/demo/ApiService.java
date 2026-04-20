package com.example.demo;

import com.example.demo.Model.FinalQuery;
import com.example.demo.Model.RequestBody;
import com.example.demo.Model.ResponseBody;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ApiService {

    public void executeFlow() {

        RestTemplate restTemplate = new RestTemplate();

        String url = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";

        //  Request body
        RequestBody request = new RequestBody(
                "John Doe",
                "REG12347",
                "john@example.com"
        );

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<RequestBody> entity = new HttpEntity<>(request, headers);

        // API CALL
        ResponseEntity<ResponseBody> response = restTemplate.postForEntity(
                url, entity, ResponseBody.class
        );

        ResponseBody responseBody = response.getBody();

        String webhookUrl = responseBody.getWebhook();
        String token = responseBody.getAccessToken();

        System.out.println("Webhook URL: " + webhookUrl);
        System.out.println("Access Token: " + token);

      
        String finalSQLQuery = "SELECT e1.EMP_ID, e1.FIRST_NAME, e1.LAST_NAME, d.DEPARTMENT_NAME, COUNT(e2.EMP_ID) AS YOUNGER_EMPLOYEES_COUNT FROM EMPLOYEE e1 JOIN DEPARTMENT d ON e1.DEPARTMENT = d.DEPARTMENT_ID LEFT JOIN EMPLOYEE e2 ON e1.DEPARTMENT = e2.DEPARTMENT AND e2.DOB > e1.DOB GROUP BY e1.EMP_ID, e1.FIRST_NAME, e1.LAST_NAME, d.DEPARTMENT_NAME ORDER BY e1.EMP_ID DESC;";// CHANGE THIS

        
        sendFinalQuery(webhookUrl, token, finalSQLQuery);
    }

    private void sendFinalQuery(String webhookUrl, String token, String query) {

        RestTemplate restTemplate = new RestTemplate();

        FinalQuery finalQuery = new FinalQuery(query);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        //  JWT TOKEN
        headers.set("Authorization", token);

        HttpEntity<FinalQuery> entity = new HttpEntity<>(finalQuery, headers);

        ResponseEntity<String> response = restTemplate.postForEntity(
                webhookUrl, entity, String.class
        );

        System.out.println("Final Submission Response: " + response.getBody());
    }
}
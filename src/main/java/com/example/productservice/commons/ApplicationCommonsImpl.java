package com.example.productservice.commons;

import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class ApplicationCommonsImpl implements ApplicationCommons
{
    private final RestTemplate restTemplate;
    public ApplicationCommonsImpl(RestTemplate restTemplate)
    {
        this.restTemplate = restTemplate;
    }

    public void validateToken(String token)
    {
        if(token==null || token.isEmpty())
        {
            throw new RuntimeException("Invalid Token:Token is Empty");
        }
        String url="http://UserService/validate";

        HttpHeaders headers = new HttpHeaders();
        headers.set(HttpHeaders.AUTHORIZATION,token);

        HttpEntity<Void> entity = new HttpEntity<>(headers);// Using Void coz we dont have body.

        boolean isValid =restTemplate.postForObject(url,entity,Boolean.class);

        if(Boolean.FALSE.equals(isValid))
        {
            throw new RuntimeException("Invalid Token:Token is Invalid");
        }
    }
}

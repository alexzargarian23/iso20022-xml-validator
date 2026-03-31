package com.example.demo;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.xml.sax.SAXException;
import java.io.IOException;

@RestController
@RequestMapping("api/")
public class FinancialMessageController {

    private final XmlValidatorService xmlValidatorService;

    // Constructor Injection
    public FinancialMessageController(XmlValidatorService xmlValidatorService) {
        this.xmlValidatorService = xmlValidatorService;
    }

    @PostMapping(value = "/financial-message", consumes = MediaType.APPLICATION_XML_VALUE)
    public String receiveMessage(@RequestBody String xmlPayload) {
        try {
            // 1. The Security Check
            xmlValidatorService.validate(xmlPayload);

            // 2. The Success Logic (only runs if validation passes)
            return "You have successfully sent a financial message. Total length: " + xmlPayload.length()
                    + ". The first 50 characters were: " + xmlPayload.substring(0, Math.min(xmlPayload.length(), 50));

        } catch (SAXException | IOException e) {
            // 3. The Magic Moment: Throwing your custom exception from Phase 1
            throw new ValidationException("XML Schema Validation Failed: " + e.getMessage());
        }
    }
}
package com.example.demo;

import org.springframework.stereotype.Service;
import org.xml.sax.SAXException;

import javax.xml.XMLConstants;
import javax.xml.transform.Source;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;
import java.io.IOException;
import java.io.StringReader;
import java.net.URL;

@Service
public class XmlValidatorService  {

    public void validate (String xmlPayload) throws RuntimeException, SAXException, IOException {


        SchemaFactory factory =  SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);

        URL schemaUrl = getClass().getClassLoader().getResource("schemas/pain.001.001.03.xsd");



        if (schemaUrl == null) {
            throw new RuntimeException("Schema could not be found");
        }


        Schema schema = factory.newSchema(schemaUrl);
        Validator validator = schema.newValidator();
        Source source = new StreamSource(new StringReader(xmlPayload));


        validator.validate(source);

    }
}

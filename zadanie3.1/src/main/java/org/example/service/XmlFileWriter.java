package org.example.service;

import java.io.File;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;

public class XmlFileWriter {

    public static boolean write(Object data, String fileName) {
        try {
            JAXBContext context = JAXBContext.newInstance(data.getClass());
            Marshaller marshaller = context.createMarshaller();
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);

            File file = new File(fileName);
            marshaller.marshal(data, file);
            System.out.println("Successfully saved data to: " + file.getAbsolutePath());
            return true;
        } catch (JAXBException ex) {
            ex.printStackTrace();
            return false;
        }
    }
}
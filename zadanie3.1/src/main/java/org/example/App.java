package org.example;

import org.example.model.Observation;
import org.example.model.ObservationList;
import org.example.service.RandomObservation;
import org.example.service.XmlFileWriter;
import org.example.service.XsdFileGenerator;

public class App {

    public static void main(String[] args) {

        System.out.println("--- Generating XSD Schemas ---");
        XsdFileGenerator.generate(Observation.class, ObservationList.class);

        System.out.println("\n--- Generating Single Observation ---");
        Observation observation = RandomObservation.generate();
        XmlFileWriter.write(observation, "observation.xml");
        System.out.println("Generated: " + observation);

        System.out.println("\n--- Generating 1000 Observations ---");
        ObservationList observationList = new ObservationList();
        for (int i = 0; i < 1000; i++) {
            observationList.addObservation(RandomObservation.generate());
        }
        XmlFileWriter.write(observationList, "observations.xml");
        System.out.println("Successfully generated and saved 1000 observations.");
    }
}
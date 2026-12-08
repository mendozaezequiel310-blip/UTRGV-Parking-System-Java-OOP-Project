package edu.utrgv.parking.app;

import edu.utrgv.parking.enforcement.Citation;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class CitationLogger implements LPRScanner.CitationSink {

    private final String citationFile;
    private final String appealFile;

    public CitationLogger() {
        this("citations.csv", "appeals.csv");
    }

    public CitationLogger(String citationFile, String appealFile) {
        this.citationFile = citationFile;
        this.appealFile = appealFile;

        initializeFile(citationFile,
                "CitationID,LicensePlate,Lot,Violation,Fine,Date,BootFlagged");

        initializeFile(appealFile,
                "LicensePlate,Reason,Status");
    }

    private void initializeFile(String fileName, String header) {
        try {
            Path path = Paths.get(fileName);

            if (!Files.exists(path) || Files.size(path) == 0) {
                try (PrintWriter writer = new PrintWriter(
                        new FileWriter(fileName))) {
                    writer.println(header);
                }
            }
        } catch (IOException e) {
            System.out.println("File initialization error: " + e.getMessage());
        }
    }

    @Override
    public void log(Citation citation) {

        try (PrintWriter writer = new PrintWriter(
                new FileWriter(citationFile, true))) {

            writer.println(
                    csv(citation.getCitationId()) + "," +
                    csv(citation.getLicensePlate()) + "," +
                    csv(citation.getLotName()) + "," +
                    csv(citation.getViolationType()) + "," +
                    citation.getFineAmount() + "," +
                    csv(citation.getIssuedAt().toString()) + "," +
                    citation.isBootFlagged()
            );

            System.out.println("[LOGGER] Citation saved to CSV.");

        } catch (IOException e) {
            System.out.println("Citation logging error: " + e.getMessage());
        }
    }

    public List<String[]> getAllCitations() {
        return readCSV(citationFile);
    }

    public List<String[]> getCitationsByPlate(String plate) {

        List<String[]> results = new ArrayList<>();

        for (String[] row : getAllCitations()) {
            if (row.length >= 7 &&
                    row[1].equalsIgnoreCase(plate)) {
                results.add(row);
            }
        }

        return results;
    }

    public void logAppeal(String plate, String reason) {

        try (PrintWriter writer = new PrintWriter(
                new FileWriter(appealFile, true))) {

            writer.println(
                    csv(plate) + "," +
                    csv(reason) + "," +
                    csv("Pending Review")
            );

            System.out.println("[LOGGER] Appeal saved successfully.");

        } catch (IOException e) {
            System.out.println("Appeal logging error: " + e.getMessage());
        }
    }

    private List<String[]> readCSV(String fileName) {

        List<String[]> records = new ArrayList<>();

        try (BufferedReader reader =
                new BufferedReader(new FileReader(fileName))) {

            String line;
            boolean header = true;

            while ((line = reader.readLine()) != null) {

                if (header) {
                    header = false;
                    continue;
                }

                records.add(parseCSV(line));
            }

        } catch (IOException e) {
            System.out.println("File reading error: " + e.getMessage());
        }

        return records;
    }

    private String csv(String value) {
        return "\"" + value.replace("\"", "\"\"") + "\"";
    }

    private String[] parseCSV(String line) {

        List<String> values = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean insideQuotes = false;

        for (int i = 0; i < line.length(); i++) {

            char c = line.charAt(i);

            if (c == '"') {

                if (insideQuotes && i + 1 < line.length()
                        && line.charAt(i + 1) == '"') {
                    current.append('"');
                    i++;
                } else {
                    insideQuotes = !insideQuotes;
                }

            } else if (c == ',' && !insideQuotes) {

                values.add(current.toString());
                current.setLength(0);

            } else {
                current.append(c);
            }
        }

        values.add(current.toString());

        return values.toArray(new String[0]);
    }
}
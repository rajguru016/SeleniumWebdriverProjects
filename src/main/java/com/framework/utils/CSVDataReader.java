package com.framework.utils;

import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;
import com.opencsv.exceptions.CsvException;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * What it does: Reads CSV files from the test resources folder and 
 * returns the data as a 2D array that TestNG DataProviders can use directly.
 * 
 * Reads CSV test data files from src/test/resources/
 *
 * Convention:
 *   - Row 0 is always the header row (column names) — it is skipped automatically
 *   - Remaining rows are the actual data
 *   - Files must be placed in src/test/resources/testdata/
 */
public final class CSVDataReader {

    private CSVDataReader() {}

    /**
     * Reads all data rows from a CSV file (skips the header row at index 0).
     * Returns an Object[][] ready to use in a TestNG @DataProvider.
     *
     * @param classpathResource e.g. "testdata/login_data.csv"
     * @return 2D array where each entry is a String[] of column values
     */
    public static Object[][] readAll(String classpathResource) {
        List<String[]> allRows = readRows(classpathResource);
        // Skip row 0 (header)
        Object[][] data = new Object[allRows.size() - 1][];
        for (int i = 1; i < allRows.size(); i++) {
            data[i - 1] = allRows.get(i);
        }
        return data;
    }

    /**
     * Reads all rows including the header.
     */
    public static List<String[]> readRows(String classpathResource) {
        InputStream is = CSVDataReader.class
                .getClassLoader()
                .getResourceAsStream(classpathResource);
        if (is == null) {
            throw new RuntimeException(
                "CSV file not found on classpath: " + classpathResource +
                "\nMake sure the file is in src/test/resources/");
        }
        try (CSVReader reader = new CSVReaderBuilder(
                new InputStreamReader(is, StandardCharsets.UTF_8)).build()) {
            return reader.readAll();
        } catch (IOException | CsvException e) {
            throw new RuntimeException("Failed to read CSV: " + classpathResource, e);
        }
    }
}
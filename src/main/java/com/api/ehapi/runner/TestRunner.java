package com.api.ehapi.runner;

import org.testng.TestNG;
import org.testng.xml.SuiteXmlParser;
import org.testng.xml.XmlSuite;

import java.io.InputStream;
import java.util.Collections;

/**
 * A pure TestNG executor.
 * It is now decoupled from the file loading mechanism by accepting an InputStream.
 */
public class TestRunner implements Runnable {

    private final InputStream suiteInputStream;
    private final String suiteName;

    /**
     * Constructor that accepts an InputStream containing the TestNG suite configuration.
     * @param suiteInputStream The input stream of the suite file.
     * @param suiteName The name of the suite to be displayed in logs, e.g., "testng.xml".
     */
    public TestRunner(InputStream suiteInputStream, String suiteName) {
        this.suiteInputStream = suiteInputStream;
        this.suiteName = suiteName;
    }

    @Override
    public void run() {
        try {
            // 1. Check if the input stream is valid.
            if (this.suiteInputStream == null) {
                System.err.println("FATAL ERROR: The provided suite InputStream is null.");
                return;
            }

            // 2. Use TestNG's parser to parse the input stream.
            SuiteXmlParser parser = new SuiteXmlParser();
            XmlSuite suite = parser.parse(this.suiteName, this.suiteInputStream, true);

            // 3. Create a TestNG instance and run the parsed suite.
            TestNG testNG = new TestNG();
            testNG.setXmlSuites(Collections.singletonList(suite));

            System.out.println("TestRunner: Starting TestNG execution with suite: " + this.suiteName);
            testNG.run();
            System.out.println("TestRunner: TestNG execution finished.");

        } catch (Exception e) {
            System.err.println("TestRunner: An error occurred during TestNG setup or execution.");
            e.printStackTrace();
        }
    }
}

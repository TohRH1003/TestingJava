package my.edu.utar;

import static org.junit.Assert.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.junit.runner.RunWith;

import junitparams.JUnitParamsRunner;
import junitparams.Parameters;

@RunWith(JUnitParamsRunner.class)
public class BasicClassTestV2 {

    private static List<String[]> linesRead = new ArrayList<String[]>();
    BasicClass bc = new BasicClass();
    private static int count = 0;
    private int[] strLimit = {2,5,4};

    @BeforeClass
    public static void setup() {

        String fileName = "values.txt";
        Scanner inputStream = null;
        System.out.println("The file " + fileName + "\ncontains the following lines:\n");

        try {
            inputStream = new Scanner(new File(fileName));
        }

        catch (FileNotFoundException e) {
            System.out.println("Error opening the file " + fileName);
            System.exit(0);
        }

        while (inputStream.hasNextLine()) {
            String singleLine = inputStream.nextLine();
            String[] tokens = singleLine.split(" ");
            linesRead.add(tokens);
        }

        int lineNum = 1;
        for (String[] strArray : linesRead) {
            System.out.print("Line " + lineNum + " : ");
            for (int i = 0; i < strArray.length; i++)
                System.out.print(strArray[i] + " ");
            lineNum++;
            System.out.println();
        }

        inputStream.close();
    }

    @Before
    public void initialize() {
        bc = new BasicClass();
        bc.initializeList();
        bc.setStrLimit(strLimit[count]);
        bc.addStringsToList(linesRead.get(count));

        System.out.println("Run for " + count);
    }

    @Test
    @Parameters(method = "getStringArray")
    public void getArrayListTest(String[] expectedResult) {

        assertArrayEquals(expectedResult, bc.getArrayList());
    }

    @Test
    @Parameters(method = "getLengths")
    public void getTotalStringLengthTest( int length) {

        assertEquals(length, bc.getTotalStringLength());
    }

    @After
    public void increment() {
        System.out.println("End for " + count);
        count++;
        if (count >= linesRead.size()) {
            count = 0;
        }
    }

    @AfterClass
    public static void last() {
        System.out.println("Hello world the result");
    }

    private Object[] getStringArray(){
        String[] str1 = { "cat", "dog", "mouse" };
        String[] str2 = {  "monkey", "elephant" };
        String[] str3 = { "zebra", "donkey" };

        ArrayList<String[]> list = new ArrayList<>();
        list.add(str1);
        list.add(str2);
        list.add(str3);

        return new Object[]{
            new Object[]{ list.get(0)},
            new Object[]{ list.get(1)},
            new Object[]{ list.get(2)}
        };
    }

    private Object[] getLengths() {
        

        return new Object[] {
                new Object[] { 11},
                new Object[] { 14},
                new Object[] { 11 }
        };
    }

}

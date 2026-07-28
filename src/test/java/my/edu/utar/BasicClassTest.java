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


public class BasicClassTest {

    private static List<String[]> linesRead = new ArrayList<String[]>();
    BasicClass bc = new BasicClass();
    private static int count = 0;

    @BeforeClass
    public static void setup(){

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
    public void initialize(){
        bc = new BasicClass();
        bc.initializeList();
        bc.setStrLimit(0);
        bc.addStringsToList(linesRead.get(count));

        System.out.println("Run for " + count);
    }

    @Test
    public void getArrayListTest(){
        String[] str1 = {"cat", "dog", "mouse","1", "2", "3"};
        String[] str2 = { "3", "4", "5", "monkey", "elephant" };
        String[] str3 = { "zebra", "10", "100", "donkey" };
        ArrayList<String[]> list = new ArrayList<>();
        list.add(str1);
        list.add(str2);
        list.add(str3);

        for(int i=0;i<3;i++){
            
        }
        assertArrayEquals(list.get(count), bc.getArrayList());
    }

    @Test
    public void getTotalStringLengthTest(){
        int[] lengths = {14,17,16};

        assertEquals(lengths[count], bc.getTotalStringLength());
    }

    @After
    public void increment(){
        System.out.println("End for " + count);
        count++;
        if (count >= linesRead.size()) {
            count = 0;
        }
    }

    @AfterClass
    public static void last(){
        System.out.println("Hello world the result");
    }
}

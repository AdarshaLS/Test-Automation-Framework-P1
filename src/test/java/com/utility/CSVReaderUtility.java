package com.utility;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;
import com.ui.pojo.User;

public class CSVReaderUtility {

	public static Iterator<User> readCSVFile(String fileName)  {
		
		File csvFile = new File(System.getProperty("user.dir")+"\\testData\\"+fileName);
		FileReader fileReader ;
		CSVReader csvReader; 
		String [] line;
		ArrayList<User> userList =null;
		User userData;
		
		try {
			fileReader = new FileReader(csvFile);
			csvReader = new CSVReader(fileReader);
			csvReader.readNext(); //Reading the col Names-- Row 1
			
			//reaList<A>t return you null
			userList = new ArrayList<User>();
			while((line = csvReader.readNext())!=null)
			{
				userData = new User(line[0],line[1]);
				userList.add(userData);
			}
			
		/*	for(User user:userList)
			{
				System.out.println(user);
			}            */
						//System.out.println(Arrays.toString(data));
		} catch (FileNotFoundException e) {			
			e.printStackTrace();
		}		
		 catch (CsvValidationException | IOException e) {
			e.printStackTrace();
		}
		
		return userList.iterator();
	}	

}

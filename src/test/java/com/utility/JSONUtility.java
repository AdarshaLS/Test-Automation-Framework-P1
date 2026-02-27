package com.utility;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import com.constants.Env;
import com.google.gson.Gson;
import com.ui.pojo.Config;
import com.ui.pojo.Environment;

public class JSONUtility {

	public static Environment readJSON(Env env) {
		
		Gson gson = new Gson();
		File jsonFile = new File(System.getProperty("user.dir")+"\\config\\config.json");
		FileReader filReader = null;
		try {
			filReader = new FileReader(jsonFile);
		} catch (FileNotFoundException e) {			
			e.printStackTrace();
		}
		Config config=gson.fromJson(filReader, Config.class);
		Environment environment = config.getEnvironments().get("QA");
		return environment;
	}

}

package RachanaAnoop.data;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;

import com.fasterxml.jackson.databind.ObjectMapper;

//import net.bytebuddy.jar.asm.TypeReference;
import com.fasterxml.jackson.core.type.TypeReference;
public class DataReader {

	public List<HashMap<String, String>> getJsonDataToMap() throws IOException
	{
		//read json to string
		String jsonContent= FileUtils.readFileToString(new File(System.getProperty("user.dir")
				                    +"//src//test//java//RachanaAnoop//data//StandAlone.json"), StandardCharsets.UTF_8);
		
	   //convert string to hashmap
		ObjectMapper mapper= new ObjectMapper();
		
		List<HashMap<String,String>> data =	mapper.readValue(jsonContent, new TypeReference<List<HashMap<String,String>>>(){});		
		
		return data;
		
	}
	
}

package cerial;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import com.fasterxml.jackson.databind.ObjectMapper;

public class Cerial {

	public static void main(String[] args) throws IOException {
		// load a json file
		String json = Files.readString(Path.of("widget.json"));

		ObjectMapper mapper = new ObjectMapper();

		int total = 0;
		Image image = mapper.readValue(json, Image.class);
	}
}

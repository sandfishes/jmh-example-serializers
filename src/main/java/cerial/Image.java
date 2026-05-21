package cerial;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Image {
	@JsonProperty
	private String src;

	@JsonProperty
	private String name;

	@JsonProperty
	private int hOffset;

	@JsonProperty
	private int vOffset;

	@JsonProperty
	private String alignment;
}
package cerial;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;
import org.openjdk.jmh.annotations.*;
import org.openjdk.jmh.infra.Blackhole;

import java.io.IOException;

@State(Scope.Benchmark)
public class CerialBenchmark {

    String json;
    ObjectMapper mapper;
    private Gson gson;
    private JsonAdapter<Image> moshiAdapter;

    @Setup(Level.Trial)
    public void setup() throws IOException {
        mapper = new ObjectMapper();
        gson = new Gson();
        Moshi moshi = new Moshi.Builder().build();
        moshiAdapter = moshi.adapter(Image.class);

        try (var stream = CerialBenchmark.class
                .getClassLoader()
                .getResourceAsStream("image.json")) {

            if (stream == null) {
                throw new IllegalStateException("widget.json not found in classpath");
            }

            json = new String(stream.readAllBytes());
        }
    }

    public CerialBenchmark() {
    }

    @Benchmark
    public void jackson(Blackhole bh) throws JsonProcessingException {
        Image img = mapper.readValue(json, Image.class);
        bh.consume(img);
    }

    @Benchmark
    public void gson(Blackhole bh) {
        Image img = gson.fromJson(json, Image.class);
        bh.consume(img);
    }

    @Benchmark
    public void moshi(Blackhole bh) throws IOException {
        Image img = moshiAdapter.fromJson(json);
        bh.consume(img);
    }
}
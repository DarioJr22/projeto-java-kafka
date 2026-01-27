package ecommerce;

import com.google.gson.Gson;
import org.apache.kafka.common.serialization.Serializer;

import java.nio.charset.StandardCharsets;

public class GsonSerializer<T> implements Serializer<T> {
    private final Gson gson = new Gson();

    @Override
    public byte[] serialize(String s, T object){
        return gson.toJson(object).getBytes(StandardCharsets.UTF_8);
    };



}

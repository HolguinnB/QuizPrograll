package com.edu.uptc.persistence;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.time.LocalDate;

public class LocalDateAdapter extends TypeAdapter<LocalDate> {
    @Override
    public void write(JsonWriter jsonWriter, LocalDate localDate) throws IOException {
        jsonWriter.value(localDate != null ? localDate.toString() : null);
    }

    @Override
    public LocalDate read(JsonReader jsonReader) throws IOException {
        String dateString = jsonReader.nextString();
        return dateString != null ? LocalDate.parse(dateString) : null;
    }
}

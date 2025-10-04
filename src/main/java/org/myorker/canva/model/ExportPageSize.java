

package org.myorker.canva.model;

import java.io.IOException;
import com.google.gson.TypeAdapter;
import com.google.gson.JsonElement;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

/**
 * The paper size of the export PDF file. The &#x60;size&#x60; attribute is only supported for Documents (Canva Docs).
 */
@JsonAdapter(ExportPageSize.Adapter.class)
public enum ExportPageSize {
  
  A4("a4"),
  
  A3("a3"),
  
  LETTER("letter"),
  
  LEGAL("legal");

  private String value;

  ExportPageSize(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static ExportPageSize fromValue(String value) {
    for (ExportPageSize b : ExportPageSize.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }

  public static class Adapter extends TypeAdapter<ExportPageSize> {
    @Override
    public void write(final JsonWriter jsonWriter, final ExportPageSize enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public ExportPageSize read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return ExportPageSize.fromValue(value);
    }
  }

  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    ExportPageSize.fromValue(value);
  }
}


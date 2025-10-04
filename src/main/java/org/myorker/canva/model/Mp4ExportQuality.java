

package org.myorker.canva.model;

import java.io.IOException;
import com.google.gson.TypeAdapter;
import com.google.gson.JsonElement;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

/**
 * The orientation and resolution of the exported video. Orientation is either &#x60;horizontal&#x60; or &#x60;vertical&#x60;, and resolution is one of &#x60;480p&#x60;, &#x60;720p&#x60;, &#x60;1080p&#x60; or &#x60;4k&#x60;.
 */
@JsonAdapter(Mp4ExportQuality.Adapter.class)
public enum Mp4ExportQuality {
  
  HORIZONTAL_480P("horizontal_480p"),
  
  HORIZONTAL_720P("horizontal_720p"),
  
  HORIZONTAL_1080P("horizontal_1080p"),
  
  HORIZONTAL_4K("horizontal_4k"),
  
  VERTICAL_480P("vertical_480p"),
  
  VERTICAL_720P("vertical_720p"),
  
  VERTICAL_1080P("vertical_1080p"),
  
  VERTICAL_4K("vertical_4k");

  private String value;

  Mp4ExportQuality(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static Mp4ExportQuality fromValue(String value) {
    for (Mp4ExportQuality b : Mp4ExportQuality.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }

  public static class Adapter extends TypeAdapter<Mp4ExportQuality> {
    @Override
    public void write(final JsonWriter jsonWriter, final Mp4ExportQuality enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public Mp4ExportQuality read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return Mp4ExportQuality.fromValue(value);
    }
  }

  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    Mp4ExportQuality.fromValue(value);
  }
}


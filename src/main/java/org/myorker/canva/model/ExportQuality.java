

package org.myorker.canva.model;

import java.io.IOException;
import com.google.gson.TypeAdapter;
import com.google.gson.JsonElement;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

/**
 * Specifies the export quality of the design.
 */
@JsonAdapter(ExportQuality.Adapter.class)
public enum ExportQuality {
  
  /**
   * Regular quality export.
   */
  REGULAR("regular"),
  
  /**
   * Premium quality export.

NOTE: A &#x60;pro&#x60; export might fail if the design contains [premium elements](https://www.canva.com/help/premium-elements/) and the calling user either hasn&#39;t purchased the elements or isn&#39;t on a Canva plan (such as Canva Pro) that has premium features.
   */
  PRO("pro");

  private String value;

  ExportQuality(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static ExportQuality fromValue(String value) {
    for (ExportQuality b : ExportQuality.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }

  public static class Adapter extends TypeAdapter<ExportQuality> {
    @Override
    public void write(final JsonWriter jsonWriter, final ExportQuality enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public ExportQuality read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return ExportQuality.fromValue(value);
    }
  }

  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    ExportQuality.fromValue(value);
  }
}




package org.myorker.canva.model;

import java.io.IOException;
import com.google.gson.TypeAdapter;
import com.google.gson.JsonElement;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

/**
 * The export status of the job. A newly created job will be &#x60;in_progress&#x60; and will eventually become &#x60;success&#x60; or &#x60;failed&#x60;.
 */
@JsonAdapter(DesignExportStatus.Adapter.class)
public enum DesignExportStatus {
  
  FAILED("failed"),
  
  IN_PROGRESS("in_progress"),
  
  SUCCESS("success");

  private String value;

  DesignExportStatus(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static DesignExportStatus fromValue(String value) {
    for (DesignExportStatus b : DesignExportStatus.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }

  public static class Adapter extends TypeAdapter<DesignExportStatus> {
    @Override
    public void write(final JsonWriter jsonWriter, final DesignExportStatus enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public DesignExportStatus read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return DesignExportStatus.fromValue(value);
    }
  }

  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    DesignExportStatus.fromValue(value);
  }
}


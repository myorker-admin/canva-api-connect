

package org.myorker.canva.model;

import java.io.IOException;
import com.google.gson.TypeAdapter;
import com.google.gson.JsonElement;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

/**
 * Status of the design resize job.
 */
@JsonAdapter(DesignResizeStatus.Adapter.class)
public enum DesignResizeStatus {
  
  IN_PROGRESS("in_progress"),
  
  SUCCESS("success"),
  
  FAILED("failed");

  private String value;

  DesignResizeStatus(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static DesignResizeStatus fromValue(String value) {
    for (DesignResizeStatus b : DesignResizeStatus.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }

  public static class Adapter extends TypeAdapter<DesignResizeStatus> {
    @Override
    public void write(final JsonWriter jsonWriter, final DesignResizeStatus enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public DesignResizeStatus read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return DesignResizeStatus.fromValue(value);
    }
  }

  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    DesignResizeStatus.fromValue(value);
  }
}


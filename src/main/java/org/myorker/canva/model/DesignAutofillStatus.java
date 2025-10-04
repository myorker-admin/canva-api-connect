

package org.myorker.canva.model;

import java.io.IOException;
import com.google.gson.TypeAdapter;
import com.google.gson.JsonElement;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

/**
 * Status of the design autofill job.
 */
@JsonAdapter(DesignAutofillStatus.Adapter.class)
public enum DesignAutofillStatus {
  
  IN_PROGRESS("in_progress"),
  
  SUCCESS("success"),
  
  FAILED("failed");

  private String value;

  DesignAutofillStatus(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static DesignAutofillStatus fromValue(String value) {
    for (DesignAutofillStatus b : DesignAutofillStatus.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }

  public static class Adapter extends TypeAdapter<DesignAutofillStatus> {
    @Override
    public void write(final JsonWriter jsonWriter, final DesignAutofillStatus enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public DesignAutofillStatus read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return DesignAutofillStatus.fromValue(value);
    }
  }

  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    DesignAutofillStatus.fromValue(value);
  }
}


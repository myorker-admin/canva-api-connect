

package org.myorker.canva.model;

import java.io.IOException;
import com.google.gson.TypeAdapter;
import com.google.gson.JsonElement;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

/**
 * Gets or Sets AutofillErrorCode
 */
@JsonAdapter(AutofillErrorCode.Adapter.class)
public enum AutofillErrorCode {
  
  AUTOFILL_ERROR("autofill_error"),
  
  THUMBNAIL_GENERATION_ERROR("thumbnail_generation_error"),
  
  CREATE_DESIGN_ERROR("create_design_error");

  private String value;

  AutofillErrorCode(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static AutofillErrorCode fromValue(String value) {
    for (AutofillErrorCode b : AutofillErrorCode.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }

  public static class Adapter extends TypeAdapter<AutofillErrorCode> {
    @Override
    public void write(final JsonWriter jsonWriter, final AutofillErrorCode enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public AutofillErrorCode read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return AutofillErrorCode.fromValue(value);
    }
  }

  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    AutofillErrorCode.fromValue(value);
  }
}


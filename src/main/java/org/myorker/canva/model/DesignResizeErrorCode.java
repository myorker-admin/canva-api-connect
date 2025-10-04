

package org.myorker.canva.model;

import java.io.IOException;
import com.google.gson.TypeAdapter;
import com.google.gson.JsonElement;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

/**
 * Gets or Sets DesignResizeErrorCode
 */
@JsonAdapter(DesignResizeErrorCode.Adapter.class)
public enum DesignResizeErrorCode {
  
  THUMBNAIL_GENERATION_ERROR("thumbnail_generation_error"),
  
  DESIGN_RESIZE_ERROR("design_resize_error"),
  
  CREATE_DESIGN_ERROR("create_design_error"),
  
  TRIAL_QUOTA_EXCEEDED("trial_quota_exceeded");

  private String value;

  DesignResizeErrorCode(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static DesignResizeErrorCode fromValue(String value) {
    for (DesignResizeErrorCode b : DesignResizeErrorCode.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }

  public static class Adapter extends TypeAdapter<DesignResizeErrorCode> {
    @Override
    public void write(final JsonWriter jsonWriter, final DesignResizeErrorCode enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public DesignResizeErrorCode read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return DesignResizeErrorCode.fromValue(value);
    }
  }

  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    DesignResizeErrorCode.fromValue(value);
  }
}


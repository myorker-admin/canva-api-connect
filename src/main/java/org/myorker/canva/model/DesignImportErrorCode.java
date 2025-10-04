

package org.myorker.canva.model;

import java.io.IOException;
import com.google.gson.TypeAdapter;
import com.google.gson.JsonElement;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

/**
 * A short string about why the import failed. This field can be used to handle errors programmatically.
 */
@JsonAdapter(DesignImportErrorCode.Adapter.class)
public enum DesignImportErrorCode {
  
  DESIGN_CREATION_THROTTLED("design_creation_throttled"),
  
  DESIGN_IMPORT_THROTTLED("design_import_throttled"),
  
  DUPLICATE_IMPORT("duplicate_import"),
  
  INTERNAL_ERROR("internal_error"),
  
  INVALID_FILE("invalid_file"),
  
  FETCH_FAILED("fetch_failed");

  private String value;

  DesignImportErrorCode(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static DesignImportErrorCode fromValue(String value) {
    for (DesignImportErrorCode b : DesignImportErrorCode.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }

  public static class Adapter extends TypeAdapter<DesignImportErrorCode> {
    @Override
    public void write(final JsonWriter jsonWriter, final DesignImportErrorCode enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public DesignImportErrorCode read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return DesignImportErrorCode.fromValue(value);
    }
  }

  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    DesignImportErrorCode.fromValue(value);
  }
}


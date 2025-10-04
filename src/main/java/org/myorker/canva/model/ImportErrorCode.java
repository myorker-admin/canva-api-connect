

package org.myorker.canva.model;

import java.io.IOException;
import com.google.gson.TypeAdapter;
import com.google.gson.JsonElement;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

/**
 * A short string indicating why the upload failed. This field can be used to handle errors programmatically. 
 */
@JsonAdapter(ImportErrorCode.Adapter.class)
public enum ImportErrorCode {
  
  FILE_TOO_BIG("file_too_big"),
  
  IMPORT_FAILED("import_failed");

  private String value;

  ImportErrorCode(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static ImportErrorCode fromValue(String value) {
    for (ImportErrorCode b : ImportErrorCode.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }

  public static class Adapter extends TypeAdapter<ImportErrorCode> {
    @Override
    public void write(final JsonWriter jsonWriter, final ImportErrorCode enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public ImportErrorCode read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return ImportErrorCode.fromValue(value);
    }
  }

  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    ImportErrorCode.fromValue(value);
  }
}


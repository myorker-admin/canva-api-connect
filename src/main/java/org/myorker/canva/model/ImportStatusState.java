

package org.myorker.canva.model;

import java.io.IOException;
import com.google.gson.TypeAdapter;
import com.google.gson.JsonElement;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

/**
 * State of the import job for an uploaded asset.
 */
@JsonAdapter(ImportStatusState.Adapter.class)
public enum ImportStatusState {
  
  FAILED("failed"),
  
  IN_PROGRESS("in_progress"),
  
  SUCCESS("success");

  private String value;

  ImportStatusState(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static ImportStatusState fromValue(String value) {
    for (ImportStatusState b : ImportStatusState.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }

  public static class Adapter extends TypeAdapter<ImportStatusState> {
    @Override
    public void write(final JsonWriter jsonWriter, final ImportStatusState enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public ImportStatusState read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return ImportStatusState.fromValue(value);
    }
  }

  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    ImportStatusState.fromValue(value);
  }
}


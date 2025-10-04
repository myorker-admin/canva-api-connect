

package org.myorker.canva.model;

import java.io.IOException;
import com.google.gson.TypeAdapter;
import com.google.gson.JsonElement;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

/**
 * Gets or Sets FolderItemType
 */
@JsonAdapter(FolderItemType.Adapter.class)
public enum FolderItemType {
  
  DESIGN("design"),
  
  FOLDER("folder"),
  
  IMAGE("image");

  private String value;

  FolderItemType(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static FolderItemType fromValue(String value) {
    for (FolderItemType b : FolderItemType.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }

  public static class Adapter extends TypeAdapter<FolderItemType> {
    @Override
    public void write(final JsonWriter jsonWriter, final FolderItemType enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public FolderItemType read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return FolderItemType.fromValue(value);
    }
  }

  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    FolderItemType.fromValue(value);
  }
}


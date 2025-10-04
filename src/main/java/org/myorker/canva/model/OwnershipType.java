

package org.myorker.canva.model;

import java.io.IOException;
import com.google.gson.TypeAdapter;
import com.google.gson.JsonElement;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

/**
 * Gets or Sets OwnershipType
 */
@JsonAdapter(OwnershipType.Adapter.class)
public enum OwnershipType {
  
  /**
   * Owned by and shared with the user.
   */
  ANY("any"),
  
  /**
   * Owned by the user.
   */
  OWNED("owned"),
  
  /**
   * Shared with the user.
   */
  SHARED("shared");

  private String value;

  OwnershipType(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static OwnershipType fromValue(String value) {
    for (OwnershipType b : OwnershipType.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }

  public static class Adapter extends TypeAdapter<OwnershipType> {
    @Override
    public void write(final JsonWriter jsonWriter, final OwnershipType enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public OwnershipType read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return OwnershipType.fromValue(value);
    }
  }

  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    OwnershipType.fromValue(value);
  }
}


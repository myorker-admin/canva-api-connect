

package org.myorker.canva.model;

import java.io.IOException;
import com.google.gson.TypeAdapter;
import com.google.gson.JsonElement;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

/**
 * Gets or Sets SortByType
 */
@JsonAdapter(SortByType.Adapter.class)
public enum SortByType {
  
  /**
   * Sort results using a relevance algorithm.
   */
  RELEVANCE("relevance"),
  
  /**
   * Sort results by the date last modified in descending order.
   */
  MODIFIED_DESCENDING("modified_descending"),
  
  /**
   * Sort results by the date last modified in ascending order.
   */
  MODIFIED_ASCENDING("modified_ascending"),
  
  /**
   * Sort results by title in descending order.
   */
  TITLE_DESCENDING("title_descending"),
  
  /**
   * Sort results by title in ascending order
   */
  TITLE_ASCENDING("title_ascending");

  private String value;

  SortByType(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static SortByType fromValue(String value) {
    for (SortByType b : SortByType.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }

  public static class Adapter extends TypeAdapter<SortByType> {
    @Override
    public void write(final JsonWriter jsonWriter, final SortByType enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public SortByType read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return SortByType.fromValue(value);
    }
  }

  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    SortByType.fromValue(value);
  }
}


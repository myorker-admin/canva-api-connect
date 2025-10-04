

package org.myorker.canva.model;

import java.io.IOException;
import com.google.gson.TypeAdapter;
import com.google.gson.JsonElement;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

/**
 * Gets or Sets DatasetFilter
 */
@JsonAdapter(DatasetFilter.Adapter.class)
public enum DatasetFilter {
  
  /**
   * Brand templates with and without dataset definitions.
   */
  ANY("any"),
  
  /**
   * Brand templates with one or more data fields defined.
   */
  NON_EMPTY("non_empty");

  private String value;

  DatasetFilter(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static DatasetFilter fromValue(String value) {
    for (DatasetFilter b : DatasetFilter.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }

  public static class Adapter extends TypeAdapter<DatasetFilter> {
    @Override
    public void write(final JsonWriter jsonWriter, final DatasetFilter enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public DatasetFilter read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return DatasetFilter.fromValue(value);
    }
  }

  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    DatasetFilter.fromValue(value);
  }
}


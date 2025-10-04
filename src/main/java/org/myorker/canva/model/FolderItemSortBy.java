

package org.myorker.canva.model;

import java.io.IOException;
import com.google.gson.TypeAdapter;
import com.google.gson.JsonElement;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

/**
 * Gets or Sets FolderItemSortBy
 */
@JsonAdapter(FolderItemSortBy.Adapter.class)
public enum FolderItemSortBy {
  
  /**
   * Sort results by creation date, in ascending order.
   */
  CREATED_ASCENDING("created_ascending"),
  
  /**
   * Sort results by creation date, in descending order.
   */
  CREATED_DESCENDING("created_descending"),
  
  /**
   * Sort results by the last modified date, in ascending order.
   */
  MODIFIED_ASCENDING("modified_ascending"),
  
  /**
   * Sort results by the last modified date, in descending order.
   */
  MODIFIED_DESCENDING("modified_descending"),
  
  /**
   * Sort results by title, in ascending order. The title is either the &#x60;name&#x60; field for a folder or asset, or the &#x60;title&#x60; field for a design.
   */
  TITLE_ASCENDING("title_ascending"),
  
  /**
   * Sort results by title, in descending order. The title is either the &#x60;name&#x60; field for a folder or asset, or the &#x60;title&#x60; field for a design.
   */
  TITLE_DESCENDING("title_descending");

  private String value;

  FolderItemSortBy(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static FolderItemSortBy fromValue(String value) {
    for (FolderItemSortBy b : FolderItemSortBy.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }

  public static class Adapter extends TypeAdapter<FolderItemSortBy> {
    @Override
    public void write(final JsonWriter jsonWriter, final FolderItemSortBy enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public FolderItemSortBy read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return FolderItemSortBy.fromValue(value);
    }
  }

  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    FolderItemSortBy.fromValue(value);
  }
}


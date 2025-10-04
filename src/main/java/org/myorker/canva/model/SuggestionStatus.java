

package org.myorker.canva.model;

import java.io.IOException;
import com.google.gson.TypeAdapter;
import com.google.gson.JsonElement;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

/**
 * The current status of the suggestion.
 */
@JsonAdapter(SuggestionStatus.Adapter.class)
public enum SuggestionStatus {
  
  /**
   * A suggestion was made, but it hasn&#39;t been accepted or rejected yet.
   */
  OPEN("open"),
  
  /**
   * A suggestion was accepted and applied to the design.
   */
  ACCEPTED("accepted"),
  
  /**
   * A suggestion was rejected and not applied to the design.
   */
  REJECTED("rejected");

  private String value;

  SuggestionStatus(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static SuggestionStatus fromValue(String value) {
    for (SuggestionStatus b : SuggestionStatus.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }

  public static class Adapter extends TypeAdapter<SuggestionStatus> {
    @Override
    public void write(final JsonWriter jsonWriter, final SuggestionStatus enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public SuggestionStatus read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return SuggestionStatus.fromValue(value);
    }
  }

  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    SuggestionStatus.fromValue(value);
  }
}


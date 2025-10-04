

package org.myorker.canva.model;

import java.io.IOException;
import com.google.gson.TypeAdapter;
import com.google.gson.JsonElement;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

/**
 * The suggested format change.
 */
@JsonAdapter(SuggestionFormat.Adapter.class)
public enum SuggestionFormat {
  
  FONT_FAMILY("font_family"),
  
  FONT_SIZE("font_size"),
  
  FONT_WEIGHT("font_weight"),
  
  FONT_STYLE("font_style"),
  
  COLOR("color"),
  
  BACKGROUND_COLOR("background_color"),
  
  DECORATION("decoration"),
  
  STRIKETHROUGH("strikethrough"),
  
  LINK("link"),
  
  LETTER_SPACING("letter_spacing"),
  
  LINE_HEIGHT("line_height"),
  
  DIRECTION("direction"),
  
  TEXT_ALIGN("text_align"),
  
  LIST_MARKER("list_marker"),
  
  LIST_LEVEL("list_level"),
  
  MARGIN_INLINE_START("margin_inline_start"),
  
  TEXT_INDENT("text_indent"),
  
  FONT_SIZE_MODIFIER("font_size_modifier"),
  
  VERTICAL_ALIGN("vertical_align");

  private String value;

  SuggestionFormat(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static SuggestionFormat fromValue(String value) {
    for (SuggestionFormat b : SuggestionFormat.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }

  public static class Adapter extends TypeAdapter<SuggestionFormat> {
    @Override
    public void write(final JsonWriter jsonWriter, final SuggestionFormat enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public SuggestionFormat read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return SuggestionFormat.fromValue(value);
    }
  }

  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    SuggestionFormat.fromValue(value);
  }
}


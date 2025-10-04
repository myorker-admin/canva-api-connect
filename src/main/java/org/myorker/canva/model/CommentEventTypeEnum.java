

package org.myorker.canva.model;

import java.io.IOException;
import com.google.gson.TypeAdapter;
import com.google.gson.JsonElement;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

/**
 * The type of comment event.
 */
@JsonAdapter(CommentEventTypeEnum.Adapter.class)
public enum CommentEventTypeEnum {
  
  COMMENT("comment"),
  
  REPLY("reply"),
  
  MENTION("mention"),
  
  ASSIGN("assign"),
  
  RESOLVE("resolve");

  private String value;

  CommentEventTypeEnum(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static CommentEventTypeEnum fromValue(String value) {
    for (CommentEventTypeEnum b : CommentEventTypeEnum.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }

  public static class Adapter extends TypeAdapter<CommentEventTypeEnum> {
    @Override
    public void write(final JsonWriter jsonWriter, final CommentEventTypeEnum enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public CommentEventTypeEnum read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return CommentEventTypeEnum.fromValue(value);
    }
  }

  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    CommentEventTypeEnum.fromValue(value);
  }
}


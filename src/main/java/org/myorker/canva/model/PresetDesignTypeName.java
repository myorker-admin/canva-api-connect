

package org.myorker.canva.model;

import java.io.IOException;
import com.google.gson.TypeAdapter;
import com.google.gson.JsonElement;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

/**
 * The name of the design type.
 */
@JsonAdapter(PresetDesignTypeName.Adapter.class)
public enum PresetDesignTypeName {
  
  /**
   * A [Canva doc](https://www.canva.com/docs/); a document for Canva&#39;s online text editor.
   */
  DOC("doc"),
  
  /**
   * A [whiteboard](https://www.canva.com/online-whiteboard/); a design which gives you infinite space to collaborate.
   */
  WHITEBOARD("whiteboard"),
  
  /**
   * A [presentation](https://www.canva.com/presentations/); lets you create and collaborate for presenting to an audience.
   */
  PRESENTATION("presentation");

  private String value;

  PresetDesignTypeName(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static PresetDesignTypeName fromValue(String value) {
    for (PresetDesignTypeName b : PresetDesignTypeName.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }

  public static class Adapter extends TypeAdapter<PresetDesignTypeName> {
    @Override
    public void write(final JsonWriter jsonWriter, final PresetDesignTypeName enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public PresetDesignTypeName read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return PresetDesignTypeName.fromValue(value);
    }
  }

  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    PresetDesignTypeName.fromValue(value);
  }
}


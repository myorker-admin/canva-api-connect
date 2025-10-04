

package org.myorker.canva.model;

import java.io.IOException;
import com.google.gson.TypeAdapter;
import com.google.gson.JsonElement;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

/**
 * Some APIs are annotated with required capabilities. These endpoints require the user to possess the required capabilities in order to be called successfully.
 */
@JsonAdapter(Capability.Adapter.class)
public enum Capability {
  
  /**
   * Capability required to call autofill APIs Users that are members of a [Canva Enterprise](https://www.canva.com/enterprise/) organization have this capability.
   */
  AUTOFILL("autofill"),
  
  /**
   * Capability required to use brand template APIs. Users that are members of a [Canva Enterprise](https://www.canva.com/enterprise/) organization have this capability.
   */
  BRAND_TEMPLATE("brand_template"),
  
  /**
   * Capability required to create design resize jobs. Users on a Canva plan with premium features (such as Canva Pro) have this capability.
   */
  RESIZE("resize");

  private String value;

  Capability(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static Capability fromValue(String value) {
    for (Capability b : Capability.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }

  public static class Adapter extends TypeAdapter<Capability> {
    @Override
    public void write(final JsonWriter jsonWriter, final Capability enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public Capability read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return Capability.fromValue(value);
    }
  }

  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    Capability.fromValue(value);
  }
}


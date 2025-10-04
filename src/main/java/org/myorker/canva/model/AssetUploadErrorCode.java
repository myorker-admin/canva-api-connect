

package org.myorker.canva.model;

import java.io.IOException;
import com.google.gson.TypeAdapter;
import com.google.gson.JsonElement;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

/**
 * A short string indicating why the upload failed. This field can be used to handle errors programmatically.
 */
@JsonAdapter(AssetUploadErrorCode.Adapter.class)
public enum AssetUploadErrorCode {
  
  FILE_TOO_BIG("file_too_big"),
  
  IMPORT_FAILED("import_failed"),
  
  FETCH_FAILED("fetch_failed");

  private String value;

  AssetUploadErrorCode(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static AssetUploadErrorCode fromValue(String value) {
    for (AssetUploadErrorCode b : AssetUploadErrorCode.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }

  public static class Adapter extends TypeAdapter<AssetUploadErrorCode> {
    @Override
    public void write(final JsonWriter jsonWriter, final AssetUploadErrorCode enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public AssetUploadErrorCode read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return AssetUploadErrorCode.fromValue(value);
    }
  }

  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    AssetUploadErrorCode.fromValue(value);
  }
}


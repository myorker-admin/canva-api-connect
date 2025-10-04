

package org.myorker.canva.model;

import java.io.IOException;
import com.google.gson.TypeAdapter;
import com.google.gson.JsonElement;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

/**
 * Status of the asset upload job.
 */
@JsonAdapter(AssetUploadStatus.Adapter.class)
public enum AssetUploadStatus {
  
  FAILED("failed"),
  
  IN_PROGRESS("in_progress"),
  
  SUCCESS("success");

  private String value;

  AssetUploadStatus(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static AssetUploadStatus fromValue(String value) {
    for (AssetUploadStatus b : AssetUploadStatus.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }

  public static class Adapter extends TypeAdapter<AssetUploadStatus> {
    @Override
    public void write(final JsonWriter jsonWriter, final AssetUploadStatus enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public AssetUploadStatus read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return AssetUploadStatus.fromValue(value);
    }
  }

  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    AssetUploadStatus.fromValue(value);
  }
}


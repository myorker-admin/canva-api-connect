

package org.myorker.canva.model;

import java.util.Objects;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.Arrays;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.myorker.canva.JSON;

/**
 * The import status of the asset.
 * @deprecated
 */
@Deprecated
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-10-04T18:50:05.995085500+05:30[Asia/Calcutta]", comments = "Generator version: 7.14.0")
public class ImportStatus {
  public static final String SERIALIZED_NAME_STATE = "state";
  @Deprecated
  @SerializedName(SERIALIZED_NAME_STATE)
  @javax.annotation.Nonnull
  private ImportStatusState state;

  public static final String SERIALIZED_NAME_ERROR = "error";
  @Deprecated
  @SerializedName(SERIALIZED_NAME_ERROR)
  @javax.annotation.Nullable
  private ImportError error;

  public ImportStatus() {
  }

  @Deprecated
  public ImportStatus state(@javax.annotation.Nonnull ImportStatusState state) {
    this.state = state;
    return this;
  }

  /**
   * Get state
   * @return state
   * @deprecated
   */
  @Deprecated
  @javax.annotation.Nonnull
  public ImportStatusState getState() {
    return state;
  }

  @Deprecated
  public void setState(@javax.annotation.Nonnull ImportStatusState state) {
    this.state = state;
  }


  @Deprecated
  public ImportStatus error(@javax.annotation.Nullable ImportError error) {
    this.error = error;
    return this;
  }

  /**
   * Get error
   * @return error
   * @deprecated
   */
  @Deprecated
  @javax.annotation.Nullable
  public ImportError getError() {
    return error;
  }

  @Deprecated
  public void setError(@javax.annotation.Nullable ImportError error) {
    this.error = error;
  }



  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ImportStatus importStatus = (ImportStatus) o;
    return Objects.equals(this.state, importStatus.state) &&
        Objects.equals(this.error, importStatus.error);
  }

  @Override
  public int hashCode() {
    return Objects.hash(state, error);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ImportStatus {\n");
    sb.append("    state: ").append(toIndentedString(state)).append("\n");
    sb.append("    error: ").append(toIndentedString(error)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }


  public static HashSet<String> openapiFields;
  public static HashSet<String> openapiRequiredFields;

  static {
    // a set of all properties/fields (JSON key names)
    openapiFields = new HashSet<String>(Arrays.asList("state", "error"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("state"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to ImportStatus
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!ImportStatus.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in ImportStatus is not found in the empty JSON string", ImportStatus.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!ImportStatus.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `ImportStatus` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : ImportStatus.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      // validate the required field `state`
      ImportStatusState.validateJsonElement(jsonObj.get("state"));
      // validate the optional field `error`
      if (jsonObj.get("error") != null && !jsonObj.get("error").isJsonNull()) {
        ImportError.validateJsonElement(jsonObj.get("error"));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!ImportStatus.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'ImportStatus' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<ImportStatus> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(ImportStatus.class));

       return (TypeAdapter<T>) new TypeAdapter<ImportStatus>() {
           @Override
           public void write(JsonWriter out, ImportStatus value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public ImportStatus read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of ImportStatus given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of ImportStatus
   * @throws IOException if the JSON string is invalid with respect to ImportStatus
   */
  public static ImportStatus fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, ImportStatus.class);
  }

  /**
   * Convert an instance of ImportStatus to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}


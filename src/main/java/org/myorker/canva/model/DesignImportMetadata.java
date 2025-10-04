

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
 * Metadata about the design that you include as a header parameter when importing a design.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-10-04T18:50:05.995085500+05:30[Asia/Calcutta]", comments = "Generator version: 7.14.0")
public class DesignImportMetadata {
  public static final String SERIALIZED_NAME_TITLE_BASE64 = "title_base64";
  @SerializedName(SERIALIZED_NAME_TITLE_BASE64)
  @javax.annotation.Nonnull
  private String titleBase64;

  public static final String SERIALIZED_NAME_MIME_TYPE = "mime_type";
  @SerializedName(SERIALIZED_NAME_MIME_TYPE)
  @javax.annotation.Nullable
  private String mimeType;

  public DesignImportMetadata() {
  }

  public DesignImportMetadata titleBase64(@javax.annotation.Nonnull String titleBase64) {
    this.titleBase64 = titleBase64;
    return this;
  }

  /**
   * The design&#39;s title, encoded in Base64.  The maximum length of a design title in Canva (unencoded) is 50 characters.  Base64 encoding allows titles containing emojis and other special characters to be sent using HTTP headers. For example, \&quot;My Awesome Design 😍\&quot; Base64 encoded is &#x60;TXkgQXdlc29tZSBEZXNpZ24g8J+YjQ&#x3D;&#x3D;&#x60;.
   * @return titleBase64
   */
  @javax.annotation.Nonnull
  public String getTitleBase64() {
    return titleBase64;
  }

  public void setTitleBase64(@javax.annotation.Nonnull String titleBase64) {
    this.titleBase64 = titleBase64;
  }


  public DesignImportMetadata mimeType(@javax.annotation.Nullable String mimeType) {
    this.mimeType = mimeType;
    return this;
  }

  /**
   * The MIME type of the file being imported. If not provided, Canva attempts to automatically detect the type of the file.
   * @return mimeType
   */
  @javax.annotation.Nullable
  public String getMimeType() {
    return mimeType;
  }

  public void setMimeType(@javax.annotation.Nullable String mimeType) {
    this.mimeType = mimeType;
  }



  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DesignImportMetadata designImportMetadata = (DesignImportMetadata) o;
    return Objects.equals(this.titleBase64, designImportMetadata.titleBase64) &&
        Objects.equals(this.mimeType, designImportMetadata.mimeType);
  }

  @Override
  public int hashCode() {
    return Objects.hash(titleBase64, mimeType);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DesignImportMetadata {\n");
    sb.append("    titleBase64: ").append(toIndentedString(titleBase64)).append("\n");
    sb.append("    mimeType: ").append(toIndentedString(mimeType)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("title_base64", "mime_type"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("title_base64"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to DesignImportMetadata
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!DesignImportMetadata.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in DesignImportMetadata is not found in the empty JSON string", DesignImportMetadata.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!DesignImportMetadata.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `DesignImportMetadata` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : DesignImportMetadata.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (!jsonObj.get("title_base64").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `title_base64` to be a primitive type in the JSON string but got `%s`", jsonObj.get("title_base64").toString()));
      }
      if ((jsonObj.get("mime_type") != null && !jsonObj.get("mime_type").isJsonNull()) && !jsonObj.get("mime_type").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `mime_type` to be a primitive type in the JSON string but got `%s`", jsonObj.get("mime_type").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!DesignImportMetadata.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'DesignImportMetadata' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<DesignImportMetadata> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(DesignImportMetadata.class));

       return (TypeAdapter<T>) new TypeAdapter<DesignImportMetadata>() {
           @Override
           public void write(JsonWriter out, DesignImportMetadata value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public DesignImportMetadata read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of DesignImportMetadata given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of DesignImportMetadata
   * @throws IOException if the JSON string is invalid with respect to DesignImportMetadata
   */
  public static DesignImportMetadata fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, DesignImportMetadata.class);
  }

  /**
   * Convert an instance of DesignImportMetadata to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}


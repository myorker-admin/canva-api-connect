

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
 * Metadata for the asset being uploaded.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-10-04T18:50:05.995085500+05:30[Asia/Calcutta]", comments = "Generator version: 7.14.0")
public class AssetUploadMetadata {
  public static final String SERIALIZED_NAME_NAME_BASE64 = "name_base64";
  @SerializedName(SERIALIZED_NAME_NAME_BASE64)
  @javax.annotation.Nonnull
  private String nameBase64;

  public AssetUploadMetadata() {
  }

  public AssetUploadMetadata nameBase64(@javax.annotation.Nonnull String nameBase64) {
    this.nameBase64 = nameBase64;
    return this;
  }

  /**
   * The asset&#39;s name, encoded in Base64.  The maximum length of an asset name in Canva (unencoded) is 50 characters.  Base64 encoding allows names containing emojis and other special characters to be sent using HTTP headers. For example, \&quot;My Awesome Upload 🚀\&quot; Base64 encoded is &#x60;TXkgQXdlc29tZSBVcGxvYWQg8J+agA&#x3D;&#x3D;&#x60;.
   * @return nameBase64
   */
  @javax.annotation.Nonnull
  public String getNameBase64() {
    return nameBase64;
  }

  public void setNameBase64(@javax.annotation.Nonnull String nameBase64) {
    this.nameBase64 = nameBase64;
  }



  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AssetUploadMetadata assetUploadMetadata = (AssetUploadMetadata) o;
    return Objects.equals(this.nameBase64, assetUploadMetadata.nameBase64);
  }

  @Override
  public int hashCode() {
    return Objects.hash(nameBase64);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AssetUploadMetadata {\n");
    sb.append("    nameBase64: ").append(toIndentedString(nameBase64)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("name_base64"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("name_base64"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to AssetUploadMetadata
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!AssetUploadMetadata.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in AssetUploadMetadata is not found in the empty JSON string", AssetUploadMetadata.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!AssetUploadMetadata.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `AssetUploadMetadata` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : AssetUploadMetadata.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (!jsonObj.get("name_base64").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `name_base64` to be a primitive type in the JSON string but got `%s`", jsonObj.get("name_base64").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!AssetUploadMetadata.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'AssetUploadMetadata' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<AssetUploadMetadata> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(AssetUploadMetadata.class));

       return (TypeAdapter<T>) new TypeAdapter<AssetUploadMetadata>() {
           @Override
           public void write(JsonWriter out, AssetUploadMetadata value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public AssetUploadMetadata read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of AssetUploadMetadata given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of AssetUploadMetadata
   * @throws IOException if the JSON string is invalid with respect to AssetUploadMetadata
   */
  public static AssetUploadMetadata fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, AssetUploadMetadata.class);
  }

  /**
   * Convert an instance of AssetUploadMetadata to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}


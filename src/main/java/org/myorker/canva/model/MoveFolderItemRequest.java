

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
 * Body parameters for moving the folder.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-10-04T18:50:05.995085500+05:30[Asia/Calcutta]", comments = "Generator version: 7.14.0")
public class MoveFolderItemRequest {
  public static final String SERIALIZED_NAME_TO_FOLDER_ID = "to_folder_id";
  @SerializedName(SERIALIZED_NAME_TO_FOLDER_ID)
  @javax.annotation.Nonnull
  private String toFolderId;

  public static final String SERIALIZED_NAME_ITEM_ID = "item_id";
  @SerializedName(SERIALIZED_NAME_ITEM_ID)
  @javax.annotation.Nonnull
  private String itemId;

  public MoveFolderItemRequest() {
  }

  public MoveFolderItemRequest toFolderId(@javax.annotation.Nonnull String toFolderId) {
    this.toFolderId = toFolderId;
    return this;
  }

  /**
   * The ID of the folder you want to move the item to (the destination folder). If you want to move the item to the top level of a Canva user&#39;s [projects](https://www.canva.com/help/find-designs-and-folders/), use the ID &#x60;root&#x60;.
   * @return toFolderId
   */
  @javax.annotation.Nonnull
  public String getToFolderId() {
    return toFolderId;
  }

  public void setToFolderId(@javax.annotation.Nonnull String toFolderId) {
    this.toFolderId = toFolderId;
  }


  public MoveFolderItemRequest itemId(@javax.annotation.Nonnull String itemId) {
    this.itemId = itemId;
    return this;
  }

  /**
   * The ID of the item you want to move. Currently, video assets are not supported.
   * @return itemId
   */
  @javax.annotation.Nonnull
  public String getItemId() {
    return itemId;
  }

  public void setItemId(@javax.annotation.Nonnull String itemId) {
    this.itemId = itemId;
  }



  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    MoveFolderItemRequest moveFolderItemRequest = (MoveFolderItemRequest) o;
    return Objects.equals(this.toFolderId, moveFolderItemRequest.toFolderId) &&
        Objects.equals(this.itemId, moveFolderItemRequest.itemId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(toFolderId, itemId);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class MoveFolderItemRequest {\n");
    sb.append("    toFolderId: ").append(toIndentedString(toFolderId)).append("\n");
    sb.append("    itemId: ").append(toIndentedString(itemId)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("to_folder_id", "item_id"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("to_folder_id", "item_id"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to MoveFolderItemRequest
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!MoveFolderItemRequest.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in MoveFolderItemRequest is not found in the empty JSON string", MoveFolderItemRequest.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!MoveFolderItemRequest.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `MoveFolderItemRequest` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : MoveFolderItemRequest.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (!jsonObj.get("to_folder_id").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `to_folder_id` to be a primitive type in the JSON string but got `%s`", jsonObj.get("to_folder_id").toString()));
      }
      if (!jsonObj.get("item_id").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `item_id` to be a primitive type in the JSON string but got `%s`", jsonObj.get("item_id").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!MoveFolderItemRequest.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'MoveFolderItemRequest' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<MoveFolderItemRequest> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(MoveFolderItemRequest.class));

       return (TypeAdapter<T>) new TypeAdapter<MoveFolderItemRequest>() {
           @Override
           public void write(JsonWriter out, MoveFolderItemRequest value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public MoveFolderItemRequest read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of MoveFolderItemRequest given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of MoveFolderItemRequest
   * @throws IOException if the JSON string is invalid with respect to MoveFolderItemRequest
   */
  public static MoveFolderItemRequest fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, MoveFolderItemRequest.class);
  }

  /**
   * Convert an instance of MoveFolderItemRequest to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}




package org.myorker.canva.model;

import java.util.Objects;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.myorker.canva.JSON;

/**
 * Successful response from a &#x60;listReplies&#x60; request.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-10-04T18:50:05.995085500+05:30[Asia/Calcutta]", comments = "Generator version: 7.14.0")
public class ListRepliesResponse {
  public static final String SERIALIZED_NAME_CONTINUATION = "continuation";
  @SerializedName(SERIALIZED_NAME_CONTINUATION)
  @javax.annotation.Nullable
  private String continuation;

  public static final String SERIALIZED_NAME_ITEMS = "items";
  @SerializedName(SERIALIZED_NAME_ITEMS)
  @javax.annotation.Nonnull
  private List<Reply> items = new ArrayList<>();

  public ListRepliesResponse() {
  }

  public ListRepliesResponse continuation(@javax.annotation.Nullable String continuation) {
    this.continuation = continuation;
    return this;
  }

  /**
   * If the success response contains a continuation token, the list contains more items you can list. You can use this token as a query parameter and retrieve more items from the list, for example &#x60;?continuation&#x3D;{continuation}&#x60;.  To retrieve all items, you might need to make multiple requests.
   * @return continuation
   */
  @javax.annotation.Nullable
  public String getContinuation() {
    return continuation;
  }

  public void setContinuation(@javax.annotation.Nullable String continuation) {
    this.continuation = continuation;
  }


  public ListRepliesResponse items(@javax.annotation.Nonnull List<Reply> items) {
    this.items = items;
    return this;
  }

  public ListRepliesResponse addItemsItem(Reply itemsItem) {
    if (this.items == null) {
      this.items = new ArrayList<>();
    }
    this.items.add(itemsItem);
    return this;
  }

  /**
   * Get items
   * @return items
   */
  @javax.annotation.Nonnull
  public List<Reply> getItems() {
    return items;
  }

  public void setItems(@javax.annotation.Nonnull List<Reply> items) {
    this.items = items;
  }



  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ListRepliesResponse listRepliesResponse = (ListRepliesResponse) o;
    return Objects.equals(this.continuation, listRepliesResponse.continuation) &&
        Objects.equals(this.items, listRepliesResponse.items);
  }

  @Override
  public int hashCode() {
    return Objects.hash(continuation, items);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ListRepliesResponse {\n");
    sb.append("    continuation: ").append(toIndentedString(continuation)).append("\n");
    sb.append("    items: ").append(toIndentedString(items)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("continuation", "items"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("items"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to ListRepliesResponse
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!ListRepliesResponse.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in ListRepliesResponse is not found in the empty JSON string", ListRepliesResponse.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!ListRepliesResponse.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `ListRepliesResponse` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : ListRepliesResponse.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("continuation") != null && !jsonObj.get("continuation").isJsonNull()) && !jsonObj.get("continuation").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `continuation` to be a primitive type in the JSON string but got `%s`", jsonObj.get("continuation").toString()));
      }
      // ensure the json data is an array
      if (!jsonObj.get("items").isJsonArray()) {
        throw new IllegalArgumentException(String.format("Expected the field `items` to be an array in the JSON string but got `%s`", jsonObj.get("items").toString()));
      }

      JsonArray jsonArrayitems = jsonObj.getAsJsonArray("items");
      // validate the required field `items` (array)
      for (int i = 0; i < jsonArrayitems.size(); i++) {
        Reply.validateJsonElement(jsonArrayitems.get(i));
      };
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!ListRepliesResponse.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'ListRepliesResponse' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<ListRepliesResponse> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(ListRepliesResponse.class));

       return (TypeAdapter<T>) new TypeAdapter<ListRepliesResponse>() {
           @Override
           public void write(JsonWriter out, ListRepliesResponse value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public ListRepliesResponse read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of ListRepliesResponse given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of ListRepliesResponse
   * @throws IOException if the JSON string is invalid with respect to ListRepliesResponse
   */
  public static ListRepliesResponse fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, ListRepliesResponse.class);
  }

  /**
   * Convert an instance of ListRepliesResponse to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}


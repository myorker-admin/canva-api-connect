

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
 * Basic details about the comment.  The &#x60;comment&#x60; property is deprecated. For details of the comment event, use the &#x60;comment_event&#x60; property instead.
 * @deprecated
 */
@Deprecated
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-10-04T18:50:05.995085500+05:30[Asia/Calcutta]", comments = "Generator version: 7.14.0")
public class CommentEventDeprecated {
  public static final String SERIALIZED_NAME_TYPE = "type";
  @Deprecated
  @SerializedName(SERIALIZED_NAME_TYPE)
  @javax.annotation.Nonnull
  private CommentEventTypeEnum type;

  public static final String SERIALIZED_NAME_DATA = "data";
  @Deprecated
  @SerializedName(SERIALIZED_NAME_DATA)
  @javax.annotation.Nonnull
  private Comment data;

  public CommentEventDeprecated() {
  }

  @Deprecated
  public CommentEventDeprecated type(@javax.annotation.Nonnull CommentEventTypeEnum type) {
    this.type = type;
    return this;
  }

  /**
   * Get type
   * @return type
   * @deprecated
   */
  @Deprecated
  @javax.annotation.Nonnull
  public CommentEventTypeEnum getType() {
    return type;
  }

  @Deprecated
  public void setType(@javax.annotation.Nonnull CommentEventTypeEnum type) {
    this.type = type;
  }


  @Deprecated
  public CommentEventDeprecated data(@javax.annotation.Nonnull Comment data) {
    this.data = data;
    return this;
  }

  /**
   * Get data
   * @return data
   * @deprecated
   */
  @Deprecated
  @javax.annotation.Nonnull
  public Comment getData() {
    return data;
  }

  @Deprecated
  public void setData(@javax.annotation.Nonnull Comment data) {
    this.data = data;
  }



  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CommentEventDeprecated commentEventDeprecated = (CommentEventDeprecated) o;
    return Objects.equals(this.type, commentEventDeprecated.type) &&
        Objects.equals(this.data, commentEventDeprecated.data);
  }

  @Override
  public int hashCode() {
    return Objects.hash(type, data);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CommentEventDeprecated {\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    data: ").append(toIndentedString(data)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("type", "data"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("type", "data"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to CommentEventDeprecated
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!CommentEventDeprecated.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in CommentEventDeprecated is not found in the empty JSON string", CommentEventDeprecated.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!CommentEventDeprecated.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `CommentEventDeprecated` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : CommentEventDeprecated.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      // validate the required field `type`
      CommentEventTypeEnum.validateJsonElement(jsonObj.get("type"));
      // validate the required field `data`
      Comment.validateJsonElement(jsonObj.get("data"));
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!CommentEventDeprecated.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'CommentEventDeprecated' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<CommentEventDeprecated> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(CommentEventDeprecated.class));

       return (TypeAdapter<T>) new TypeAdapter<CommentEventDeprecated>() {
           @Override
           public void write(JsonWriter out, CommentEventDeprecated value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public CommentEventDeprecated read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of CommentEventDeprecated given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of CommentEventDeprecated
   * @throws IOException if the JSON string is invalid with respect to CommentEventDeprecated
   */
  public static CommentEventDeprecated fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, CommentEventDeprecated.class);
  }

  /**
   * Convert an instance of CommentEventDeprecated to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}


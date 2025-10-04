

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
 * The content of a comment thread or reply.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-10-04T18:50:05.995085500+05:30[Asia/Calcutta]", comments = "Generator version: 7.14.0")
public class CommentContent {
  public static final String SERIALIZED_NAME_PLAINTEXT = "plaintext";
  @SerializedName(SERIALIZED_NAME_PLAINTEXT)
  @javax.annotation.Nonnull
  private String plaintext;

  public static final String SERIALIZED_NAME_MARKDOWN = "markdown";
  @SerializedName(SERIALIZED_NAME_MARKDOWN)
  @javax.annotation.Nullable
  private String markdown;

  public CommentContent() {
  }

  public CommentContent plaintext(@javax.annotation.Nonnull String plaintext) {
    this.plaintext = plaintext;
    return this;
  }

  /**
   * The content in plaintext. Any user mention tags are shown in the format &#x60;[user_id:team_id]&#x60;.
   * @return plaintext
   */
  @javax.annotation.Nonnull
  public String getPlaintext() {
    return plaintext;
  }

  public void setPlaintext(@javax.annotation.Nonnull String plaintext) {
    this.plaintext = plaintext;
  }


  public CommentContent markdown(@javax.annotation.Nullable String markdown) {
    this.markdown = markdown;
    return this;
  }

  /**
   * The content in markdown. Any user mention tags are shown in the format &#x60;[user_id:team_id]&#x60;
   * @return markdown
   */
  @javax.annotation.Nullable
  public String getMarkdown() {
    return markdown;
  }

  public void setMarkdown(@javax.annotation.Nullable String markdown) {
    this.markdown = markdown;
  }



  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CommentContent commentContent = (CommentContent) o;
    return Objects.equals(this.plaintext, commentContent.plaintext) &&
        Objects.equals(this.markdown, commentContent.markdown);
  }

  @Override
  public int hashCode() {
    return Objects.hash(plaintext, markdown);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CommentContent {\n");
    sb.append("    plaintext: ").append(toIndentedString(plaintext)).append("\n");
    sb.append("    markdown: ").append(toIndentedString(markdown)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("plaintext", "markdown"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("plaintext"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to CommentContent
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!CommentContent.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in CommentContent is not found in the empty JSON string", CommentContent.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!CommentContent.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `CommentContent` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : CommentContent.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (!jsonObj.get("plaintext").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `plaintext` to be a primitive type in the JSON string but got `%s`", jsonObj.get("plaintext").toString()));
      }
      if ((jsonObj.get("markdown") != null && !jsonObj.get("markdown").isJsonNull()) && !jsonObj.get("markdown").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `markdown` to be a primitive type in the JSON string but got `%s`", jsonObj.get("markdown").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!CommentContent.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'CommentContent' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<CommentContent> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(CommentContent.class));

       return (TypeAdapter<T>) new TypeAdapter<CommentContent>() {
           @Override
           public void write(JsonWriter out, CommentContent value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public CommentContent read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of CommentContent given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of CommentContent
   * @throws IOException if the JSON string is invalid with respect to CommentContent
   */
  public static CommentContent fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, CommentContent.class);
  }

  /**
   * Convert an instance of CommentContent to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}


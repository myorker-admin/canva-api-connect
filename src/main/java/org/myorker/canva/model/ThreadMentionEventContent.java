

package org.myorker.canva.model;

import java.util.Objects;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.JsonAdapter;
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
 * Content for a mention in a comment thread.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-10-04T18:50:05.995085500+05:30[Asia/Calcutta]", comments = "Generator version: 7.14.0")
public class ThreadMentionEventContent {
  /**
   * Gets or Sets type
   */
  @JsonAdapter(TypeEnum.Adapter.class)
  public enum TypeEnum {
    THREAD("thread");

    private String value;

    TypeEnum(String value) {
      this.value = value;
    }

    public String getValue() {
      return value;
    }

    @Override
    public String toString() {
      return String.valueOf(value);
    }

    public static TypeEnum fromValue(String value) {
      for (TypeEnum b : TypeEnum.values()) {
        if (b.value.equals(value)) {
          return b;
        }
      }
      throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }

    public static class Adapter extends TypeAdapter<TypeEnum> {
      @Override
      public void write(final JsonWriter jsonWriter, final TypeEnum enumeration) throws IOException {
        jsonWriter.value(enumeration.getValue());
      }

      @Override
      public TypeEnum read(final JsonReader jsonReader) throws IOException {
        String value =  jsonReader.nextString();
        return TypeEnum.fromValue(value);
      }
    }

    public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      String value = jsonElement.getAsString();
      TypeEnum.fromValue(value);
    }
  }

  public static final String SERIALIZED_NAME_TYPE = "type";
  @SerializedName(SERIALIZED_NAME_TYPE)
  @javax.annotation.Nonnull
  private TypeEnum type;

  public static final String SERIALIZED_NAME_COMMENT_URL = "comment_url";
  @SerializedName(SERIALIZED_NAME_COMMENT_URL)
  @javax.annotation.Nonnull
  private String commentUrl;

  public static final String SERIALIZED_NAME_COMMENT = "comment";
  @SerializedName(SERIALIZED_NAME_COMMENT)
  @javax.annotation.Nonnull
  private Thread comment;

  public ThreadMentionEventContent() {
  }

  public ThreadMentionEventContent type(@javax.annotation.Nonnull TypeEnum type) {
    this.type = type;
    return this;
  }

  /**
   * Get type
   * @return type
   */
  @javax.annotation.Nonnull
  public TypeEnum getType() {
    return type;
  }

  public void setType(@javax.annotation.Nonnull TypeEnum type) {
    this.type = type;
  }


  public ThreadMentionEventContent commentUrl(@javax.annotation.Nonnull String commentUrl) {
    this.commentUrl = commentUrl;
    return this;
  }

  /**
   * A URL to the design, focused on the comment thread.
   * @return commentUrl
   */
  @javax.annotation.Nonnull
  public String getCommentUrl() {
    return commentUrl;
  }

  public void setCommentUrl(@javax.annotation.Nonnull String commentUrl) {
    this.commentUrl = commentUrl;
  }


  public ThreadMentionEventContent comment(@javax.annotation.Nonnull Thread comment) {
    this.comment = comment;
    return this;
  }

  /**
   * Get comment
   * @return comment
   */
  @javax.annotation.Nonnull
  public Thread getComment() {
    return comment;
  }

  public void setComment(@javax.annotation.Nonnull Thread comment) {
    this.comment = comment;
  }



  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ThreadMentionEventContent threadMentionEventContent = (ThreadMentionEventContent) o;
    return Objects.equals(this.type, threadMentionEventContent.type) &&
        Objects.equals(this.commentUrl, threadMentionEventContent.commentUrl) &&
        Objects.equals(this.comment, threadMentionEventContent.comment);
  }

  @Override
  public int hashCode() {
    return Objects.hash(type, commentUrl, comment);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ThreadMentionEventContent {\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    commentUrl: ").append(toIndentedString(commentUrl)).append("\n");
    sb.append("    comment: ").append(toIndentedString(comment)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("type", "comment_url", "comment"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("type", "comment_url", "comment"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to ThreadMentionEventContent
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!ThreadMentionEventContent.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in ThreadMentionEventContent is not found in the empty JSON string", ThreadMentionEventContent.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!ThreadMentionEventContent.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `ThreadMentionEventContent` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : ThreadMentionEventContent.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (!jsonObj.get("type").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `type` to be a primitive type in the JSON string but got `%s`", jsonObj.get("type").toString()));
      }
      // validate the required field `type`
      TypeEnum.validateJsonElement(jsonObj.get("type"));
      if (!jsonObj.get("comment_url").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `comment_url` to be a primitive type in the JSON string but got `%s`", jsonObj.get("comment_url").toString()));
      }
      // validate the required field `comment`
      Thread.validateJsonElement(jsonObj.get("comment"));
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!ThreadMentionEventContent.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'ThreadMentionEventContent' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<ThreadMentionEventContent> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(ThreadMentionEventContent.class));

       return (TypeAdapter<T>) new TypeAdapter<ThreadMentionEventContent>() {
           @Override
           public void write(JsonWriter out, ThreadMentionEventContent value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public ThreadMentionEventContent read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of ThreadMentionEventContent given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of ThreadMentionEventContent
   * @throws IOException if the JSON string is invalid with respect to ThreadMentionEventContent
   */
  public static ThreadMentionEventContent fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, ThreadMentionEventContent.class);
  }

  /**
   * Convert an instance of ThreadMentionEventContent to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}


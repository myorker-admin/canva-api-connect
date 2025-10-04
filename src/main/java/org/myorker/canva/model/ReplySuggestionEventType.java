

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
 * Event type for a reply to a suggestion.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-10-04T18:50:05.995085500+05:30[Asia/Calcutta]", comments = "Generator version: 7.14.0")
public class ReplySuggestionEventType {
  /**
   * Gets or Sets type
   */
  @JsonAdapter(TypeEnum.Adapter.class)
  public enum TypeEnum {
    REPLY("reply");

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

  public static final String SERIALIZED_NAME_REPLY_URL = "reply_url";
  @SerializedName(SERIALIZED_NAME_REPLY_URL)
  @javax.annotation.Nonnull
  private String replyUrl;

  public static final String SERIALIZED_NAME_REPLY = "reply";
  @SerializedName(SERIALIZED_NAME_REPLY)
  @javax.annotation.Nonnull
  private Reply reply;

  public ReplySuggestionEventType() {
  }

  public ReplySuggestionEventType type(@javax.annotation.Nonnull TypeEnum type) {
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


  public ReplySuggestionEventType replyUrl(@javax.annotation.Nonnull String replyUrl) {
    this.replyUrl = replyUrl;
    return this;
  }

  /**
   * A URL to the design, focused on the suggestion reply.
   * @return replyUrl
   */
  @javax.annotation.Nonnull
  public String getReplyUrl() {
    return replyUrl;
  }

  public void setReplyUrl(@javax.annotation.Nonnull String replyUrl) {
    this.replyUrl = replyUrl;
  }


  public ReplySuggestionEventType reply(@javax.annotation.Nonnull Reply reply) {
    this.reply = reply;
    return this;
  }

  /**
   * Get reply
   * @return reply
   */
  @javax.annotation.Nonnull
  public Reply getReply() {
    return reply;
  }

  public void setReply(@javax.annotation.Nonnull Reply reply) {
    this.reply = reply;
  }



  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ReplySuggestionEventType replySuggestionEventType = (ReplySuggestionEventType) o;
    return Objects.equals(this.type, replySuggestionEventType.type) &&
        Objects.equals(this.replyUrl, replySuggestionEventType.replyUrl) &&
        Objects.equals(this.reply, replySuggestionEventType.reply);
  }

  @Override
  public int hashCode() {
    return Objects.hash(type, replyUrl, reply);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ReplySuggestionEventType {\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    replyUrl: ").append(toIndentedString(replyUrl)).append("\n");
    sb.append("    reply: ").append(toIndentedString(reply)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("type", "reply_url", "reply"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("type", "reply_url", "reply"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to ReplySuggestionEventType
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!ReplySuggestionEventType.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in ReplySuggestionEventType is not found in the empty JSON string", ReplySuggestionEventType.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!ReplySuggestionEventType.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `ReplySuggestionEventType` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : ReplySuggestionEventType.openapiRequiredFields) {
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
      if (!jsonObj.get("reply_url").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `reply_url` to be a primitive type in the JSON string but got `%s`", jsonObj.get("reply_url").toString()));
      }
      // validate the required field `reply`
      Reply.validateJsonElement(jsonObj.get("reply"));
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!ReplySuggestionEventType.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'ReplySuggestionEventType' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<ReplySuggestionEventType> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(ReplySuggestionEventType.class));

       return (TypeAdapter<T>) new TypeAdapter<ReplySuggestionEventType>() {
           @Override
           public void write(JsonWriter out, ReplySuggestionEventType value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public ReplySuggestionEventType read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of ReplySuggestionEventType given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of ReplySuggestionEventType
   * @throws IOException if the JSON string is invalid with respect to ReplySuggestionEventType
   */
  public static ReplySuggestionEventType fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, ReplySuggestionEventType.class);
  }

  /**
   * Convert an instance of ReplySuggestionEventType to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}


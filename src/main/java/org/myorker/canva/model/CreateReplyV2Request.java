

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
 * CreateReplyV2Request
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-10-04T18:50:05.995085500+05:30[Asia/Calcutta]", comments = "Generator version: 7.14.0")
public class CreateReplyV2Request {
  public static final String SERIALIZED_NAME_MESSAGE_PLAINTEXT = "message_plaintext";
  @SerializedName(SERIALIZED_NAME_MESSAGE_PLAINTEXT)
  @javax.annotation.Nonnull
  private String messagePlaintext;

  public CreateReplyV2Request() {
  }

  public CreateReplyV2Request messagePlaintext(@javax.annotation.Nonnull String messagePlaintext) {
    this.messagePlaintext = messagePlaintext;
    return this;
  }

  /**
   * The comment message of the reply in plaintext. This is the reply comment shown in the Canva UI.  You can also mention users in your message by specifying their User ID and Team ID using the format &#x60;[user_id:team_id]&#x60;.
   * @return messagePlaintext
   */
  @javax.annotation.Nonnull
  public String getMessagePlaintext() {
    return messagePlaintext;
  }

  public void setMessagePlaintext(@javax.annotation.Nonnull String messagePlaintext) {
    this.messagePlaintext = messagePlaintext;
  }



  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CreateReplyV2Request createReplyV2Request = (CreateReplyV2Request) o;
    return Objects.equals(this.messagePlaintext, createReplyV2Request.messagePlaintext);
  }

  @Override
  public int hashCode() {
    return Objects.hash(messagePlaintext);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CreateReplyV2Request {\n");
    sb.append("    messagePlaintext: ").append(toIndentedString(messagePlaintext)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("message_plaintext"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("message_plaintext"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to CreateReplyV2Request
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!CreateReplyV2Request.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in CreateReplyV2Request is not found in the empty JSON string", CreateReplyV2Request.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!CreateReplyV2Request.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `CreateReplyV2Request` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : CreateReplyV2Request.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (!jsonObj.get("message_plaintext").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `message_plaintext` to be a primitive type in the JSON string but got `%s`", jsonObj.get("message_plaintext").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!CreateReplyV2Request.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'CreateReplyV2Request' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<CreateReplyV2Request> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(CreateReplyV2Request.class));

       return (TypeAdapter<T>) new TypeAdapter<CreateReplyV2Request>() {
           @Override
           public void write(JsonWriter out, CreateReplyV2Request value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public CreateReplyV2Request read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of CreateReplyV2Request given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of CreateReplyV2Request
   * @throws IOException if the JSON string is invalid with respect to CreateReplyV2Request
   */
  public static CreateReplyV2Request fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, CreateReplyV2Request.class);
  }

  /**
   * Convert an instance of CreateReplyV2Request to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}


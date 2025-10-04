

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
 * CreateCommentRequest
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-10-04T18:50:05.995085500+05:30[Asia/Calcutta]", comments = "Generator version: 7.14.0")
public class CreateCommentRequest {
  public static final String SERIALIZED_NAME_ATTACHED_TO = "attached_to";
  @SerializedName(SERIALIZED_NAME_ATTACHED_TO)
  @javax.annotation.Nonnull
  private DesignCommentObjectInput attachedTo;

  public static final String SERIALIZED_NAME_MESSAGE = "message";
  @SerializedName(SERIALIZED_NAME_MESSAGE)
  @javax.annotation.Nonnull
  private String message;

  public static final String SERIALIZED_NAME_ASSIGNEE_ID = "assignee_id";
  @SerializedName(SERIALIZED_NAME_ASSIGNEE_ID)
  @javax.annotation.Nullable
  private String assigneeId;

  public CreateCommentRequest() {
  }

  public CreateCommentRequest attachedTo(@javax.annotation.Nonnull DesignCommentObjectInput attachedTo) {
    this.attachedTo = attachedTo;
    return this;
  }

  /**
   * Get attachedTo
   * @return attachedTo
   */
  @javax.annotation.Nonnull
  public DesignCommentObjectInput getAttachedTo() {
    return attachedTo;
  }

  public void setAttachedTo(@javax.annotation.Nonnull DesignCommentObjectInput attachedTo) {
    this.attachedTo = attachedTo;
  }


  public CreateCommentRequest message(@javax.annotation.Nonnull String message) {
    this.message = message;
    return this;
  }

  /**
   * The comment message. This is the comment body shown in the Canva UI.  You can also mention users in your message by specifying their User ID and Team ID using the format &#x60;[user_id:team_id]&#x60;. If the &#x60;assignee_id&#x60; parameter is specified, you must mention the assignee in the message.
   * @return message
   */
  @javax.annotation.Nonnull
  public String getMessage() {
    return message;
  }

  public void setMessage(@javax.annotation.Nonnull String message) {
    this.message = message;
  }


  public CreateCommentRequest assigneeId(@javax.annotation.Nullable String assigneeId) {
    this.assigneeId = assigneeId;
    return this;
  }

  /**
   * Lets you assign the comment to a Canva user using their User ID. You _must_ mention the assigned user in the &#x60;message&#x60;.
   * @return assigneeId
   */
  @javax.annotation.Nullable
  public String getAssigneeId() {
    return assigneeId;
  }

  public void setAssigneeId(@javax.annotation.Nullable String assigneeId) {
    this.assigneeId = assigneeId;
  }



  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CreateCommentRequest createCommentRequest = (CreateCommentRequest) o;
    return Objects.equals(this.attachedTo, createCommentRequest.attachedTo) &&
        Objects.equals(this.message, createCommentRequest.message) &&
        Objects.equals(this.assigneeId, createCommentRequest.assigneeId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(attachedTo, message, assigneeId);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CreateCommentRequest {\n");
    sb.append("    attachedTo: ").append(toIndentedString(attachedTo)).append("\n");
    sb.append("    message: ").append(toIndentedString(message)).append("\n");
    sb.append("    assigneeId: ").append(toIndentedString(assigneeId)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("attached_to", "message", "assignee_id"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("attached_to", "message"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to CreateCommentRequest
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!CreateCommentRequest.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in CreateCommentRequest is not found in the empty JSON string", CreateCommentRequest.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!CreateCommentRequest.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `CreateCommentRequest` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : CreateCommentRequest.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      // validate the required field `attached_to`
      DesignCommentObjectInput.validateJsonElement(jsonObj.get("attached_to"));
      if (!jsonObj.get("message").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `message` to be a primitive type in the JSON string but got `%s`", jsonObj.get("message").toString()));
      }
      if ((jsonObj.get("assignee_id") != null && !jsonObj.get("assignee_id").isJsonNull()) && !jsonObj.get("assignee_id").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `assignee_id` to be a primitive type in the JSON string but got `%s`", jsonObj.get("assignee_id").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!CreateCommentRequest.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'CreateCommentRequest' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<CreateCommentRequest> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(CreateCommentRequest.class));

       return (TypeAdapter<T>) new TypeAdapter<CreateCommentRequest>() {
           @Override
           public void write(JsonWriter out, CreateCommentRequest value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public CreateCommentRequest read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of CreateCommentRequest given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of CreateCommentRequest
   * @throws IOException if the JSON string is invalid with respect to CreateCommentRequest
   */
  public static CreateCommentRequest fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, CreateCommentRequest.class);
  }

  /**
   * Convert an instance of CreateCommentRequest to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}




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
 * Metadata about the design approval response.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-10-04T18:50:05.995085500+05:30[Asia/Calcutta]", comments = "Generator version: 7.14.0")
public class ApprovalResponseAction {
  public static final String SERIALIZED_NAME_APPROVED = "approved";
  @SerializedName(SERIALIZED_NAME_APPROVED)
  @javax.annotation.Nonnull
  private Boolean approved;

  public static final String SERIALIZED_NAME_READY_TO_PUBLISH = "ready_to_publish";
  @SerializedName(SERIALIZED_NAME_READY_TO_PUBLISH)
  @javax.annotation.Nullable
  private Boolean readyToPublish;

  public static final String SERIALIZED_NAME_MESSAGE = "message";
  @SerializedName(SERIALIZED_NAME_MESSAGE)
  @javax.annotation.Nullable
  private String message;

  public ApprovalResponseAction() {
  }

  public ApprovalResponseAction approved(@javax.annotation.Nonnull Boolean approved) {
    this.approved = approved;
    return this;
  }

  /**
   * Whether the design was approved. When &#x60;true&#x60;, the reviewer has approved the design.
   * @return approved
   */
  @javax.annotation.Nonnull
  public Boolean getApproved() {
    return approved;
  }

  public void setApproved(@javax.annotation.Nonnull Boolean approved) {
    this.approved = approved;
  }


  public ApprovalResponseAction readyToPublish(@javax.annotation.Nullable Boolean readyToPublish) {
    this.readyToPublish = readyToPublish;
    return this;
  }

  /**
   * Whether the design is ready to publish. When &#x60;true&#x60;, the design has been approved by all reviewers and can be published.
   * @return readyToPublish
   */
  @javax.annotation.Nullable
  public Boolean getReadyToPublish() {
    return readyToPublish;
  }

  public void setReadyToPublish(@javax.annotation.Nullable Boolean readyToPublish) {
    this.readyToPublish = readyToPublish;
  }


  public ApprovalResponseAction message(@javax.annotation.Nullable String message) {
    this.message = message;
    return this;
  }

  /**
   * The message included by a user responding to a design approval request.
   * @return message
   */
  @javax.annotation.Nullable
  public String getMessage() {
    return message;
  }

  public void setMessage(@javax.annotation.Nullable String message) {
    this.message = message;
  }



  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ApprovalResponseAction approvalResponseAction = (ApprovalResponseAction) o;
    return Objects.equals(this.approved, approvalResponseAction.approved) &&
        Objects.equals(this.readyToPublish, approvalResponseAction.readyToPublish) &&
        Objects.equals(this.message, approvalResponseAction.message);
  }

  @Override
  public int hashCode() {
    return Objects.hash(approved, readyToPublish, message);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ApprovalResponseAction {\n");
    sb.append("    approved: ").append(toIndentedString(approved)).append("\n");
    sb.append("    readyToPublish: ").append(toIndentedString(readyToPublish)).append("\n");
    sb.append("    message: ").append(toIndentedString(message)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("approved", "ready_to_publish", "message"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("approved"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to ApprovalResponseAction
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!ApprovalResponseAction.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in ApprovalResponseAction is not found in the empty JSON string", ApprovalResponseAction.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!ApprovalResponseAction.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `ApprovalResponseAction` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : ApprovalResponseAction.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("message") != null && !jsonObj.get("message").isJsonNull()) && !jsonObj.get("message").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `message` to be a primitive type in the JSON string but got `%s`", jsonObj.get("message").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!ApprovalResponseAction.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'ApprovalResponseAction' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<ApprovalResponseAction> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(ApprovalResponseAction.class));

       return (TypeAdapter<T>) new TypeAdapter<ApprovalResponseAction>() {
           @Override
           public void write(JsonWriter out, ApprovalResponseAction value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public ApprovalResponseAction read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of ApprovalResponseAction given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of ApprovalResponseAction
   * @throws IOException if the JSON string is invalid with respect to ApprovalResponseAction
   */
  public static ApprovalResponseAction fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, ApprovalResponseAction.class);
  }

  /**
   * Convert an instance of ApprovalResponseAction to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}


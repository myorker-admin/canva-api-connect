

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
 * Successful response from a &#x60;getThread&#x60; request.  The &#x60;comment&#x60; property is deprecated. For details of a comment thread, please use the &#x60;thread&#x60; property.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-10-04T18:50:05.995085500+05:30[Asia/Calcutta]", comments = "Generator version: 7.14.0")
public class GetThreadResponse {
  public static final String SERIALIZED_NAME_COMMENT = "comment";
  @Deprecated
  @SerializedName(SERIALIZED_NAME_COMMENT)
  @javax.annotation.Nullable
  private Comment comment;

  public static final String SERIALIZED_NAME_THREAD = "thread";
  @SerializedName(SERIALIZED_NAME_THREAD)
  @javax.annotation.Nullable
  private Thread thread;

  public GetThreadResponse() {
  }

  @Deprecated
  public GetThreadResponse comment(@javax.annotation.Nullable Comment comment) {
    this.comment = comment;
    return this;
  }

  /**
   * Get comment
   * @return comment
   * @deprecated
   */
  @Deprecated
  @javax.annotation.Nullable
  public Comment getComment() {
    return comment;
  }

  @Deprecated
  public void setComment(@javax.annotation.Nullable Comment comment) {
    this.comment = comment;
  }


  public GetThreadResponse thread(@javax.annotation.Nullable Thread thread) {
    this.thread = thread;
    return this;
  }

  /**
   * Get thread
   * @return thread
   */
  @javax.annotation.Nullable
  public Thread getThread() {
    return thread;
  }

  public void setThread(@javax.annotation.Nullable Thread thread) {
    this.thread = thread;
  }



  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GetThreadResponse getThreadResponse = (GetThreadResponse) o;
    return Objects.equals(this.comment, getThreadResponse.comment) &&
        Objects.equals(this.thread, getThreadResponse.thread);
  }

  @Override
  public int hashCode() {
    return Objects.hash(comment, thread);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GetThreadResponse {\n");
    sb.append("    comment: ").append(toIndentedString(comment)).append("\n");
    sb.append("    thread: ").append(toIndentedString(thread)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("comment", "thread"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to GetThreadResponse
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!GetThreadResponse.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in GetThreadResponse is not found in the empty JSON string", GetThreadResponse.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!GetThreadResponse.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `GetThreadResponse` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      // validate the optional field `comment`
      if (jsonObj.get("comment") != null && !jsonObj.get("comment").isJsonNull()) {
        Comment.validateJsonElement(jsonObj.get("comment"));
      }
      // validate the optional field `thread`
      if (jsonObj.get("thread") != null && !jsonObj.get("thread").isJsonNull()) {
        Thread.validateJsonElement(jsonObj.get("thread"));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!GetThreadResponse.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'GetThreadResponse' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<GetThreadResponse> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(GetThreadResponse.class));

       return (TypeAdapter<T>) new TypeAdapter<GetThreadResponse>() {
           @Override
           public void write(JsonWriter out, GetThreadResponse value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public GetThreadResponse read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of GetThreadResponse given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of GetThreadResponse
   * @throws IOException if the JSON string is invalid with respect to GetThreadResponse
   */
  public static GetThreadResponse fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, GetThreadResponse.class);
  }

  /**
   * Convert an instance of GetThreadResponse to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}


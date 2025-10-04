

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
 * A discussion thread on a design.  The &#x60;type&#x60; of the thread can be found in the &#x60;thread_type&#x60; object, along with additional type-specific properties. The &#x60;author&#x60; of the thread might be missing if that user account no longer exists.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-10-04T18:50:05.995085500+05:30[Asia/Calcutta]", comments = "Generator version: 7.14.0")
public class Thread {
  public static final String SERIALIZED_NAME_ID = "id";
  @SerializedName(SERIALIZED_NAME_ID)
  @javax.annotation.Nonnull
  private String id;

  public static final String SERIALIZED_NAME_DESIGN_ID = "design_id";
  @SerializedName(SERIALIZED_NAME_DESIGN_ID)
  @javax.annotation.Nonnull
  private String designId;

  public static final String SERIALIZED_NAME_THREAD_TYPE = "thread_type";
  @SerializedName(SERIALIZED_NAME_THREAD_TYPE)
  @javax.annotation.Nonnull
  private ThreadType threadType;

  public static final String SERIALIZED_NAME_AUTHOR = "author";
  @SerializedName(SERIALIZED_NAME_AUTHOR)
  @javax.annotation.Nullable
  private User author;

  public static final String SERIALIZED_NAME_CREATED_AT = "created_at";
  @SerializedName(SERIALIZED_NAME_CREATED_AT)
  @javax.annotation.Nonnull
  private Long createdAt;

  public static final String SERIALIZED_NAME_UPDATED_AT = "updated_at";
  @SerializedName(SERIALIZED_NAME_UPDATED_AT)
  @javax.annotation.Nonnull
  private Long updatedAt;

  public Thread() {
  }

  public Thread id(@javax.annotation.Nonnull String id) {
    this.id = id;
    return this;
  }

  /**
   * The ID of the thread.  You can use this ID to create replies to the thread using the [Create reply API](https://www.canva.dev/docs/connect/api-reference/comments/create-reply/).
   * @return id
   */
  @javax.annotation.Nonnull
  public String getId() {
    return id;
  }

  public void setId(@javax.annotation.Nonnull String id) {
    this.id = id;
  }


  public Thread designId(@javax.annotation.Nonnull String designId) {
    this.designId = designId;
    return this;
  }

  /**
   * The ID of the design that the discussion thread is on.
   * @return designId
   */
  @javax.annotation.Nonnull
  public String getDesignId() {
    return designId;
  }

  public void setDesignId(@javax.annotation.Nonnull String designId) {
    this.designId = designId;
  }


  public Thread threadType(@javax.annotation.Nonnull ThreadType threadType) {
    this.threadType = threadType;
    return this;
  }

  /**
   * Get threadType
   * @return threadType
   */
  @javax.annotation.Nonnull
  public ThreadType getThreadType() {
    return threadType;
  }

  public void setThreadType(@javax.annotation.Nonnull ThreadType threadType) {
    this.threadType = threadType;
  }


  public Thread author(@javax.annotation.Nullable User author) {
    this.author = author;
    return this;
  }

  /**
   * Get author
   * @return author
   */
  @javax.annotation.Nullable
  public User getAuthor() {
    return author;
  }

  public void setAuthor(@javax.annotation.Nullable User author) {
    this.author = author;
  }


  public Thread createdAt(@javax.annotation.Nonnull Long createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  /**
   * When the thread was created, as a Unix timestamp (in seconds since the Unix Epoch).
   * @return createdAt
   */
  @javax.annotation.Nonnull
  public Long getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(@javax.annotation.Nonnull Long createdAt) {
    this.createdAt = createdAt;
  }


  public Thread updatedAt(@javax.annotation.Nonnull Long updatedAt) {
    this.updatedAt = updatedAt;
    return this;
  }

  /**
   * When the thread was last updated, as a Unix timestamp (in seconds since the Unix Epoch).
   * @return updatedAt
   */
  @javax.annotation.Nonnull
  public Long getUpdatedAt() {
    return updatedAt;
  }

  public void setUpdatedAt(@javax.annotation.Nonnull Long updatedAt) {
    this.updatedAt = updatedAt;
  }



  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Thread thread = (Thread) o;
    return Objects.equals(this.id, thread.id) &&
        Objects.equals(this.designId, thread.designId) &&
        Objects.equals(this.threadType, thread.threadType) &&
        Objects.equals(this.author, thread.author) &&
        Objects.equals(this.createdAt, thread.createdAt) &&
        Objects.equals(this.updatedAt, thread.updatedAt);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, designId, threadType, author, createdAt, updatedAt);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Thread {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    designId: ").append(toIndentedString(designId)).append("\n");
    sb.append("    threadType: ").append(toIndentedString(threadType)).append("\n");
    sb.append("    author: ").append(toIndentedString(author)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("id", "design_id", "thread_type", "author", "created_at", "updated_at"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("id", "design_id", "thread_type", "created_at", "updated_at"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to Thread
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!Thread.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in Thread is not found in the empty JSON string", Thread.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!Thread.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `Thread` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : Thread.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (!jsonObj.get("id").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `id` to be a primitive type in the JSON string but got `%s`", jsonObj.get("id").toString()));
      }
      if (!jsonObj.get("design_id").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `design_id` to be a primitive type in the JSON string but got `%s`", jsonObj.get("design_id").toString()));
      }
      // validate the required field `thread_type`
      ThreadType.validateJsonElement(jsonObj.get("thread_type"));
      // validate the optional field `author`
      if (jsonObj.get("author") != null && !jsonObj.get("author").isJsonNull()) {
        User.validateJsonElement(jsonObj.get("author"));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!Thread.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'Thread' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<Thread> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(Thread.class));

       return (TypeAdapter<T>) new TypeAdapter<Thread>() {
           @Override
           public void write(JsonWriter out, Thread value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public Thread read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of Thread given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of Thread
   * @throws IOException if the JSON string is invalid with respect to Thread
   */
  public static Thread fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, Thread.class);
  }

  /**
   * Convert an instance of Thread to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}




package org.myorker.canva.model;

import java.util.Objects;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;

import java.util.HashSet;
import java.util.Set;

import org.myorker.canva.JSON;

/**
 * A reply to a thread.  The &#x60;author&#x60; of the reply might be missing if that user account no longer exists.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-10-04T18:50:05.995085500+05:30[Asia/Calcutta]", comments = "Generator version: 7.14.0")
public class Reply {
  public static final String SERIALIZED_NAME_ID = "id";
  @SerializedName(SERIALIZED_NAME_ID)
  @javax.annotation.Nonnull
  private String id;

  public static final String SERIALIZED_NAME_DESIGN_ID = "design_id";
  @SerializedName(SERIALIZED_NAME_DESIGN_ID)
  @javax.annotation.Nonnull
  private String designId;

  public static final String SERIALIZED_NAME_THREAD_ID = "thread_id";
  @SerializedName(SERIALIZED_NAME_THREAD_ID)
  @javax.annotation.Nonnull
  private String threadId;

  public static final String SERIALIZED_NAME_AUTHOR = "author";
  @SerializedName(SERIALIZED_NAME_AUTHOR)
  @javax.annotation.Nullable
  private User author;

  public static final String SERIALIZED_NAME_CONTENT = "content";
  @SerializedName(SERIALIZED_NAME_CONTENT)
  @javax.annotation.Nonnull
  private CommentContent content;

  public static final String SERIALIZED_NAME_MENTIONS = "mentions";
  @SerializedName(SERIALIZED_NAME_MENTIONS)
  @javax.annotation.Nonnull
  private Map<String, UserMention> mentions = new HashMap<>();

  public static final String SERIALIZED_NAME_CREATED_AT = "created_at";
  @SerializedName(SERIALIZED_NAME_CREATED_AT)
  @javax.annotation.Nonnull
  private Long createdAt;

  public static final String SERIALIZED_NAME_UPDATED_AT = "updated_at";
  @SerializedName(SERIALIZED_NAME_UPDATED_AT)
  @javax.annotation.Nonnull
  private Long updatedAt;

  public Reply() {
  }

  public Reply id(@javax.annotation.Nonnull String id) {
    this.id = id;
    return this;
  }

  /**
   * The ID of the reply.
   * @return id
   */
  @javax.annotation.Nonnull
  public String getId() {
    return id;
  }

  public void setId(@javax.annotation.Nonnull String id) {
    this.id = id;
  }


  public Reply designId(@javax.annotation.Nonnull String designId) {
    this.designId = designId;
    return this;
  }

  /**
   * The ID of the design that the thread for this reply is attached to.
   * @return designId
   */
  @javax.annotation.Nonnull
  public String getDesignId() {
    return designId;
  }

  public void setDesignId(@javax.annotation.Nonnull String designId) {
    this.designId = designId;
  }


  public Reply threadId(@javax.annotation.Nonnull String threadId) {
    this.threadId = threadId;
    return this;
  }

  /**
   * The ID of the thread this reply is in.
   * @return threadId
   */
  @javax.annotation.Nonnull
  public String getThreadId() {
    return threadId;
  }

  public void setThreadId(@javax.annotation.Nonnull String threadId) {
    this.threadId = threadId;
  }


  public Reply author(@javax.annotation.Nullable User author) {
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


  public Reply content(@javax.annotation.Nonnull CommentContent content) {
    this.content = content;
    return this;
  }

  /**
   * Get content
   * @return content
   */
  @javax.annotation.Nonnull
  public CommentContent getContent() {
    return content;
  }

  public void setContent(@javax.annotation.Nonnull CommentContent content) {
    this.content = content;
  }


  public Reply mentions(@javax.annotation.Nonnull Map<String, UserMention> mentions) {
    this.mentions = mentions;
    return this;
  }

  public Reply putMentionsItem(String key, UserMention mentionsItem) {
    if (this.mentions == null) {
      this.mentions = new HashMap<>();
    }
    this.mentions.put(key, mentionsItem);
    return this;
  }

  /**
   * The Canva users mentioned in the comment thread or reply.
   * @return mentions
   */
  @javax.annotation.Nonnull
  public Map<String, UserMention> getMentions() {
    return mentions;
  }

  public void setMentions(@javax.annotation.Nonnull Map<String, UserMention> mentions) {
    this.mentions = mentions;
  }


  public Reply createdAt(@javax.annotation.Nonnull Long createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  /**
   * When the reply was created, as a Unix timestamp (in seconds since the Unix Epoch).
   * @return createdAt
   */
  @javax.annotation.Nonnull
  public Long getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(@javax.annotation.Nonnull Long createdAt) {
    this.createdAt = createdAt;
  }


  public Reply updatedAt(@javax.annotation.Nonnull Long updatedAt) {
    this.updatedAt = updatedAt;
    return this;
  }

  /**
   * When the reply was last updated, as a Unix timestamp (in seconds since the Unix Epoch).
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
    Reply reply = (Reply) o;
    return Objects.equals(this.id, reply.id) &&
        Objects.equals(this.designId, reply.designId) &&
        Objects.equals(this.threadId, reply.threadId) &&
        Objects.equals(this.author, reply.author) &&
        Objects.equals(this.content, reply.content) &&
        Objects.equals(this.mentions, reply.mentions) &&
        Objects.equals(this.createdAt, reply.createdAt) &&
        Objects.equals(this.updatedAt, reply.updatedAt);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, designId, threadId, author, content, mentions, createdAt, updatedAt);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Reply {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    designId: ").append(toIndentedString(designId)).append("\n");
    sb.append("    threadId: ").append(toIndentedString(threadId)).append("\n");
    sb.append("    author: ").append(toIndentedString(author)).append("\n");
    sb.append("    content: ").append(toIndentedString(content)).append("\n");
    sb.append("    mentions: ").append(toIndentedString(mentions)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("id", "design_id", "thread_id", "author", "content", "mentions", "created_at", "updated_at"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("id", "design_id", "thread_id", "content", "mentions", "created_at", "updated_at"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to Reply
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!Reply.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in Reply is not found in the empty JSON string", Reply.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!Reply.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `Reply` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : Reply.openapiRequiredFields) {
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
      if (!jsonObj.get("thread_id").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `thread_id` to be a primitive type in the JSON string but got `%s`", jsonObj.get("thread_id").toString()));
      }
      // validate the optional field `author`
      if (jsonObj.get("author") != null && !jsonObj.get("author").isJsonNull()) {
        User.validateJsonElement(jsonObj.get("author"));
      }
      // validate the required field `content`
      CommentContent.validateJsonElement(jsonObj.get("content"));
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!Reply.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'Reply' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<Reply> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(Reply.class));

       return (TypeAdapter<T>) new TypeAdapter<Reply>() {
           @Override
           public void write(JsonWriter out, Reply value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public Reply read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of Reply given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of Reply
   * @throws IOException if the JSON string is invalid with respect to Reply
   */
  public static Reply fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, Reply.class);
  }

  /**
   * Convert an instance of Reply to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}


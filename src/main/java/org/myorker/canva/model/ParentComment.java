

package org.myorker.canva.model;

import java.util.Objects;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.JsonAdapter;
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
 * Data about the comment, including the message, author, and the object (such as a design) the comment is attached to.
 * @deprecated
 */
@Deprecated
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-10-04T18:50:05.995085500+05:30[Asia/Calcutta]", comments = "Generator version: 7.14.0")
public class ParentComment {
  /**
   * Gets or Sets type
   */
  @JsonAdapter(TypeEnum.Adapter.class)
  public enum TypeEnum {
    PARENT("parent");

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

  public static final String SERIALIZED_NAME_ID = "id";
  @SerializedName(SERIALIZED_NAME_ID)
  @javax.annotation.Nonnull
  private String id;

  public static final String SERIALIZED_NAME_ATTACHED_TO = "attached_to";
  @Deprecated
  @SerializedName(SERIALIZED_NAME_ATTACHED_TO)
  @javax.annotation.Nullable
  private DesignCommentObject attachedTo;

  public static final String SERIALIZED_NAME_MESSAGE = "message";
  @SerializedName(SERIALIZED_NAME_MESSAGE)
  @javax.annotation.Nonnull
  private String message;

  public static final String SERIALIZED_NAME_AUTHOR = "author";
  @SerializedName(SERIALIZED_NAME_AUTHOR)
  @javax.annotation.Nonnull
  private User author;

  public static final String SERIALIZED_NAME_CREATED_AT = "created_at";
  @SerializedName(SERIALIZED_NAME_CREATED_AT)
  @javax.annotation.Nullable
  private Long createdAt;

  public static final String SERIALIZED_NAME_UPDATED_AT = "updated_at";
  @SerializedName(SERIALIZED_NAME_UPDATED_AT)
  @javax.annotation.Nullable
  private Long updatedAt;

  public static final String SERIALIZED_NAME_MENTIONS = "mentions";
  @Deprecated
  @SerializedName(SERIALIZED_NAME_MENTIONS)
  @javax.annotation.Nonnull
  private Map<String, TeamUser> mentions = new HashMap<>();

  public static final String SERIALIZED_NAME_ASSIGNEE = "assignee";
  @SerializedName(SERIALIZED_NAME_ASSIGNEE)
  @javax.annotation.Nullable
  private User assignee;

  public static final String SERIALIZED_NAME_RESOLVER = "resolver";
  @SerializedName(SERIALIZED_NAME_RESOLVER)
  @javax.annotation.Nullable
  private User resolver;

  public ParentComment() {
  }

  public ParentComment type(@javax.annotation.Nonnull TypeEnum type) {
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


  public ParentComment id(@javax.annotation.Nonnull String id) {
    this.id = id;
    return this;
  }

  /**
   * The ID of the comment.  You can use this ID to create replies to the comment using the [Create reply API](https://www.canva.dev/docs/connect/api-reference/comments/create-reply/).
   * @return id
   */
  @javax.annotation.Nonnull
  public String getId() {
    return id;
  }

  public void setId(@javax.annotation.Nonnull String id) {
    this.id = id;
  }


  @Deprecated
  public ParentComment attachedTo(@javax.annotation.Nullable DesignCommentObject attachedTo) {
    this.attachedTo = attachedTo;
    return this;
  }

  /**
   * Get attachedTo
   * @return attachedTo
   * @deprecated
   */
  @Deprecated
  @javax.annotation.Nullable
  public DesignCommentObject getAttachedTo() {
    return attachedTo;
  }

  @Deprecated
  public void setAttachedTo(@javax.annotation.Nullable DesignCommentObject attachedTo) {
    this.attachedTo = attachedTo;
  }


  public ParentComment message(@javax.annotation.Nonnull String message) {
    this.message = message;
    return this;
  }

  /**
   * The comment message. This is the comment body shown in the Canva UI. User mentions are shown here in the format &#x60;[user_id:team_id]&#x60;.
   * @return message
   */
  @javax.annotation.Nonnull
  public String getMessage() {
    return message;
  }

  public void setMessage(@javax.annotation.Nonnull String message) {
    this.message = message;
  }


  public ParentComment author(@javax.annotation.Nonnull User author) {
    this.author = author;
    return this;
  }

  /**
   * Get author
   * @return author
   */
  @javax.annotation.Nonnull
  public User getAuthor() {
    return author;
  }

  public void setAuthor(@javax.annotation.Nonnull User author) {
    this.author = author;
  }


  public ParentComment createdAt(@javax.annotation.Nullable Long createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  /**
   * When the comment or reply was created, as a Unix timestamp (in seconds since the Unix Epoch).
   * @return createdAt
   */
  @javax.annotation.Nullable
  public Long getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(@javax.annotation.Nullable Long createdAt) {
    this.createdAt = createdAt;
  }


  public ParentComment updatedAt(@javax.annotation.Nullable Long updatedAt) {
    this.updatedAt = updatedAt;
    return this;
  }

  /**
   * When the comment or reply was last updated, as a Unix timestamp (in seconds since the Unix Epoch).
   * @return updatedAt
   */
  @javax.annotation.Nullable
  public Long getUpdatedAt() {
    return updatedAt;
  }

  public void setUpdatedAt(@javax.annotation.Nullable Long updatedAt) {
    this.updatedAt = updatedAt;
  }


  @Deprecated
  public ParentComment mentions(@javax.annotation.Nonnull Map<String, TeamUser> mentions) {
    this.mentions = mentions;
    return this;
  }

  public ParentComment putMentionsItem(String key, TeamUser mentionsItem) {
    if (this.mentions == null) {
      this.mentions = new HashMap<>();
    }
    this.mentions.put(key, mentionsItem);
    return this;
  }

  /**
   * The Canva users mentioned in the comment.
   * @return mentions
   * @deprecated
   */
  @Deprecated
  @javax.annotation.Nonnull
  public Map<String, TeamUser> getMentions() {
    return mentions;
  }

  @Deprecated
  public void setMentions(@javax.annotation.Nonnull Map<String, TeamUser> mentions) {
    this.mentions = mentions;
  }


  public ParentComment assignee(@javax.annotation.Nullable User assignee) {
    this.assignee = assignee;
    return this;
  }

  /**
   * Get assignee
   * @return assignee
   */
  @javax.annotation.Nullable
  public User getAssignee() {
    return assignee;
  }

  public void setAssignee(@javax.annotation.Nullable User assignee) {
    this.assignee = assignee;
  }


  public ParentComment resolver(@javax.annotation.Nullable User resolver) {
    this.resolver = resolver;
    return this;
  }

  /**
   * Get resolver
   * @return resolver
   */
  @javax.annotation.Nullable
  public User getResolver() {
    return resolver;
  }

  public void setResolver(@javax.annotation.Nullable User resolver) {
    this.resolver = resolver;
  }



  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ParentComment parentComment = (ParentComment) o;
    return Objects.equals(this.type, parentComment.type) &&
        Objects.equals(this.id, parentComment.id) &&
        Objects.equals(this.attachedTo, parentComment.attachedTo) &&
        Objects.equals(this.message, parentComment.message) &&
        Objects.equals(this.author, parentComment.author) &&
        Objects.equals(this.createdAt, parentComment.createdAt) &&
        Objects.equals(this.updatedAt, parentComment.updatedAt) &&
        Objects.equals(this.mentions, parentComment.mentions) &&
        Objects.equals(this.assignee, parentComment.assignee) &&
        Objects.equals(this.resolver, parentComment.resolver);
  }

  @Override
  public int hashCode() {
    return Objects.hash(type, id, attachedTo, message, author, createdAt, updatedAt, mentions, assignee, resolver);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ParentComment {\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    attachedTo: ").append(toIndentedString(attachedTo)).append("\n");
    sb.append("    message: ").append(toIndentedString(message)).append("\n");
    sb.append("    author: ").append(toIndentedString(author)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
    sb.append("    mentions: ").append(toIndentedString(mentions)).append("\n");
    sb.append("    assignee: ").append(toIndentedString(assignee)).append("\n");
    sb.append("    resolver: ").append(toIndentedString(resolver)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("type", "id", "attached_to", "message", "author", "created_at", "updated_at", "mentions", "assignee", "resolver"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("type", "id", "message", "author", "mentions"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to ParentComment
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!ParentComment.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in ParentComment is not found in the empty JSON string", ParentComment.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!ParentComment.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `ParentComment` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : ParentComment.openapiRequiredFields) {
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
      if (!jsonObj.get("id").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `id` to be a primitive type in the JSON string but got `%s`", jsonObj.get("id").toString()));
      }
      // validate the optional field `attached_to`
      if (jsonObj.get("attached_to") != null && !jsonObj.get("attached_to").isJsonNull()) {
        DesignCommentObject.validateJsonElement(jsonObj.get("attached_to"));
      }
      if (!jsonObj.get("message").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `message` to be a primitive type in the JSON string but got `%s`", jsonObj.get("message").toString()));
      }
      // validate the required field `author`
      User.validateJsonElement(jsonObj.get("author"));
      // validate the optional field `assignee`
      if (jsonObj.get("assignee") != null && !jsonObj.get("assignee").isJsonNull()) {
        User.validateJsonElement(jsonObj.get("assignee"));
      }
      // validate the optional field `resolver`
      if (jsonObj.get("resolver") != null && !jsonObj.get("resolver").isJsonNull()) {
        User.validateJsonElement(jsonObj.get("resolver"));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!ParentComment.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'ParentComment' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<ParentComment> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(ParentComment.class));

       return (TypeAdapter<T>) new TypeAdapter<ParentComment>() {
           @Override
           public void write(JsonWriter out, ParentComment value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public ParentComment read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of ParentComment given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of ParentComment
   * @throws IOException if the JSON string is invalid with respect to ParentComment
   */
  public static ParentComment fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, ParentComment.class);
  }

  /**
   * Convert an instance of ParentComment to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}


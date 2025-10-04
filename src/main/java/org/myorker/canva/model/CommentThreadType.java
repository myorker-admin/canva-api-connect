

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
 * A comment thread.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-10-04T18:50:05.995085500+05:30[Asia/Calcutta]", comments = "Generator version: 7.14.0")
public class CommentThreadType {
  /**
   * Gets or Sets type
   */
  @JsonAdapter(TypeEnum.Adapter.class)
  public enum TypeEnum {
    COMMENT("comment");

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

  public static final String SERIALIZED_NAME_CONTENT = "content";
  @SerializedName(SERIALIZED_NAME_CONTENT)
  @javax.annotation.Nonnull
  private CommentContent content;

  public static final String SERIALIZED_NAME_MENTIONS = "mentions";
  @SerializedName(SERIALIZED_NAME_MENTIONS)
  @javax.annotation.Nonnull
  private Map<String, UserMention> mentions = new HashMap<>();

  public static final String SERIALIZED_NAME_ASSIGNEE = "assignee";
  @SerializedName(SERIALIZED_NAME_ASSIGNEE)
  @javax.annotation.Nullable
  private User assignee;

  public static final String SERIALIZED_NAME_RESOLVER = "resolver";
  @SerializedName(SERIALIZED_NAME_RESOLVER)
  @javax.annotation.Nullable
  private User resolver;

  public CommentThreadType() {
  }

  public CommentThreadType type(@javax.annotation.Nonnull TypeEnum type) {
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


  public CommentThreadType content(@javax.annotation.Nonnull CommentContent content) {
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


  public CommentThreadType mentions(@javax.annotation.Nonnull Map<String, UserMention> mentions) {
    this.mentions = mentions;
    return this;
  }

  public CommentThreadType putMentionsItem(String key, UserMention mentionsItem) {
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


  public CommentThreadType assignee(@javax.annotation.Nullable User assignee) {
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


  public CommentThreadType resolver(@javax.annotation.Nullable User resolver) {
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
    CommentThreadType commentThreadType = (CommentThreadType) o;
    return Objects.equals(this.type, commentThreadType.type) &&
        Objects.equals(this.content, commentThreadType.content) &&
        Objects.equals(this.mentions, commentThreadType.mentions) &&
        Objects.equals(this.assignee, commentThreadType.assignee) &&
        Objects.equals(this.resolver, commentThreadType.resolver);
  }

  @Override
  public int hashCode() {
    return Objects.hash(type, content, mentions, assignee, resolver);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CommentThreadType {\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    content: ").append(toIndentedString(content)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("type", "content", "mentions", "assignee", "resolver"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("type", "content", "mentions"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to CommentThreadType
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!CommentThreadType.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in CommentThreadType is not found in the empty JSON string", CommentThreadType.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!CommentThreadType.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `CommentThreadType` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : CommentThreadType.openapiRequiredFields) {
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
      // validate the required field `content`
      CommentContent.validateJsonElement(jsonObj.get("content"));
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
       if (!CommentThreadType.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'CommentThreadType' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<CommentThreadType> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(CommentThreadType.class));

       return (TypeAdapter<T>) new TypeAdapter<CommentThreadType>() {
           @Override
           public void write(JsonWriter out, CommentThreadType value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public CommentThreadType read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of CommentThreadType given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of CommentThreadType
   * @throws IOException if the JSON string is invalid with respect to CommentThreadType
   */
  public static CommentThreadType fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, CommentThreadType.class);
  }

  /**
   * Convert an instance of CommentThreadType to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}


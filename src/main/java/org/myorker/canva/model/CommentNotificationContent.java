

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
 * The notification content for when someone comments on a design.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-10-04T18:50:05.995085500+05:30[Asia/Calcutta]", comments = "Generator version: 7.14.0")
public class CommentNotificationContent {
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

  public static final String SERIALIZED_NAME_TRIGGERING_USER = "triggering_user";
  @SerializedName(SERIALIZED_NAME_TRIGGERING_USER)
  @javax.annotation.Nonnull
  private User triggeringUser;

  public static final String SERIALIZED_NAME_RECEIVING_TEAM_USER = "receiving_team_user";
  @SerializedName(SERIALIZED_NAME_RECEIVING_TEAM_USER)
  @javax.annotation.Nonnull
  private TeamUser receivingTeamUser;

  public static final String SERIALIZED_NAME_DESIGN = "design";
  @SerializedName(SERIALIZED_NAME_DESIGN)
  @javax.annotation.Nonnull
  private DesignSummary design;

  public static final String SERIALIZED_NAME_COMMENT_URL = "comment_url";
  @Deprecated
  @SerializedName(SERIALIZED_NAME_COMMENT_URL)
  @javax.annotation.Nullable
  private String commentUrl;

  public static final String SERIALIZED_NAME_COMMENT = "comment";
  @Deprecated
  @SerializedName(SERIALIZED_NAME_COMMENT)
  @javax.annotation.Nullable
  private CommentEventDeprecated comment;

  public static final String SERIALIZED_NAME_COMMENT_EVENT = "comment_event";
  @SerializedName(SERIALIZED_NAME_COMMENT_EVENT)
  @javax.annotation.Nullable
  private CommentEvent commentEvent;

  public CommentNotificationContent() {
  }

  public CommentNotificationContent type(@javax.annotation.Nonnull TypeEnum type) {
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


  public CommentNotificationContent triggeringUser(@javax.annotation.Nonnull User triggeringUser) {
    this.triggeringUser = triggeringUser;
    return this;
  }

  /**
   * Get triggeringUser
   * @return triggeringUser
   */
  @javax.annotation.Nonnull
  public User getTriggeringUser() {
    return triggeringUser;
  }

  public void setTriggeringUser(@javax.annotation.Nonnull User triggeringUser) {
    this.triggeringUser = triggeringUser;
  }


  public CommentNotificationContent receivingTeamUser(@javax.annotation.Nonnull TeamUser receivingTeamUser) {
    this.receivingTeamUser = receivingTeamUser;
    return this;
  }

  /**
   * Get receivingTeamUser
   * @return receivingTeamUser
   */
  @javax.annotation.Nonnull
  public TeamUser getReceivingTeamUser() {
    return receivingTeamUser;
  }

  public void setReceivingTeamUser(@javax.annotation.Nonnull TeamUser receivingTeamUser) {
    this.receivingTeamUser = receivingTeamUser;
  }


  public CommentNotificationContent design(@javax.annotation.Nonnull DesignSummary design) {
    this.design = design;
    return this;
  }

  /**
   * Get design
   * @return design
   */
  @javax.annotation.Nonnull
  public DesignSummary getDesign() {
    return design;
  }

  public void setDesign(@javax.annotation.Nonnull DesignSummary design) {
    this.design = design;
  }


  @Deprecated
  public CommentNotificationContent commentUrl(@javax.annotation.Nullable String commentUrl) {
    this.commentUrl = commentUrl;
    return this;
  }

  /**
   * A URL to the design, focused on the new comment.  The &#x60;comment_url&#x60; property is deprecated. For details of the comment event, use the &#x60;comment_event&#x60; property instead.
   * @return commentUrl
   * @deprecated
   */
  @Deprecated
  @javax.annotation.Nullable
  public String getCommentUrl() {
    return commentUrl;
  }

  @Deprecated
  public void setCommentUrl(@javax.annotation.Nullable String commentUrl) {
    this.commentUrl = commentUrl;
  }


  @Deprecated
  public CommentNotificationContent comment(@javax.annotation.Nullable CommentEventDeprecated comment) {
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
  public CommentEventDeprecated getComment() {
    return comment;
  }

  @Deprecated
  public void setComment(@javax.annotation.Nullable CommentEventDeprecated comment) {
    this.comment = comment;
  }


  public CommentNotificationContent commentEvent(@javax.annotation.Nullable CommentEvent commentEvent) {
    this.commentEvent = commentEvent;
    return this;
  }

  /**
   * Get commentEvent
   * @return commentEvent
   */
  @javax.annotation.Nullable
  public CommentEvent getCommentEvent() {
    return commentEvent;
  }

  public void setCommentEvent(@javax.annotation.Nullable CommentEvent commentEvent) {
    this.commentEvent = commentEvent;
  }



  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CommentNotificationContent commentNotificationContent = (CommentNotificationContent) o;
    return Objects.equals(this.type, commentNotificationContent.type) &&
        Objects.equals(this.triggeringUser, commentNotificationContent.triggeringUser) &&
        Objects.equals(this.receivingTeamUser, commentNotificationContent.receivingTeamUser) &&
        Objects.equals(this.design, commentNotificationContent.design) &&
        Objects.equals(this.commentUrl, commentNotificationContent.commentUrl) &&
        Objects.equals(this.comment, commentNotificationContent.comment) &&
        Objects.equals(this.commentEvent, commentNotificationContent.commentEvent);
  }

  @Override
  public int hashCode() {
    return Objects.hash(type, triggeringUser, receivingTeamUser, design, commentUrl, comment, commentEvent);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CommentNotificationContent {\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    triggeringUser: ").append(toIndentedString(triggeringUser)).append("\n");
    sb.append("    receivingTeamUser: ").append(toIndentedString(receivingTeamUser)).append("\n");
    sb.append("    design: ").append(toIndentedString(design)).append("\n");
    sb.append("    commentUrl: ").append(toIndentedString(commentUrl)).append("\n");
    sb.append("    comment: ").append(toIndentedString(comment)).append("\n");
    sb.append("    commentEvent: ").append(toIndentedString(commentEvent)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("type", "triggering_user", "receiving_team_user", "design", "comment_url", "comment", "comment_event"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("type", "triggering_user", "receiving_team_user", "design"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to CommentNotificationContent
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!CommentNotificationContent.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in CommentNotificationContent is not found in the empty JSON string", CommentNotificationContent.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!CommentNotificationContent.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `CommentNotificationContent` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : CommentNotificationContent.openapiRequiredFields) {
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
      // validate the required field `triggering_user`
      User.validateJsonElement(jsonObj.get("triggering_user"));
      // validate the required field `receiving_team_user`
      TeamUser.validateJsonElement(jsonObj.get("receiving_team_user"));
      // validate the required field `design`
      DesignSummary.validateJsonElement(jsonObj.get("design"));
      if ((jsonObj.get("comment_url") != null && !jsonObj.get("comment_url").isJsonNull()) && !jsonObj.get("comment_url").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `comment_url` to be a primitive type in the JSON string but got `%s`", jsonObj.get("comment_url").toString()));
      }
      // validate the optional field `comment`
      if (jsonObj.get("comment") != null && !jsonObj.get("comment").isJsonNull()) {
        CommentEventDeprecated.validateJsonElement(jsonObj.get("comment"));
      }
      // validate the optional field `comment_event`
      if (jsonObj.get("comment_event") != null && !jsonObj.get("comment_event").isJsonNull()) {
        CommentEvent.validateJsonElement(jsonObj.get("comment_event"));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!CommentNotificationContent.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'CommentNotificationContent' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<CommentNotificationContent> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(CommentNotificationContent.class));

       return (TypeAdapter<T>) new TypeAdapter<CommentNotificationContent>() {
           @Override
           public void write(JsonWriter out, CommentNotificationContent value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public CommentNotificationContent read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of CommentNotificationContent given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of CommentNotificationContent
   * @throws IOException if the JSON string is invalid with respect to CommentNotificationContent
   */
  public static CommentNotificationContent fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, CommentNotificationContent.class);
  }

  /**
   * Convert an instance of CommentNotificationContent to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}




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
 * The notification content for when someone is invited to a [Canva team](https://www.canva.com/help/about-canva-for-teams/).
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-10-04T18:50:05.995085500+05:30[Asia/Calcutta]", comments = "Generator version: 7.14.0")
public class TeamInviteNotificationContent {
  /**
   * Gets or Sets type
   */
  @JsonAdapter(TypeEnum.Adapter.class)
  public enum TypeEnum {
    TEAM_INVITE("team_invite");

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

  public static final String SERIALIZED_NAME_RECEIVING_USER = "receiving_user";
  @SerializedName(SERIALIZED_NAME_RECEIVING_USER)
  @javax.annotation.Nonnull
  private User receivingUser;

  public static final String SERIALIZED_NAME_INVITING_TEAM = "inviting_team";
  @SerializedName(SERIALIZED_NAME_INVITING_TEAM)
  @javax.annotation.Nonnull
  private Team invitingTeam;

  public TeamInviteNotificationContent() {
  }

  public TeamInviteNotificationContent type(@javax.annotation.Nonnull TypeEnum type) {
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


  public TeamInviteNotificationContent triggeringUser(@javax.annotation.Nonnull User triggeringUser) {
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


  public TeamInviteNotificationContent receivingUser(@javax.annotation.Nonnull User receivingUser) {
    this.receivingUser = receivingUser;
    return this;
  }

  /**
   * Get receivingUser
   * @return receivingUser
   */
  @javax.annotation.Nonnull
  public User getReceivingUser() {
    return receivingUser;
  }

  public void setReceivingUser(@javax.annotation.Nonnull User receivingUser) {
    this.receivingUser = receivingUser;
  }


  public TeamInviteNotificationContent invitingTeam(@javax.annotation.Nonnull Team invitingTeam) {
    this.invitingTeam = invitingTeam;
    return this;
  }

  /**
   * Get invitingTeam
   * @return invitingTeam
   */
  @javax.annotation.Nonnull
  public Team getInvitingTeam() {
    return invitingTeam;
  }

  public void setInvitingTeam(@javax.annotation.Nonnull Team invitingTeam) {
    this.invitingTeam = invitingTeam;
  }



  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TeamInviteNotificationContent teamInviteNotificationContent = (TeamInviteNotificationContent) o;
    return Objects.equals(this.type, teamInviteNotificationContent.type) &&
        Objects.equals(this.triggeringUser, teamInviteNotificationContent.triggeringUser) &&
        Objects.equals(this.receivingUser, teamInviteNotificationContent.receivingUser) &&
        Objects.equals(this.invitingTeam, teamInviteNotificationContent.invitingTeam);
  }

  @Override
  public int hashCode() {
    return Objects.hash(type, triggeringUser, receivingUser, invitingTeam);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TeamInviteNotificationContent {\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    triggeringUser: ").append(toIndentedString(triggeringUser)).append("\n");
    sb.append("    receivingUser: ").append(toIndentedString(receivingUser)).append("\n");
    sb.append("    invitingTeam: ").append(toIndentedString(invitingTeam)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("type", "triggering_user", "receiving_user", "inviting_team"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("type", "triggering_user", "receiving_user", "inviting_team"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to TeamInviteNotificationContent
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!TeamInviteNotificationContent.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in TeamInviteNotificationContent is not found in the empty JSON string", TeamInviteNotificationContent.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!TeamInviteNotificationContent.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `TeamInviteNotificationContent` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : TeamInviteNotificationContent.openapiRequiredFields) {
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
      // validate the required field `receiving_user`
      User.validateJsonElement(jsonObj.get("receiving_user"));
      // validate the required field `inviting_team`
      Team.validateJsonElement(jsonObj.get("inviting_team"));
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!TeamInviteNotificationContent.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'TeamInviteNotificationContent' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<TeamInviteNotificationContent> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(TeamInviteNotificationContent.class));

       return (TypeAdapter<T>) new TypeAdapter<TeamInviteNotificationContent>() {
           @Override
           public void write(JsonWriter out, TeamInviteNotificationContent value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public TeamInviteNotificationContent read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of TeamInviteNotificationContent given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of TeamInviteNotificationContent
   * @throws IOException if the JSON string is invalid with respect to TeamInviteNotificationContent
   */
  public static TeamInviteNotificationContent fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, TeamInviteNotificationContent.class);
  }

  /**
   * Convert an instance of TeamInviteNotificationContent to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}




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
 * The notification content when someone does one of the following actions:   - Suggests edits to a design.  - Applies or rejects a suggestion.  - Replies to a suggestion.  - Mentions a user in a reply to a suggestion.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-10-04T18:50:05.995085500+05:30[Asia/Calcutta]", comments = "Generator version: 7.14.0")
public class SuggestionNotificationContent {
  /**
   * Gets or Sets type
   */
  @JsonAdapter(TypeEnum.Adapter.class)
  public enum TypeEnum {
    SUGGESTION("suggestion");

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

  public static final String SERIALIZED_NAME_SUGGESTION_EVENT_TYPE = "suggestion_event_type";
  @SerializedName(SERIALIZED_NAME_SUGGESTION_EVENT_TYPE)
  @javax.annotation.Nonnull
  private SuggestionEventType suggestionEventType;

  public SuggestionNotificationContent() {
  }

  public SuggestionNotificationContent type(@javax.annotation.Nonnull TypeEnum type) {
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


  public SuggestionNotificationContent triggeringUser(@javax.annotation.Nonnull User triggeringUser) {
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


  public SuggestionNotificationContent receivingTeamUser(@javax.annotation.Nonnull TeamUser receivingTeamUser) {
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


  public SuggestionNotificationContent design(@javax.annotation.Nonnull DesignSummary design) {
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


  public SuggestionNotificationContent suggestionEventType(@javax.annotation.Nonnull SuggestionEventType suggestionEventType) {
    this.suggestionEventType = suggestionEventType;
    return this;
  }

  /**
   * Get suggestionEventType
   * @return suggestionEventType
   */
  @javax.annotation.Nonnull
  public SuggestionEventType getSuggestionEventType() {
    return suggestionEventType;
  }

  public void setSuggestionEventType(@javax.annotation.Nonnull SuggestionEventType suggestionEventType) {
    this.suggestionEventType = suggestionEventType;
  }



  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SuggestionNotificationContent suggestionNotificationContent = (SuggestionNotificationContent) o;
    return Objects.equals(this.type, suggestionNotificationContent.type) &&
        Objects.equals(this.triggeringUser, suggestionNotificationContent.triggeringUser) &&
        Objects.equals(this.receivingTeamUser, suggestionNotificationContent.receivingTeamUser) &&
        Objects.equals(this.design, suggestionNotificationContent.design) &&
        Objects.equals(this.suggestionEventType, suggestionNotificationContent.suggestionEventType);
  }

  @Override
  public int hashCode() {
    return Objects.hash(type, triggeringUser, receivingTeamUser, design, suggestionEventType);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SuggestionNotificationContent {\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    triggeringUser: ").append(toIndentedString(triggeringUser)).append("\n");
    sb.append("    receivingTeamUser: ").append(toIndentedString(receivingTeamUser)).append("\n");
    sb.append("    design: ").append(toIndentedString(design)).append("\n");
    sb.append("    suggestionEventType: ").append(toIndentedString(suggestionEventType)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("type", "triggering_user", "receiving_team_user", "design", "suggestion_event_type"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("type", "triggering_user", "receiving_team_user", "design", "suggestion_event_type"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to SuggestionNotificationContent
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!SuggestionNotificationContent.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in SuggestionNotificationContent is not found in the empty JSON string", SuggestionNotificationContent.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!SuggestionNotificationContent.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `SuggestionNotificationContent` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : SuggestionNotificationContent.openapiRequiredFields) {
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
      // validate the required field `suggestion_event_type`
      SuggestionEventType.validateJsonElement(jsonObj.get("suggestion_event_type"));
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!SuggestionNotificationContent.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'SuggestionNotificationContent' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<SuggestionNotificationContent> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(SuggestionNotificationContent.class));

       return (TypeAdapter<T>) new TypeAdapter<SuggestionNotificationContent>() {
           @Override
           public void write(JsonWriter out, SuggestionNotificationContent value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public SuggestionNotificationContent read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of SuggestionNotificationContent given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of SuggestionNotificationContent
   * @throws IOException if the JSON string is invalid with respect to SuggestionNotificationContent
   */
  public static SuggestionNotificationContent fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, SuggestionNotificationContent.class);
  }

  /**
   * Convert an instance of SuggestionNotificationContent to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}


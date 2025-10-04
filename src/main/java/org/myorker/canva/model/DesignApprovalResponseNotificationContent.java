

package org.myorker.canva.model;

import java.util.Objects;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.myorker.canva.JSON;

/**
 * The notification content for when someone approves a design or gives feedback.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-10-04T18:50:05.995085500+05:30[Asia/Calcutta]", comments = "Generator version: 7.14.0")
public class DesignApprovalResponseNotificationContent {
  /**
   * Gets or Sets type
   */
  @JsonAdapter(TypeEnum.Adapter.class)
  public enum TypeEnum {
    DESIGN_APPROVAL_RESPONSE("design_approval_response");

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

  public static final String SERIALIZED_NAME_INITIAL_REQUESTING_USER = "initial_requesting_user";
  @SerializedName(SERIALIZED_NAME_INITIAL_REQUESTING_USER)
  @javax.annotation.Nonnull
  private TeamUser initialRequestingUser;

  public static final String SERIALIZED_NAME_RESPONDING_GROUPS = "responding_groups";
  @SerializedName(SERIALIZED_NAME_RESPONDING_GROUPS)
  @javax.annotation.Nonnull
  private List<Group> respondingGroups = new ArrayList<>();

  public static final String SERIALIZED_NAME_DESIGN = "design";
  @SerializedName(SERIALIZED_NAME_DESIGN)
  @javax.annotation.Nonnull
  private DesignSummary design;

  public static final String SERIALIZED_NAME_APPROVAL_RESPONSE = "approval_response";
  @SerializedName(SERIALIZED_NAME_APPROVAL_RESPONSE)
  @javax.annotation.Nonnull
  private ApprovalResponseAction approvalResponse;

  public DesignApprovalResponseNotificationContent() {
  }

  public DesignApprovalResponseNotificationContent type(@javax.annotation.Nonnull TypeEnum type) {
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


  public DesignApprovalResponseNotificationContent triggeringUser(@javax.annotation.Nonnull User triggeringUser) {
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


  public DesignApprovalResponseNotificationContent receivingTeamUser(@javax.annotation.Nonnull TeamUser receivingTeamUser) {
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


  public DesignApprovalResponseNotificationContent initialRequestingUser(@javax.annotation.Nonnull TeamUser initialRequestingUser) {
    this.initialRequestingUser = initialRequestingUser;
    return this;
  }

  /**
   * Get initialRequestingUser
   * @return initialRequestingUser
   */
  @javax.annotation.Nonnull
  public TeamUser getInitialRequestingUser() {
    return initialRequestingUser;
  }

  public void setInitialRequestingUser(@javax.annotation.Nonnull TeamUser initialRequestingUser) {
    this.initialRequestingUser = initialRequestingUser;
  }


  public DesignApprovalResponseNotificationContent respondingGroups(@javax.annotation.Nonnull List<Group> respondingGroups) {
    this.respondingGroups = respondingGroups;
    return this;
  }

  public DesignApprovalResponseNotificationContent addRespondingGroupsItem(Group respondingGroupsItem) {
    if (this.respondingGroups == null) {
      this.respondingGroups = new ArrayList<>();
    }
    this.respondingGroups.add(respondingGroupsItem);
    return this;
  }

  /**
   * Get respondingGroups
   * @return respondingGroups
   */
  @javax.annotation.Nonnull
  public List<Group> getRespondingGroups() {
    return respondingGroups;
  }

  public void setRespondingGroups(@javax.annotation.Nonnull List<Group> respondingGroups) {
    this.respondingGroups = respondingGroups;
  }


  public DesignApprovalResponseNotificationContent design(@javax.annotation.Nonnull DesignSummary design) {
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


  public DesignApprovalResponseNotificationContent approvalResponse(@javax.annotation.Nonnull ApprovalResponseAction approvalResponse) {
    this.approvalResponse = approvalResponse;
    return this;
  }

  /**
   * Get approvalResponse
   * @return approvalResponse
   */
  @javax.annotation.Nonnull
  public ApprovalResponseAction getApprovalResponse() {
    return approvalResponse;
  }

  public void setApprovalResponse(@javax.annotation.Nonnull ApprovalResponseAction approvalResponse) {
    this.approvalResponse = approvalResponse;
  }



  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DesignApprovalResponseNotificationContent designApprovalResponseNotificationContent = (DesignApprovalResponseNotificationContent) o;
    return Objects.equals(this.type, designApprovalResponseNotificationContent.type) &&
        Objects.equals(this.triggeringUser, designApprovalResponseNotificationContent.triggeringUser) &&
        Objects.equals(this.receivingTeamUser, designApprovalResponseNotificationContent.receivingTeamUser) &&
        Objects.equals(this.initialRequestingUser, designApprovalResponseNotificationContent.initialRequestingUser) &&
        Objects.equals(this.respondingGroups, designApprovalResponseNotificationContent.respondingGroups) &&
        Objects.equals(this.design, designApprovalResponseNotificationContent.design) &&
        Objects.equals(this.approvalResponse, designApprovalResponseNotificationContent.approvalResponse);
  }

  @Override
  public int hashCode() {
    return Objects.hash(type, triggeringUser, receivingTeamUser, initialRequestingUser, respondingGroups, design, approvalResponse);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DesignApprovalResponseNotificationContent {\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    triggeringUser: ").append(toIndentedString(triggeringUser)).append("\n");
    sb.append("    receivingTeamUser: ").append(toIndentedString(receivingTeamUser)).append("\n");
    sb.append("    initialRequestingUser: ").append(toIndentedString(initialRequestingUser)).append("\n");
    sb.append("    respondingGroups: ").append(toIndentedString(respondingGroups)).append("\n");
    sb.append("    design: ").append(toIndentedString(design)).append("\n");
    sb.append("    approvalResponse: ").append(toIndentedString(approvalResponse)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("type", "triggering_user", "receiving_team_user", "initial_requesting_user", "responding_groups", "design", "approval_response"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("type", "triggering_user", "receiving_team_user", "initial_requesting_user", "responding_groups", "design", "approval_response"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to DesignApprovalResponseNotificationContent
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!DesignApprovalResponseNotificationContent.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in DesignApprovalResponseNotificationContent is not found in the empty JSON string", DesignApprovalResponseNotificationContent.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!DesignApprovalResponseNotificationContent.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `DesignApprovalResponseNotificationContent` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : DesignApprovalResponseNotificationContent.openapiRequiredFields) {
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
      // validate the required field `initial_requesting_user`
      TeamUser.validateJsonElement(jsonObj.get("initial_requesting_user"));
      // ensure the json data is an array
      if (!jsonObj.get("responding_groups").isJsonArray()) {
        throw new IllegalArgumentException(String.format("Expected the field `responding_groups` to be an array in the JSON string but got `%s`", jsonObj.get("responding_groups").toString()));
      }

      JsonArray jsonArrayrespondingGroups = jsonObj.getAsJsonArray("responding_groups");
      // validate the required field `responding_groups` (array)
      for (int i = 0; i < jsonArrayrespondingGroups.size(); i++) {
        Group.validateJsonElement(jsonArrayrespondingGroups.get(i));
      };
      // validate the required field `design`
      DesignSummary.validateJsonElement(jsonObj.get("design"));
      // validate the required field `approval_response`
      ApprovalResponseAction.validateJsonElement(jsonObj.get("approval_response"));
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!DesignApprovalResponseNotificationContent.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'DesignApprovalResponseNotificationContent' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<DesignApprovalResponseNotificationContent> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(DesignApprovalResponseNotificationContent.class));

       return (TypeAdapter<T>) new TypeAdapter<DesignApprovalResponseNotificationContent>() {
           @Override
           public void write(JsonWriter out, DesignApprovalResponseNotificationContent value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public DesignApprovalResponseNotificationContent read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of DesignApprovalResponseNotificationContent given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of DesignApprovalResponseNotificationContent
   * @throws IOException if the JSON string is invalid with respect to DesignApprovalResponseNotificationContent
   */
  public static DesignApprovalResponseNotificationContent fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, DesignApprovalResponseNotificationContent.class);
  }

  /**
   * Convert an instance of DesignApprovalResponseNotificationContent to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}


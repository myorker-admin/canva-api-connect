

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
 * The notification content for when someone requests a user to [approve a design](https://www.canva.com/help/get-approval/).
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-10-04T18:50:05.995085500+05:30[Asia/Calcutta]", comments = "Generator version: 7.14.0")
public class DesignApprovalRequestedNotificationContent {
  /**
   * Gets or Sets type
   */
  @JsonAdapter(TypeEnum.Adapter.class)
  public enum TypeEnum {
    DESIGN_APPROVAL_REQUESTED("design_approval_requested");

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

  public static final String SERIALIZED_NAME_INITIAL_REQUESTING_USER = "initial_requesting_user";
  @SerializedName(SERIALIZED_NAME_INITIAL_REQUESTING_USER)
  @javax.annotation.Nonnull
  private TeamUser initialRequestingUser;

  public static final String SERIALIZED_NAME_RECEIVING_TEAM_USER = "receiving_team_user";
  @SerializedName(SERIALIZED_NAME_RECEIVING_TEAM_USER)
  @javax.annotation.Nonnull
  private TeamUser receivingTeamUser;

  public static final String SERIALIZED_NAME_REQUESTED_GROUPS = "requested_groups";
  @SerializedName(SERIALIZED_NAME_REQUESTED_GROUPS)
  @javax.annotation.Nonnull
  private List<Group> requestedGroups = new ArrayList<>();

  public static final String SERIALIZED_NAME_DESIGN = "design";
  @SerializedName(SERIALIZED_NAME_DESIGN)
  @javax.annotation.Nonnull
  private DesignSummary design;

  public static final String SERIALIZED_NAME_APPROVE_URL = "approve_url";
  @SerializedName(SERIALIZED_NAME_APPROVE_URL)
  @javax.annotation.Nonnull
  private String approveUrl;

  public static final String SERIALIZED_NAME_APPROVAL_REQUEST = "approval_request";
  @SerializedName(SERIALIZED_NAME_APPROVAL_REQUEST)
  @javax.annotation.Nonnull
  private ApprovalRequestAction approvalRequest;

  public DesignApprovalRequestedNotificationContent() {
  }

  public DesignApprovalRequestedNotificationContent type(@javax.annotation.Nonnull TypeEnum type) {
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


  public DesignApprovalRequestedNotificationContent triggeringUser(@javax.annotation.Nonnull User triggeringUser) {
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


  public DesignApprovalRequestedNotificationContent initialRequestingUser(@javax.annotation.Nonnull TeamUser initialRequestingUser) {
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


  public DesignApprovalRequestedNotificationContent receivingTeamUser(@javax.annotation.Nonnull TeamUser receivingTeamUser) {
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


  public DesignApprovalRequestedNotificationContent requestedGroups(@javax.annotation.Nonnull List<Group> requestedGroups) {
    this.requestedGroups = requestedGroups;
    return this;
  }

  public DesignApprovalRequestedNotificationContent addRequestedGroupsItem(Group requestedGroupsItem) {
    if (this.requestedGroups == null) {
      this.requestedGroups = new ArrayList<>();
    }
    this.requestedGroups.add(requestedGroupsItem);
    return this;
  }

  /**
   * Get requestedGroups
   * @return requestedGroups
   */
  @javax.annotation.Nonnull
  public List<Group> getRequestedGroups() {
    return requestedGroups;
  }

  public void setRequestedGroups(@javax.annotation.Nonnull List<Group> requestedGroups) {
    this.requestedGroups = requestedGroups;
  }


  public DesignApprovalRequestedNotificationContent design(@javax.annotation.Nonnull DesignSummary design) {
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


  public DesignApprovalRequestedNotificationContent approveUrl(@javax.annotation.Nonnull String approveUrl) {
    this.approveUrl = approveUrl;
    return this;
  }

  /**
   * A URL, which is scoped only to the user requested to review the design, that links to the design with the approval UI opened.
   * @return approveUrl
   */
  @javax.annotation.Nonnull
  public String getApproveUrl() {
    return approveUrl;
  }

  public void setApproveUrl(@javax.annotation.Nonnull String approveUrl) {
    this.approveUrl = approveUrl;
  }


  public DesignApprovalRequestedNotificationContent approvalRequest(@javax.annotation.Nonnull ApprovalRequestAction approvalRequest) {
    this.approvalRequest = approvalRequest;
    return this;
  }

  /**
   * Get approvalRequest
   * @return approvalRequest
   */
  @javax.annotation.Nonnull
  public ApprovalRequestAction getApprovalRequest() {
    return approvalRequest;
  }

  public void setApprovalRequest(@javax.annotation.Nonnull ApprovalRequestAction approvalRequest) {
    this.approvalRequest = approvalRequest;
  }



  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DesignApprovalRequestedNotificationContent designApprovalRequestedNotificationContent = (DesignApprovalRequestedNotificationContent) o;
    return Objects.equals(this.type, designApprovalRequestedNotificationContent.type) &&
        Objects.equals(this.triggeringUser, designApprovalRequestedNotificationContent.triggeringUser) &&
        Objects.equals(this.initialRequestingUser, designApprovalRequestedNotificationContent.initialRequestingUser) &&
        Objects.equals(this.receivingTeamUser, designApprovalRequestedNotificationContent.receivingTeamUser) &&
        Objects.equals(this.requestedGroups, designApprovalRequestedNotificationContent.requestedGroups) &&
        Objects.equals(this.design, designApprovalRequestedNotificationContent.design) &&
        Objects.equals(this.approveUrl, designApprovalRequestedNotificationContent.approveUrl) &&
        Objects.equals(this.approvalRequest, designApprovalRequestedNotificationContent.approvalRequest);
  }

  @Override
  public int hashCode() {
    return Objects.hash(type, triggeringUser, initialRequestingUser, receivingTeamUser, requestedGroups, design, approveUrl, approvalRequest);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DesignApprovalRequestedNotificationContent {\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    triggeringUser: ").append(toIndentedString(triggeringUser)).append("\n");
    sb.append("    initialRequestingUser: ").append(toIndentedString(initialRequestingUser)).append("\n");
    sb.append("    receivingTeamUser: ").append(toIndentedString(receivingTeamUser)).append("\n");
    sb.append("    requestedGroups: ").append(toIndentedString(requestedGroups)).append("\n");
    sb.append("    design: ").append(toIndentedString(design)).append("\n");
    sb.append("    approveUrl: ").append(toIndentedString(approveUrl)).append("\n");
    sb.append("    approvalRequest: ").append(toIndentedString(approvalRequest)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("type", "triggering_user", "initial_requesting_user", "receiving_team_user", "requested_groups", "design", "approve_url", "approval_request"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("type", "triggering_user", "initial_requesting_user", "receiving_team_user", "requested_groups", "design", "approve_url", "approval_request"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to DesignApprovalRequestedNotificationContent
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!DesignApprovalRequestedNotificationContent.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in DesignApprovalRequestedNotificationContent is not found in the empty JSON string", DesignApprovalRequestedNotificationContent.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!DesignApprovalRequestedNotificationContent.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `DesignApprovalRequestedNotificationContent` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : DesignApprovalRequestedNotificationContent.openapiRequiredFields) {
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
      // validate the required field `initial_requesting_user`
      TeamUser.validateJsonElement(jsonObj.get("initial_requesting_user"));
      // validate the required field `receiving_team_user`
      TeamUser.validateJsonElement(jsonObj.get("receiving_team_user"));
      // ensure the json data is an array
      if (!jsonObj.get("requested_groups").isJsonArray()) {
        throw new IllegalArgumentException(String.format("Expected the field `requested_groups` to be an array in the JSON string but got `%s`", jsonObj.get("requested_groups").toString()));
      }

      JsonArray jsonArrayrequestedGroups = jsonObj.getAsJsonArray("requested_groups");
      // validate the required field `requested_groups` (array)
      for (int i = 0; i < jsonArrayrequestedGroups.size(); i++) {
        Group.validateJsonElement(jsonArrayrequestedGroups.get(i));
      };
      // validate the required field `design`
      DesignSummary.validateJsonElement(jsonObj.get("design"));
      if (!jsonObj.get("approve_url").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `approve_url` to be a primitive type in the JSON string but got `%s`", jsonObj.get("approve_url").toString()));
      }
      // validate the required field `approval_request`
      ApprovalRequestAction.validateJsonElement(jsonObj.get("approval_request"));
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!DesignApprovalRequestedNotificationContent.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'DesignApprovalRequestedNotificationContent' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<DesignApprovalRequestedNotificationContent> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(DesignApprovalRequestedNotificationContent.class));

       return (TypeAdapter<T>) new TypeAdapter<DesignApprovalRequestedNotificationContent>() {
           @Override
           public void write(JsonWriter out, DesignApprovalRequestedNotificationContent value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public DesignApprovalRequestedNotificationContent read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of DesignApprovalRequestedNotificationContent given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of DesignApprovalRequestedNotificationContent
   * @throws IOException if the JSON string is invalid with respect to DesignApprovalRequestedNotificationContent
   */
  public static DesignApprovalRequestedNotificationContent fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, DesignApprovalRequestedNotificationContent.class);
  }

  /**
   * Convert an instance of DesignApprovalRequestedNotificationContent to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}


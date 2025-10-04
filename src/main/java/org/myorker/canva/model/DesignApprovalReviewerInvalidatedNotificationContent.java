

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
 * The notification content for when a reviewer in a design is invalidated.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-10-04T18:50:05.995085500+05:30[Asia/Calcutta]", comments = "Generator version: 7.14.0")
public class DesignApprovalReviewerInvalidatedNotificationContent {
  /**
   * Gets or Sets type
   */
  @JsonAdapter(TypeEnum.Adapter.class)
  public enum TypeEnum {
    DESIGN_APPROVAL_REVIEWER_INVALIDATED("design_approval_reviewer_invalidated");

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

  public static final String SERIALIZED_NAME_RECEIVING_TEAM_USER = "receiving_team_user";
  @SerializedName(SERIALIZED_NAME_RECEIVING_TEAM_USER)
  @javax.annotation.Nonnull
  private TeamUserSummary receivingTeamUser;

  public static final String SERIALIZED_NAME_DESIGN = "design";
  @SerializedName(SERIALIZED_NAME_DESIGN)
  @javax.annotation.Nonnull
  private DesignSummary design;

  public DesignApprovalReviewerInvalidatedNotificationContent() {
  }

  public DesignApprovalReviewerInvalidatedNotificationContent type(@javax.annotation.Nonnull TypeEnum type) {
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


  public DesignApprovalReviewerInvalidatedNotificationContent receivingTeamUser(@javax.annotation.Nonnull TeamUserSummary receivingTeamUser) {
    this.receivingTeamUser = receivingTeamUser;
    return this;
  }

  /**
   * Get receivingTeamUser
   * @return receivingTeamUser
   */
  @javax.annotation.Nonnull
  public TeamUserSummary getReceivingTeamUser() {
    return receivingTeamUser;
  }

  public void setReceivingTeamUser(@javax.annotation.Nonnull TeamUserSummary receivingTeamUser) {
    this.receivingTeamUser = receivingTeamUser;
  }


  public DesignApprovalReviewerInvalidatedNotificationContent design(@javax.annotation.Nonnull DesignSummary design) {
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



  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DesignApprovalReviewerInvalidatedNotificationContent designApprovalReviewerInvalidatedNotificationContent = (DesignApprovalReviewerInvalidatedNotificationContent) o;
    return Objects.equals(this.type, designApprovalReviewerInvalidatedNotificationContent.type) &&
        Objects.equals(this.receivingTeamUser, designApprovalReviewerInvalidatedNotificationContent.receivingTeamUser) &&
        Objects.equals(this.design, designApprovalReviewerInvalidatedNotificationContent.design);
  }

  @Override
  public int hashCode() {
    return Objects.hash(type, receivingTeamUser, design);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DesignApprovalReviewerInvalidatedNotificationContent {\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    receivingTeamUser: ").append(toIndentedString(receivingTeamUser)).append("\n");
    sb.append("    design: ").append(toIndentedString(design)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("type", "receiving_team_user", "design"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("type", "receiving_team_user", "design"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to DesignApprovalReviewerInvalidatedNotificationContent
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!DesignApprovalReviewerInvalidatedNotificationContent.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in DesignApprovalReviewerInvalidatedNotificationContent is not found in the empty JSON string", DesignApprovalReviewerInvalidatedNotificationContent.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!DesignApprovalReviewerInvalidatedNotificationContent.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `DesignApprovalReviewerInvalidatedNotificationContent` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : DesignApprovalReviewerInvalidatedNotificationContent.openapiRequiredFields) {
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
      // validate the required field `receiving_team_user`
      TeamUserSummary.validateJsonElement(jsonObj.get("receiving_team_user"));
      // validate the required field `design`
      DesignSummary.validateJsonElement(jsonObj.get("design"));
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!DesignApprovalReviewerInvalidatedNotificationContent.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'DesignApprovalReviewerInvalidatedNotificationContent' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<DesignApprovalReviewerInvalidatedNotificationContent> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(DesignApprovalReviewerInvalidatedNotificationContent.class));

       return (TypeAdapter<T>) new TypeAdapter<DesignApprovalReviewerInvalidatedNotificationContent>() {
           @Override
           public void write(JsonWriter out, DesignApprovalReviewerInvalidatedNotificationContent value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public DesignApprovalReviewerInvalidatedNotificationContent read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of DesignApprovalReviewerInvalidatedNotificationContent given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of DesignApprovalReviewerInvalidatedNotificationContent
   * @throws IOException if the JSON string is invalid with respect to DesignApprovalReviewerInvalidatedNotificationContent
   */
  public static DesignApprovalReviewerInvalidatedNotificationContent fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, DesignApprovalReviewerInvalidatedNotificationContent.class);
  }

  /**
   * Convert an instance of DesignApprovalReviewerInvalidatedNotificationContent to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}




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
 * UsersMeResponse
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-10-04T18:50:05.995085500+05:30[Asia/Calcutta]", comments = "Generator version: 7.14.0")
public class UsersMeResponse {
  public static final String SERIALIZED_NAME_TEAM_USER = "team_user";
  @SerializedName(SERIALIZED_NAME_TEAM_USER)
  @javax.annotation.Nonnull
  private TeamUserSummary teamUser;

  public UsersMeResponse() {
  }

  public UsersMeResponse teamUser(@javax.annotation.Nonnull TeamUserSummary teamUser) {
    this.teamUser = teamUser;
    return this;
  }

  /**
   * Get teamUser
   * @return teamUser
   */
  @javax.annotation.Nonnull
  public TeamUserSummary getTeamUser() {
    return teamUser;
  }

  public void setTeamUser(@javax.annotation.Nonnull TeamUserSummary teamUser) {
    this.teamUser = teamUser;
  }



  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    UsersMeResponse usersMeResponse = (UsersMeResponse) o;
    return Objects.equals(this.teamUser, usersMeResponse.teamUser);
  }

  @Override
  public int hashCode() {
    return Objects.hash(teamUser);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class UsersMeResponse {\n");
    sb.append("    teamUser: ").append(toIndentedString(teamUser)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("team_user"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("team_user"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to UsersMeResponse
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!UsersMeResponse.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in UsersMeResponse is not found in the empty JSON string", UsersMeResponse.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!UsersMeResponse.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `UsersMeResponse` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : UsersMeResponse.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      // validate the required field `team_user`
      TeamUserSummary.validateJsonElement(jsonObj.get("team_user"));
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!UsersMeResponse.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'UsersMeResponse' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<UsersMeResponse> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(UsersMeResponse.class));

       return (TypeAdapter<T>) new TypeAdapter<UsersMeResponse>() {
           @Override
           public void write(JsonWriter out, UsersMeResponse value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public UsersMeResponse read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of UsersMeResponse given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of UsersMeResponse
   * @throws IOException if the JSON string is invalid with respect to UsersMeResponse
   */
  public static UsersMeResponse fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, UsersMeResponse.class);
  }

  /**
   * Convert an instance of UsersMeResponse to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}


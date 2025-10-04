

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
 * Event type for a suggestion that has been rejected.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-10-04T18:50:05.995085500+05:30[Asia/Calcutta]", comments = "Generator version: 7.14.0")
public class RejectedSuggestionEventType {
  /**
   * Gets or Sets type
   */
  @JsonAdapter(TypeEnum.Adapter.class)
  public enum TypeEnum {
    REJECTED("rejected");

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

  public static final String SERIALIZED_NAME_SUGGESTION_URL = "suggestion_url";
  @SerializedName(SERIALIZED_NAME_SUGGESTION_URL)
  @javax.annotation.Nonnull
  private String suggestionUrl;

  public static final String SERIALIZED_NAME_SUGGESTION = "suggestion";
  @SerializedName(SERIALIZED_NAME_SUGGESTION)
  @javax.annotation.Nonnull
  private Thread suggestion;

  public RejectedSuggestionEventType() {
  }

  public RejectedSuggestionEventType type(@javax.annotation.Nonnull TypeEnum type) {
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


  public RejectedSuggestionEventType suggestionUrl(@javax.annotation.Nonnull String suggestionUrl) {
    this.suggestionUrl = suggestionUrl;
    return this;
  }

  /**
   * A URL to the design, focused on the suggestion.
   * @return suggestionUrl
   */
  @javax.annotation.Nonnull
  public String getSuggestionUrl() {
    return suggestionUrl;
  }

  public void setSuggestionUrl(@javax.annotation.Nonnull String suggestionUrl) {
    this.suggestionUrl = suggestionUrl;
  }


  public RejectedSuggestionEventType suggestion(@javax.annotation.Nonnull Thread suggestion) {
    this.suggestion = suggestion;
    return this;
  }

  /**
   * Get suggestion
   * @return suggestion
   */
  @javax.annotation.Nonnull
  public Thread getSuggestion() {
    return suggestion;
  }

  public void setSuggestion(@javax.annotation.Nonnull Thread suggestion) {
    this.suggestion = suggestion;
  }



  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RejectedSuggestionEventType rejectedSuggestionEventType = (RejectedSuggestionEventType) o;
    return Objects.equals(this.type, rejectedSuggestionEventType.type) &&
        Objects.equals(this.suggestionUrl, rejectedSuggestionEventType.suggestionUrl) &&
        Objects.equals(this.suggestion, rejectedSuggestionEventType.suggestion);
  }

  @Override
  public int hashCode() {
    return Objects.hash(type, suggestionUrl, suggestion);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RejectedSuggestionEventType {\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    suggestionUrl: ").append(toIndentedString(suggestionUrl)).append("\n");
    sb.append("    suggestion: ").append(toIndentedString(suggestion)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("type", "suggestion_url", "suggestion"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("type", "suggestion_url", "suggestion"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to RejectedSuggestionEventType
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!RejectedSuggestionEventType.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in RejectedSuggestionEventType is not found in the empty JSON string", RejectedSuggestionEventType.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!RejectedSuggestionEventType.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `RejectedSuggestionEventType` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : RejectedSuggestionEventType.openapiRequiredFields) {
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
      if (!jsonObj.get("suggestion_url").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `suggestion_url` to be a primitive type in the JSON string but got `%s`", jsonObj.get("suggestion_url").toString()));
      }
      // validate the required field `suggestion`
      Thread.validateJsonElement(jsonObj.get("suggestion"));
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!RejectedSuggestionEventType.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'RejectedSuggestionEventType' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<RejectedSuggestionEventType> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(RejectedSuggestionEventType.class));

       return (TypeAdapter<T>) new TypeAdapter<RejectedSuggestionEventType>() {
           @Override
           public void write(JsonWriter out, RejectedSuggestionEventType value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public RejectedSuggestionEventType read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of RejectedSuggestionEventType given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of RejectedSuggestionEventType
   * @throws IOException if the JSON string is invalid with respect to RejectedSuggestionEventType
   */
  public static RejectedSuggestionEventType fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, RejectedSuggestionEventType.class);
  }

  /**
   * Convert an instance of RejectedSuggestionEventType to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}


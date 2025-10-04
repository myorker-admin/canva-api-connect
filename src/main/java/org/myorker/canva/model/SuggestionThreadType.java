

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
 * A suggestion thread.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-10-04T18:50:05.995085500+05:30[Asia/Calcutta]", comments = "Generator version: 7.14.0")
public class SuggestionThreadType {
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

  public static final String SERIALIZED_NAME_SUGGESTED_EDITS = "suggested_edits";
  @SerializedName(SERIALIZED_NAME_SUGGESTED_EDITS)
  @javax.annotation.Nonnull
  private List<SuggestedEdit> suggestedEdits = new ArrayList<>();

  public static final String SERIALIZED_NAME_STATUS = "status";
  @SerializedName(SERIALIZED_NAME_STATUS)
  @javax.annotation.Nonnull
  private SuggestionStatus status;

  public SuggestionThreadType() {
  }

  public SuggestionThreadType type(@javax.annotation.Nonnull TypeEnum type) {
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


  public SuggestionThreadType suggestedEdits(@javax.annotation.Nonnull List<SuggestedEdit> suggestedEdits) {
    this.suggestedEdits = suggestedEdits;
    return this;
  }

  public SuggestionThreadType addSuggestedEditsItem(SuggestedEdit suggestedEditsItem) {
    if (this.suggestedEdits == null) {
      this.suggestedEdits = new ArrayList<>();
    }
    this.suggestedEdits.add(suggestedEditsItem);
    return this;
  }

  /**
   * Get suggestedEdits
   * @return suggestedEdits
   */
  @javax.annotation.Nonnull
  public List<SuggestedEdit> getSuggestedEdits() {
    return suggestedEdits;
  }

  public void setSuggestedEdits(@javax.annotation.Nonnull List<SuggestedEdit> suggestedEdits) {
    this.suggestedEdits = suggestedEdits;
  }


  public SuggestionThreadType status(@javax.annotation.Nonnull SuggestionStatus status) {
    this.status = status;
    return this;
  }

  /**
   * Get status
   * @return status
   */
  @javax.annotation.Nonnull
  public SuggestionStatus getStatus() {
    return status;
  }

  public void setStatus(@javax.annotation.Nonnull SuggestionStatus status) {
    this.status = status;
  }



  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SuggestionThreadType suggestionThreadType = (SuggestionThreadType) o;
    return Objects.equals(this.type, suggestionThreadType.type) &&
        Objects.equals(this.suggestedEdits, suggestionThreadType.suggestedEdits) &&
        Objects.equals(this.status, suggestionThreadType.status);
  }

  @Override
  public int hashCode() {
    return Objects.hash(type, suggestedEdits, status);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SuggestionThreadType {\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    suggestedEdits: ").append(toIndentedString(suggestedEdits)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("type", "suggested_edits", "status"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("type", "suggested_edits", "status"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to SuggestionThreadType
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!SuggestionThreadType.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in SuggestionThreadType is not found in the empty JSON string", SuggestionThreadType.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!SuggestionThreadType.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `SuggestionThreadType` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : SuggestionThreadType.openapiRequiredFields) {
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
      // ensure the json data is an array
      if (!jsonObj.get("suggested_edits").isJsonArray()) {
        throw new IllegalArgumentException(String.format("Expected the field `suggested_edits` to be an array in the JSON string but got `%s`", jsonObj.get("suggested_edits").toString()));
      }

      JsonArray jsonArraysuggestedEdits = jsonObj.getAsJsonArray("suggested_edits");
      // validate the required field `suggested_edits` (array)
      for (int i = 0; i < jsonArraysuggestedEdits.size(); i++) {
        SuggestedEdit.validateJsonElement(jsonArraysuggestedEdits.get(i));
      };
      // validate the required field `status`
      SuggestionStatus.validateJsonElement(jsonObj.get("status"));
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!SuggestionThreadType.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'SuggestionThreadType' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<SuggestionThreadType> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(SuggestionThreadType.class));

       return (TypeAdapter<T>) new TypeAdapter<SuggestionThreadType>() {
           @Override
           public void write(JsonWriter out, SuggestionThreadType value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public SuggestionThreadType read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of SuggestionThreadType given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of SuggestionThreadType
   * @throws IOException if the JSON string is invalid with respect to SuggestionThreadType
   */
  public static SuggestionThreadType fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, SuggestionThreadType.class);
  }

  /**
   * Convert an instance of SuggestionThreadType to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}


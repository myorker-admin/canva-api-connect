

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
 * Body parameters for starting a resize job for a design. It must include a design ID, and one of the supported design type.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-10-04T18:50:05.995085500+05:30[Asia/Calcutta]", comments = "Generator version: 7.14.0")
public class CreateDesignResizeJobRequest {
  public static final String SERIALIZED_NAME_DESIGN_ID = "design_id";
  @SerializedName(SERIALIZED_NAME_DESIGN_ID)
  @javax.annotation.Nonnull
  private String designId;

  public static final String SERIALIZED_NAME_DESIGN_TYPE = "design_type";
  @SerializedName(SERIALIZED_NAME_DESIGN_TYPE)
  @javax.annotation.Nonnull
  private DesignTypeInput designType;

  public CreateDesignResizeJobRequest() {
  }

  public CreateDesignResizeJobRequest designId(@javax.annotation.Nonnull String designId) {
    this.designId = designId;
    return this;
  }

  /**
   * The design ID.
   * @return designId
   */
  @javax.annotation.Nonnull
  public String getDesignId() {
    return designId;
  }

  public void setDesignId(@javax.annotation.Nonnull String designId) {
    this.designId = designId;
  }


  public CreateDesignResizeJobRequest designType(@javax.annotation.Nonnull DesignTypeInput designType) {
    this.designType = designType;
    return this;
  }

  /**
   * Get designType
   * @return designType
   */
  @javax.annotation.Nonnull
  public DesignTypeInput getDesignType() {
    return designType;
  }

  public void setDesignType(@javax.annotation.Nonnull DesignTypeInput designType) {
    this.designType = designType;
  }



  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CreateDesignResizeJobRequest createDesignResizeJobRequest = (CreateDesignResizeJobRequest) o;
    return Objects.equals(this.designId, createDesignResizeJobRequest.designId) &&
        Objects.equals(this.designType, createDesignResizeJobRequest.designType);
  }

  @Override
  public int hashCode() {
    return Objects.hash(designId, designType);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CreateDesignResizeJobRequest {\n");
    sb.append("    designId: ").append(toIndentedString(designId)).append("\n");
    sb.append("    designType: ").append(toIndentedString(designType)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("design_id", "design_type"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("design_id", "design_type"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to CreateDesignResizeJobRequest
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!CreateDesignResizeJobRequest.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in CreateDesignResizeJobRequest is not found in the empty JSON string", CreateDesignResizeJobRequest.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!CreateDesignResizeJobRequest.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `CreateDesignResizeJobRequest` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : CreateDesignResizeJobRequest.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (!jsonObj.get("design_id").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `design_id` to be a primitive type in the JSON string but got `%s`", jsonObj.get("design_id").toString()));
      }
      // validate the required field `design_type`
      DesignTypeInput.validateJsonElement(jsonObj.get("design_type"));
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!CreateDesignResizeJobRequest.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'CreateDesignResizeJobRequest' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<CreateDesignResizeJobRequest> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(CreateDesignResizeJobRequest.class));

       return (TypeAdapter<T>) new TypeAdapter<CreateDesignResizeJobRequest>() {
           @Override
           public void write(JsonWriter out, CreateDesignResizeJobRequest value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public CreateDesignResizeJobRequest read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of CreateDesignResizeJobRequest given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of CreateDesignResizeJobRequest
   * @throws IOException if the JSON string is invalid with respect to CreateDesignResizeJobRequest
   */
  public static CreateDesignResizeJobRequest fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, CreateDesignResizeJobRequest.class);
  }

  /**
   * Convert an instance of CreateDesignResizeJobRequest to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}


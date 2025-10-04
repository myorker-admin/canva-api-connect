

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
 * Body parameters for creating a new design. At least one of &#x60;design_type&#x60; or &#x60;asset_id&#x60; must be defined to create a new design.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-10-04T18:50:05.995085500+05:30[Asia/Calcutta]", comments = "Generator version: 7.14.0")
public class CreateDesignRequest {
  public static final String SERIALIZED_NAME_DESIGN_TYPE = "design_type";
  @SerializedName(SERIALIZED_NAME_DESIGN_TYPE)
  @javax.annotation.Nullable
  private DesignTypeInput designType;

  public static final String SERIALIZED_NAME_ASSET_ID = "asset_id";
  @SerializedName(SERIALIZED_NAME_ASSET_ID)
  @javax.annotation.Nullable
  private String assetId;

  public static final String SERIALIZED_NAME_TITLE = "title";
  @SerializedName(SERIALIZED_NAME_TITLE)
  @javax.annotation.Nullable
  private String title;

  public CreateDesignRequest() {
  }

  public CreateDesignRequest designType(@javax.annotation.Nullable DesignTypeInput designType) {
    this.designType = designType;
    return this;
  }

  /**
   * Get designType
   * @return designType
   */
  @javax.annotation.Nullable
  public DesignTypeInput getDesignType() {
    return designType;
  }

  public void setDesignType(@javax.annotation.Nullable DesignTypeInput designType) {
    this.designType = designType;
  }


  public CreateDesignRequest assetId(@javax.annotation.Nullable String assetId) {
    this.assetId = assetId;
    return this;
  }

  /**
   * The ID of an asset to insert into the created design. Currently, this only supports image assets.
   * @return assetId
   */
  @javax.annotation.Nullable
  public String getAssetId() {
    return assetId;
  }

  public void setAssetId(@javax.annotation.Nullable String assetId) {
    this.assetId = assetId;
  }


  public CreateDesignRequest title(@javax.annotation.Nullable String title) {
    this.title = title;
    return this;
  }

  /**
   * The name of the design.
   * @return title
   */
  @javax.annotation.Nullable
  public String getTitle() {
    return title;
  }

  public void setTitle(@javax.annotation.Nullable String title) {
    this.title = title;
  }



  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CreateDesignRequest createDesignRequest = (CreateDesignRequest) o;
    return Objects.equals(this.designType, createDesignRequest.designType) &&
        Objects.equals(this.assetId, createDesignRequest.assetId) &&
        Objects.equals(this.title, createDesignRequest.title);
  }

  @Override
  public int hashCode() {
    return Objects.hash(designType, assetId, title);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CreateDesignRequest {\n");
    sb.append("    designType: ").append(toIndentedString(designType)).append("\n");
    sb.append("    assetId: ").append(toIndentedString(assetId)).append("\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("design_type", "asset_id", "title"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to CreateDesignRequest
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!CreateDesignRequest.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in CreateDesignRequest is not found in the empty JSON string", CreateDesignRequest.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!CreateDesignRequest.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `CreateDesignRequest` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      // validate the optional field `design_type`
      if (jsonObj.get("design_type") != null && !jsonObj.get("design_type").isJsonNull()) {
        DesignTypeInput.validateJsonElement(jsonObj.get("design_type"));
      }
      if ((jsonObj.get("asset_id") != null && !jsonObj.get("asset_id").isJsonNull()) && !jsonObj.get("asset_id").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `asset_id` to be a primitive type in the JSON string but got `%s`", jsonObj.get("asset_id").toString()));
      }
      if ((jsonObj.get("title") != null && !jsonObj.get("title").isJsonNull()) && !jsonObj.get("title").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `title` to be a primitive type in the JSON string but got `%s`", jsonObj.get("title").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!CreateDesignRequest.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'CreateDesignRequest' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<CreateDesignRequest> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(CreateDesignRequest.class));

       return (TypeAdapter<T>) new TypeAdapter<CreateDesignRequest>() {
           @Override
           public void write(JsonWriter out, CreateDesignRequest value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public CreateDesignRequest read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of CreateDesignRequest given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of CreateDesignRequest
   * @throws IOException if the JSON string is invalid with respect to CreateDesignRequest
   */
  public static CreateDesignRequest fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, CreateDesignRequest.class);
  }

  /**
   * Convert an instance of CreateDesignRequest to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}




package org.myorker.canva.model;

import java.util.Objects;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;

import java.util.HashSet;
import java.util.Set;

import org.myorker.canva.JSON;

/**
 * CreateDesignAutofillJobRequest
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-10-04T18:50:05.995085500+05:30[Asia/Calcutta]", comments = "Generator version: 7.14.0")
public class CreateDesignAutofillJobRequest {
  public static final String SERIALIZED_NAME_BRAND_TEMPLATE_ID = "brand_template_id";
  @SerializedName(SERIALIZED_NAME_BRAND_TEMPLATE_ID)
  @javax.annotation.Nonnull
  private String brandTemplateId;

  public static final String SERIALIZED_NAME_TITLE = "title";
  @SerializedName(SERIALIZED_NAME_TITLE)
  @javax.annotation.Nullable
  private String title;

  public static final String SERIALIZED_NAME_DATA = "data";
  @SerializedName(SERIALIZED_NAME_DATA)
  @javax.annotation.Nonnull
  private Map<String, DatasetValue> data = new HashMap<>();

  public CreateDesignAutofillJobRequest() {
  }

  public CreateDesignAutofillJobRequest brandTemplateId(@javax.annotation.Nonnull String brandTemplateId) {
    this.brandTemplateId = brandTemplateId;
    return this;
  }

  /**
   * ID of the input brand template.
   * @return brandTemplateId
   */
  @javax.annotation.Nonnull
  public String getBrandTemplateId() {
    return brandTemplateId;
  }

  public void setBrandTemplateId(@javax.annotation.Nonnull String brandTemplateId) {
    this.brandTemplateId = brandTemplateId;
  }


  public CreateDesignAutofillJobRequest title(@javax.annotation.Nullable String title) {
    this.title = title;
    return this;
  }

  /**
   * Title to use for the autofilled design.  If no design title is provided, the autofilled design will have the same title as the brand template.
   * @return title
   */
  @javax.annotation.Nullable
  public String getTitle() {
    return title;
  }

  public void setTitle(@javax.annotation.Nullable String title) {
    this.title = title;
  }


  public CreateDesignAutofillJobRequest data(@javax.annotation.Nonnull Map<String, DatasetValue> data) {
    this.data = data;
    return this;
  }

  public CreateDesignAutofillJobRequest putDataItem(String key, DatasetValue dataItem) {
    if (this.data == null) {
      this.data = new HashMap<>();
    }
    this.data.put(key, dataItem);
    return this;
  }

  /**
   * Data object containing the data fields and values to autofill.
   * @return data
   */
  @javax.annotation.Nonnull
  public Map<String, DatasetValue> getData() {
    return data;
  }

  public void setData(@javax.annotation.Nonnull Map<String, DatasetValue> data) {
    this.data = data;
  }



  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CreateDesignAutofillJobRequest createDesignAutofillJobRequest = (CreateDesignAutofillJobRequest) o;
    return Objects.equals(this.brandTemplateId, createDesignAutofillJobRequest.brandTemplateId) &&
        Objects.equals(this.title, createDesignAutofillJobRequest.title) &&
        Objects.equals(this.data, createDesignAutofillJobRequest.data);
  }

  @Override
  public int hashCode() {
    return Objects.hash(brandTemplateId, title, data);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CreateDesignAutofillJobRequest {\n");
    sb.append("    brandTemplateId: ").append(toIndentedString(brandTemplateId)).append("\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
    sb.append("    data: ").append(toIndentedString(data)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("brand_template_id", "title", "data"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("brand_template_id", "data"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to CreateDesignAutofillJobRequest
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!CreateDesignAutofillJobRequest.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in CreateDesignAutofillJobRequest is not found in the empty JSON string", CreateDesignAutofillJobRequest.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!CreateDesignAutofillJobRequest.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `CreateDesignAutofillJobRequest` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : CreateDesignAutofillJobRequest.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (!jsonObj.get("brand_template_id").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `brand_template_id` to be a primitive type in the JSON string but got `%s`", jsonObj.get("brand_template_id").toString()));
      }
      if ((jsonObj.get("title") != null && !jsonObj.get("title").isJsonNull()) && !jsonObj.get("title").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `title` to be a primitive type in the JSON string but got `%s`", jsonObj.get("title").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!CreateDesignAutofillJobRequest.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'CreateDesignAutofillJobRequest' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<CreateDesignAutofillJobRequest> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(CreateDesignAutofillJobRequest.class));

       return (TypeAdapter<T>) new TypeAdapter<CreateDesignAutofillJobRequest>() {
           @Override
           public void write(JsonWriter out, CreateDesignAutofillJobRequest value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public CreateDesignAutofillJobRequest read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of CreateDesignAutofillJobRequest given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of CreateDesignAutofillJobRequest
   * @throws IOException if the JSON string is invalid with respect to CreateDesignAutofillJobRequest
   */
  public static CreateDesignAutofillJobRequest fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, CreateDesignAutofillJobRequest.class);
  }

  /**
   * Convert an instance of CreateDesignAutofillJobRequest to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}


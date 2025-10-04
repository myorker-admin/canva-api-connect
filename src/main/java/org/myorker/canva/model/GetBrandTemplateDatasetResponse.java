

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
 * Successful response from a &#x60;getBrandTemplateDataset&#x60; request.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-10-04T18:50:05.995085500+05:30[Asia/Calcutta]", comments = "Generator version: 7.14.0")
public class GetBrandTemplateDatasetResponse {
  public static final String SERIALIZED_NAME_DATASET = "dataset";
  @SerializedName(SERIALIZED_NAME_DATASET)
  @javax.annotation.Nullable
  private Map<String, DataField> dataset = new HashMap<>();

  public GetBrandTemplateDatasetResponse() {
  }

  public GetBrandTemplateDatasetResponse dataset(@javax.annotation.Nullable Map<String, DataField> dataset) {
    this.dataset = dataset;
    return this;
  }

  public GetBrandTemplateDatasetResponse putDatasetItem(String key, DataField datasetItem) {
    if (this.dataset == null) {
      this.dataset = new HashMap<>();
    }
    this.dataset.put(key, datasetItem);
    return this;
  }

  /**
   * The dataset definition for the brand template. The dataset definition contains the data inputs available for use with the [Create design autofill job API](https://www.canva.dev/docs/connect/api-reference/autofills/create-design-autofill-job/).
   * @return dataset
   */
  @javax.annotation.Nullable
  public Map<String, DataField> getDataset() {
    return dataset;
  }

  public void setDataset(@javax.annotation.Nullable Map<String, DataField> dataset) {
    this.dataset = dataset;
  }



  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    GetBrandTemplateDatasetResponse getBrandTemplateDatasetResponse = (GetBrandTemplateDatasetResponse) o;
    return Objects.equals(this.dataset, getBrandTemplateDatasetResponse.dataset);
  }

  @Override
  public int hashCode() {
    return Objects.hash(dataset);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class GetBrandTemplateDatasetResponse {\n");
    sb.append("    dataset: ").append(toIndentedString(dataset)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("dataset"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to GetBrandTemplateDatasetResponse
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!GetBrandTemplateDatasetResponse.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in GetBrandTemplateDatasetResponse is not found in the empty JSON string", GetBrandTemplateDatasetResponse.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!GetBrandTemplateDatasetResponse.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `GetBrandTemplateDatasetResponse` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!GetBrandTemplateDatasetResponse.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'GetBrandTemplateDatasetResponse' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<GetBrandTemplateDatasetResponse> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(GetBrandTemplateDatasetResponse.class));

       return (TypeAdapter<T>) new TypeAdapter<GetBrandTemplateDatasetResponse>() {
           @Override
           public void write(JsonWriter out, GetBrandTemplateDatasetResponse value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public GetBrandTemplateDatasetResponse read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of GetBrandTemplateDatasetResponse given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of GetBrandTemplateDatasetResponse
   * @throws IOException if the JSON string is invalid with respect to GetBrandTemplateDatasetResponse
   */
  public static GetBrandTemplateDatasetResponse fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, GetBrandTemplateDatasetResponse.class);
  }

  /**
   * Convert an instance of GetBrandTemplateDatasetResponse to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}


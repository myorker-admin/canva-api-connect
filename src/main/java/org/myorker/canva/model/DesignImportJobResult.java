

package org.myorker.canva.model;

import java.util.Objects;
import com.google.gson.TypeAdapter;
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
 * DesignImportJobResult
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-10-04T18:50:05.995085500+05:30[Asia/Calcutta]", comments = "Generator version: 7.14.0")
public class DesignImportJobResult {
  public static final String SERIALIZED_NAME_DESIGNS = "designs";
  @SerializedName(SERIALIZED_NAME_DESIGNS)
  @javax.annotation.Nonnull
  private List<DesignSummary> designs = new ArrayList<>();

  public DesignImportJobResult() {
  }

  public DesignImportJobResult designs(@javax.annotation.Nonnull List<DesignSummary> designs) {
    this.designs = designs;
    return this;
  }

  public DesignImportJobResult addDesignsItem(DesignSummary designsItem) {
    if (this.designs == null) {
      this.designs = new ArrayList<>();
    }
    this.designs.add(designsItem);
    return this;
  }

  /**
   * A list of designs imported from the external file. It usually contains one item. Imports with a large number of pages or assets are split into multiple designs.
   * @return designs
   */
  @javax.annotation.Nonnull
  public List<DesignSummary> getDesigns() {
    return designs;
  }

  public void setDesigns(@javax.annotation.Nonnull List<DesignSummary> designs) {
    this.designs = designs;
  }



  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DesignImportJobResult designImportJobResult = (DesignImportJobResult) o;
    return Objects.equals(this.designs, designImportJobResult.designs);
  }

  @Override
  public int hashCode() {
    return Objects.hash(designs);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DesignImportJobResult {\n");
    sb.append("    designs: ").append(toIndentedString(designs)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("designs"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("designs"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to DesignImportJobResult
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!DesignImportJobResult.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in DesignImportJobResult is not found in the empty JSON string", DesignImportJobResult.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!DesignImportJobResult.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `DesignImportJobResult` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : DesignImportJobResult.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      // ensure the json data is an array
      if (!jsonObj.get("designs").isJsonArray()) {
        throw new IllegalArgumentException(String.format("Expected the field `designs` to be an array in the JSON string but got `%s`", jsonObj.get("designs").toString()));
      }

      JsonArray jsonArraydesigns = jsonObj.getAsJsonArray("designs");
      // validate the required field `designs` (array)
      for (int i = 0; i < jsonArraydesigns.size(); i++) {
        DesignSummary.validateJsonElement(jsonArraydesigns.get(i));
      };
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!DesignImportJobResult.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'DesignImportJobResult' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<DesignImportJobResult> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(DesignImportJobResult.class));

       return (TypeAdapter<T>) new TypeAdapter<DesignImportJobResult>() {
           @Override
           public void write(JsonWriter out, DesignImportJobResult value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public DesignImportJobResult read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of DesignImportJobResult given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of DesignImportJobResult
   * @throws IOException if the JSON string is invalid with respect to DesignImportJobResult
   */
  public static DesignImportJobResult fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, DesignImportJobResult.class);
  }

  /**
   * Convert an instance of DesignImportJobResult to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}


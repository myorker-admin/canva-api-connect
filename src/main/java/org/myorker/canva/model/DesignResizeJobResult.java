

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
 * Design has been created and saved to user&#39;s root ([projects](https://www.canva.com/help/find-designs-and-folders/)) folder.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-10-04T18:50:05.995085500+05:30[Asia/Calcutta]", comments = "Generator version: 7.14.0")
public class DesignResizeJobResult {
  public static final String SERIALIZED_NAME_DESIGN = "design";
  @SerializedName(SERIALIZED_NAME_DESIGN)
  @javax.annotation.Nonnull
  private DesignSummary design;

  public DesignResizeJobResult() {
  }

  public DesignResizeJobResult design(@javax.annotation.Nonnull DesignSummary design) {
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
    DesignResizeJobResult designResizeJobResult = (DesignResizeJobResult) o;
    return Objects.equals(this.design, designResizeJobResult.design);
  }

  @Override
  public int hashCode() {
    return Objects.hash(design);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DesignResizeJobResult {\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("design"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("design"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to DesignResizeJobResult
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!DesignResizeJobResult.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in DesignResizeJobResult is not found in the empty JSON string", DesignResizeJobResult.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!DesignResizeJobResult.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `DesignResizeJobResult` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : DesignResizeJobResult.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      // validate the required field `design`
      DesignSummary.validateJsonElement(jsonObj.get("design"));
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!DesignResizeJobResult.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'DesignResizeJobResult' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<DesignResizeJobResult> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(DesignResizeJobResult.class));

       return (TypeAdapter<T>) new TypeAdapter<DesignResizeJobResult>() {
           @Override
           public void write(JsonWriter out, DesignResizeJobResult value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public DesignResizeJobResult read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of DesignResizeJobResult given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of DesignResizeJobResult
   * @throws IOException if the JSON string is invalid with respect to DesignResizeJobResult
   */
  public static DesignResizeJobResult fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, DesignResizeJobResult.class);
  }

  /**
   * Convert an instance of DesignResizeJobResult to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}


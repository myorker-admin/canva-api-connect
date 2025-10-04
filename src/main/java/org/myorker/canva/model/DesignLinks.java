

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
 * A temporary set of URLs for viewing or editing the design.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-10-04T18:50:05.995085500+05:30[Asia/Calcutta]", comments = "Generator version: 7.14.0")
public class DesignLinks {
  public static final String SERIALIZED_NAME_EDIT_URL = "edit_url";
  @SerializedName(SERIALIZED_NAME_EDIT_URL)
  @javax.annotation.Nonnull
  private String editUrl;

  public static final String SERIALIZED_NAME_VIEW_URL = "view_url";
  @SerializedName(SERIALIZED_NAME_VIEW_URL)
  @javax.annotation.Nonnull
  private String viewUrl;

  public DesignLinks() {
  }

  public DesignLinks editUrl(@javax.annotation.Nonnull String editUrl) {
    this.editUrl = editUrl;
    return this;
  }

  /**
   * A temporary editing URL for the design. This URL is only accessible to the user that made the API request, and is designed to support [return navigation](https://www.canva.dev/docs/connect/return-navigation-guide/) workflows.  NOTE: This is not a permanent URL, it is only valid for 30 days.
   * @return editUrl
   */
  @javax.annotation.Nonnull
  public String getEditUrl() {
    return editUrl;
  }

  public void setEditUrl(@javax.annotation.Nonnull String editUrl) {
    this.editUrl = editUrl;
  }


  public DesignLinks viewUrl(@javax.annotation.Nonnull String viewUrl) {
    this.viewUrl = viewUrl;
    return this;
  }

  /**
   * A temporary viewing URL for the design. This URL is only accessible to the user that made the API request, and is designed to support [return navigation](https://www.canva.dev/docs/connect/return-navigation-guide/) workflows.  NOTE: This is not a permanent URL, it is only valid for 30 days. 
   * @return viewUrl
   */
  @javax.annotation.Nonnull
  public String getViewUrl() {
    return viewUrl;
  }

  public void setViewUrl(@javax.annotation.Nonnull String viewUrl) {
    this.viewUrl = viewUrl;
  }



  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DesignLinks designLinks = (DesignLinks) o;
    return Objects.equals(this.editUrl, designLinks.editUrl) &&
        Objects.equals(this.viewUrl, designLinks.viewUrl);
  }

  @Override
  public int hashCode() {
    return Objects.hash(editUrl, viewUrl);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DesignLinks {\n");
    sb.append("    editUrl: ").append(toIndentedString(editUrl)).append("\n");
    sb.append("    viewUrl: ").append(toIndentedString(viewUrl)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("edit_url", "view_url"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("edit_url", "view_url"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to DesignLinks
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!DesignLinks.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in DesignLinks is not found in the empty JSON string", DesignLinks.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!DesignLinks.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `DesignLinks` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : DesignLinks.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (!jsonObj.get("edit_url").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `edit_url` to be a primitive type in the JSON string but got `%s`", jsonObj.get("edit_url").toString()));
      }
      if (!jsonObj.get("view_url").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `view_url` to be a primitive type in the JSON string but got `%s`", jsonObj.get("view_url").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!DesignLinks.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'DesignLinks' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<DesignLinks> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(DesignLinks.class));

       return (TypeAdapter<T>) new TypeAdapter<DesignLinks>() {
           @Override
           public void write(JsonWriter out, DesignLinks value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public DesignLinks read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of DesignLinks given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of DesignLinks
   * @throws IOException if the JSON string is invalid with respect to DesignLinks
   */
  public static DesignLinks fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, DesignLinks.class);
  }

  /**
   * Convert an instance of DesignLinks to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}


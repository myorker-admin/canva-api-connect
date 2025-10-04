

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
 * An object representing a brand template with associated metadata.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-10-04T18:50:05.995085500+05:30[Asia/Calcutta]", comments = "Generator version: 7.14.0")
public class BrandTemplate {
  public static final String SERIALIZED_NAME_ID = "id";
  @SerializedName(SERIALIZED_NAME_ID)
  @javax.annotation.Nonnull
  private String id;

  public static final String SERIALIZED_NAME_TITLE = "title";
  @SerializedName(SERIALIZED_NAME_TITLE)
  @javax.annotation.Nonnull
  private String title;

  public static final String SERIALIZED_NAME_VIEW_URL = "view_url";
  @SerializedName(SERIALIZED_NAME_VIEW_URL)
  @javax.annotation.Nonnull
  private String viewUrl;

  public static final String SERIALIZED_NAME_CREATE_URL = "create_url";
  @SerializedName(SERIALIZED_NAME_CREATE_URL)
  @javax.annotation.Nonnull
  private String createUrl;

  public static final String SERIALIZED_NAME_THUMBNAIL = "thumbnail";
  @SerializedName(SERIALIZED_NAME_THUMBNAIL)
  @javax.annotation.Nullable
  private Thumbnail thumbnail;

  public static final String SERIALIZED_NAME_CREATED_AT = "created_at";
  @SerializedName(SERIALIZED_NAME_CREATED_AT)
  @javax.annotation.Nonnull
  private Long createdAt;

  public static final String SERIALIZED_NAME_UPDATED_AT = "updated_at";
  @SerializedName(SERIALIZED_NAME_UPDATED_AT)
  @javax.annotation.Nonnull
  private Long updatedAt;

  public BrandTemplate() {
  }

  public BrandTemplate id(@javax.annotation.Nonnull String id) {
    this.id = id;
    return this;
  }

  /**
   * The brand template ID.
   * @return id
   */
  @javax.annotation.Nonnull
  public String getId() {
    return id;
  }

  public void setId(@javax.annotation.Nonnull String id) {
    this.id = id;
  }


  public BrandTemplate title(@javax.annotation.Nonnull String title) {
    this.title = title;
    return this;
  }

  /**
   * The brand template title, as shown in the Canva UI.
   * @return title
   */
  @javax.annotation.Nonnull
  public String getTitle() {
    return title;
  }

  public void setTitle(@javax.annotation.Nonnull String title) {
    this.title = title;
  }


  public BrandTemplate viewUrl(@javax.annotation.Nonnull String viewUrl) {
    this.viewUrl = viewUrl;
    return this;
  }

  /**
   * A URL Canva users can visit to view the brand template.
   * @return viewUrl
   */
  @javax.annotation.Nonnull
  public String getViewUrl() {
    return viewUrl;
  }

  public void setViewUrl(@javax.annotation.Nonnull String viewUrl) {
    this.viewUrl = viewUrl;
  }


  public BrandTemplate createUrl(@javax.annotation.Nonnull String createUrl) {
    this.createUrl = createUrl;
    return this;
  }

  /**
   * A URL Canva users can visit to create a new design from the template.
   * @return createUrl
   */
  @javax.annotation.Nonnull
  public String getCreateUrl() {
    return createUrl;
  }

  public void setCreateUrl(@javax.annotation.Nonnull String createUrl) {
    this.createUrl = createUrl;
  }


  public BrandTemplate thumbnail(@javax.annotation.Nullable Thumbnail thumbnail) {
    this.thumbnail = thumbnail;
    return this;
  }

  /**
   * Get thumbnail
   * @return thumbnail
   */
  @javax.annotation.Nullable
  public Thumbnail getThumbnail() {
    return thumbnail;
  }

  public void setThumbnail(@javax.annotation.Nullable Thumbnail thumbnail) {
    this.thumbnail = thumbnail;
  }


  public BrandTemplate createdAt(@javax.annotation.Nonnull Long createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  /**
   * When the brand template was created, as a Unix timestamp (in seconds since the Unix Epoch).
   * @return createdAt
   */
  @javax.annotation.Nonnull
  public Long getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(@javax.annotation.Nonnull Long createdAt) {
    this.createdAt = createdAt;
  }


  public BrandTemplate updatedAt(@javax.annotation.Nonnull Long updatedAt) {
    this.updatedAt = updatedAt;
    return this;
  }

  /**
   * When the brand template was last updated, as a Unix timestamp (in seconds since the Unix Epoch).
   * @return updatedAt
   */
  @javax.annotation.Nonnull
  public Long getUpdatedAt() {
    return updatedAt;
  }

  public void setUpdatedAt(@javax.annotation.Nonnull Long updatedAt) {
    this.updatedAt = updatedAt;
  }



  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    BrandTemplate brandTemplate = (BrandTemplate) o;
    return Objects.equals(this.id, brandTemplate.id) &&
        Objects.equals(this.title, brandTemplate.title) &&
        Objects.equals(this.viewUrl, brandTemplate.viewUrl) &&
        Objects.equals(this.createUrl, brandTemplate.createUrl) &&
        Objects.equals(this.thumbnail, brandTemplate.thumbnail) &&
        Objects.equals(this.createdAt, brandTemplate.createdAt) &&
        Objects.equals(this.updatedAt, brandTemplate.updatedAt);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, title, viewUrl, createUrl, thumbnail, createdAt, updatedAt);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class BrandTemplate {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
    sb.append("    viewUrl: ").append(toIndentedString(viewUrl)).append("\n");
    sb.append("    createUrl: ").append(toIndentedString(createUrl)).append("\n");
    sb.append("    thumbnail: ").append(toIndentedString(thumbnail)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("id", "title", "view_url", "create_url", "thumbnail", "created_at", "updated_at"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("id", "title", "view_url", "create_url", "created_at", "updated_at"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to BrandTemplate
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!BrandTemplate.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in BrandTemplate is not found in the empty JSON string", BrandTemplate.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!BrandTemplate.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `BrandTemplate` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : BrandTemplate.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (!jsonObj.get("id").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `id` to be a primitive type in the JSON string but got `%s`", jsonObj.get("id").toString()));
      }
      if (!jsonObj.get("title").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `title` to be a primitive type in the JSON string but got `%s`", jsonObj.get("title").toString()));
      }
      if (!jsonObj.get("view_url").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `view_url` to be a primitive type in the JSON string but got `%s`", jsonObj.get("view_url").toString()));
      }
      if (!jsonObj.get("create_url").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `create_url` to be a primitive type in the JSON string but got `%s`", jsonObj.get("create_url").toString()));
      }
      // validate the optional field `thumbnail`
      if (jsonObj.get("thumbnail") != null && !jsonObj.get("thumbnail").isJsonNull()) {
        Thumbnail.validateJsonElement(jsonObj.get("thumbnail"));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!BrandTemplate.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'BrandTemplate' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<BrandTemplate> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(BrandTemplate.class));

       return (TypeAdapter<T>) new TypeAdapter<BrandTemplate>() {
           @Override
           public void write(JsonWriter out, BrandTemplate value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public BrandTemplate read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of BrandTemplate given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of BrandTemplate
   * @throws IOException if the JSON string is invalid with respect to BrandTemplate
   */
  public static BrandTemplate fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, BrandTemplate.class);
  }

  /**
   * Convert an instance of BrandTemplate to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}


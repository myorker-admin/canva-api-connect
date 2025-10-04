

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
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.myorker.canva.JSON;

/**
 * Export the design as a PNG. Height or width (or both) may be specified, otherwise the file will be exported at it&#39;s default size. You may also specify whether to export the file losslessly, and whether to export a multi-page design as a single image.  If the user is on the Canva Free plan, the export height and width for a fixed-dimension design can&#39;t be upscaled by more than a factor of &#x60;1.125&#x60;.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-10-04T18:50:05.995085500+05:30[Asia/Calcutta]", comments = "Generator version: 7.14.0")
public class PngExportFormat {
  /**
   * Gets or Sets type
   */
  @JsonAdapter(TypeEnum.Adapter.class)
  public enum TypeEnum {
    PNG("png");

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

  public static final String SERIALIZED_NAME_EXPORT_QUALITY = "export_quality";
  @SerializedName(SERIALIZED_NAME_EXPORT_QUALITY)
  @javax.annotation.Nullable
  private ExportQuality exportQuality = ExportQuality.REGULAR;

  public static final String SERIALIZED_NAME_HEIGHT = "height";
  @SerializedName(SERIALIZED_NAME_HEIGHT)
  @javax.annotation.Nullable
  private Integer height;

  public static final String SERIALIZED_NAME_WIDTH = "width";
  @SerializedName(SERIALIZED_NAME_WIDTH)
  @javax.annotation.Nullable
  private Integer width;

  public static final String SERIALIZED_NAME_LOSSLESS = "lossless";
  @SerializedName(SERIALIZED_NAME_LOSSLESS)
  @javax.annotation.Nullable
  private Boolean lossless = true;

  public static final String SERIALIZED_NAME_TRANSPARENT_BACKGROUND = "transparent_background";
  @SerializedName(SERIALIZED_NAME_TRANSPARENT_BACKGROUND)
  @javax.annotation.Nullable
  private Boolean transparentBackground = false;

  public static final String SERIALIZED_NAME_AS_SINGLE_IMAGE = "as_single_image";
  @SerializedName(SERIALIZED_NAME_AS_SINGLE_IMAGE)
  @javax.annotation.Nullable
  private Boolean asSingleImage = false;

  public static final String SERIALIZED_NAME_PAGES = "pages";
  @SerializedName(SERIALIZED_NAME_PAGES)
  @javax.annotation.Nullable
  private List<Integer> pages = new ArrayList<>();

  public PngExportFormat() {
  }

  public PngExportFormat type(@javax.annotation.Nonnull TypeEnum type) {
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


  public PngExportFormat exportQuality(@javax.annotation.Nullable ExportQuality exportQuality) {
    this.exportQuality = exportQuality;
    return this;
  }

  /**
   * Get exportQuality
   * @return exportQuality
   */
  @javax.annotation.Nullable
  public ExportQuality getExportQuality() {
    return exportQuality;
  }

  public void setExportQuality(@javax.annotation.Nullable ExportQuality exportQuality) {
    this.exportQuality = exportQuality;
  }


  public PngExportFormat height(@javax.annotation.Nullable Integer height) {
    this.height = height;
    return this;
  }

  /**
   * Specify the height in pixels of the exported image. Note the following behavior:  - If no height or width is specified, the image is exported using the dimensions of the design. - If only one of height or width is specified, then the image is scaled to match that dimension, respecting the design&#39;s aspect ratio. - If both the height and width are specified, but the values don&#39;t match the design&#39;s aspect ratio, the export defaults to the larger dimension.
   * minimum: 40
   * maximum: 25000
   * @return height
   */
  @javax.annotation.Nullable
  public Integer getHeight() {
    return height;
  }

  public void setHeight(@javax.annotation.Nullable Integer height) {
    this.height = height;
  }


  public PngExportFormat width(@javax.annotation.Nullable Integer width) {
    this.width = width;
    return this;
  }

  /**
   * Specify the width in pixels of the exported image. Note the following behavior:  - If no width or height is specified, the image is exported using the dimensions of the design. - If only one of width or height is specified, then the image is scaled to match that dimension, respecting the design&#39;s aspect ratio. - If both the width and height are specified, but the values don&#39;t match the design&#39;s aspect ratio, the export defaults to the larger dimension.
   * minimum: 40
   * maximum: 25000
   * @return width
   */
  @javax.annotation.Nullable
  public Integer getWidth() {
    return width;
  }

  public void setWidth(@javax.annotation.Nullable Integer width) {
    this.width = width;
  }


  public PngExportFormat lossless(@javax.annotation.Nullable Boolean lossless) {
    this.lossless = lossless;
    return this;
  }

  /**
   * If set to &#x60;true&#x60; (default), the PNG is exported without compression. If set to &#x60;false&#x60;, the PNG is compressed using a lossy compression algorithm. Lossy PNG compression is only available to users on a Canva plan that has premium features, such as Canva Pro. If the user is on the Canva Free plan and this parameter is set to &#x60;false&#x60;, the export operation will fail.
   * @return lossless
   */
  @javax.annotation.Nullable
  public Boolean getLossless() {
    return lossless;
  }

  public void setLossless(@javax.annotation.Nullable Boolean lossless) {
    this.lossless = lossless;
  }


  public PngExportFormat transparentBackground(@javax.annotation.Nullable Boolean transparentBackground) {
    this.transparentBackground = transparentBackground;
    return this;
  }

  /**
   * If set to &#x60;true&#x60;, the PNG is exported with a transparent background. This option is only available to users on a Canva plan that has premium features, such as Canva Pro. If the user is on the Canva Free plan and this parameter is set to &#x60;true&#x60;, the export operation will fail.
   * @return transparentBackground
   */
  @javax.annotation.Nullable
  public Boolean getTransparentBackground() {
    return transparentBackground;
  }

  public void setTransparentBackground(@javax.annotation.Nullable Boolean transparentBackground) {
    this.transparentBackground = transparentBackground;
  }


  public PngExportFormat asSingleImage(@javax.annotation.Nullable Boolean asSingleImage) {
    this.asSingleImage = asSingleImage;
    return this;
  }

  /**
   * When &#x60;true&#x60;, multi-page designs are merged into a single image. When &#x60;false&#x60; (default), each page is exported as a separate image.
   * @return asSingleImage
   */
  @javax.annotation.Nullable
  public Boolean getAsSingleImage() {
    return asSingleImage;
  }

  public void setAsSingleImage(@javax.annotation.Nullable Boolean asSingleImage) {
    this.asSingleImage = asSingleImage;
  }


  public PngExportFormat pages(@javax.annotation.Nullable List<Integer> pages) {
    this.pages = pages;
    return this;
  }

  public PngExportFormat addPagesItem(Integer pagesItem) {
    if (this.pages == null) {
      this.pages = new ArrayList<>();
    }
    this.pages.add(pagesItem);
    return this;
  }

  /**
   * To specify which pages to export in a multi-page design, provide the page numbers as an array. The first page in a design is page &#x60;1&#x60;. If &#x60;pages&#x60; isn&#39;t specified, all the pages are exported.
   * @return pages
   */
  @javax.annotation.Nullable
  public List<Integer> getPages() {
    return pages;
  }

  public void setPages(@javax.annotation.Nullable List<Integer> pages) {
    this.pages = pages;
  }



  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PngExportFormat pngExportFormat = (PngExportFormat) o;
    return Objects.equals(this.type, pngExportFormat.type) &&
        Objects.equals(this.exportQuality, pngExportFormat.exportQuality) &&
        Objects.equals(this.height, pngExportFormat.height) &&
        Objects.equals(this.width, pngExportFormat.width) &&
        Objects.equals(this.lossless, pngExportFormat.lossless) &&
        Objects.equals(this.transparentBackground, pngExportFormat.transparentBackground) &&
        Objects.equals(this.asSingleImage, pngExportFormat.asSingleImage) &&
        Objects.equals(this.pages, pngExportFormat.pages);
  }

  @Override
  public int hashCode() {
    return Objects.hash(type, exportQuality, height, width, lossless, transparentBackground, asSingleImage, pages);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PngExportFormat {\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    exportQuality: ").append(toIndentedString(exportQuality)).append("\n");
    sb.append("    height: ").append(toIndentedString(height)).append("\n");
    sb.append("    width: ").append(toIndentedString(width)).append("\n");
    sb.append("    lossless: ").append(toIndentedString(lossless)).append("\n");
    sb.append("    transparentBackground: ").append(toIndentedString(transparentBackground)).append("\n");
    sb.append("    asSingleImage: ").append(toIndentedString(asSingleImage)).append("\n");
    sb.append("    pages: ").append(toIndentedString(pages)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("type", "export_quality", "height", "width", "lossless", "transparent_background", "as_single_image", "pages"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("type"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to PngExportFormat
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!PngExportFormat.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in PngExportFormat is not found in the empty JSON string", PngExportFormat.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!PngExportFormat.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `PngExportFormat` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : PngExportFormat.openapiRequiredFields) {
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
      // validate the optional field `export_quality`
      if (jsonObj.get("export_quality") != null && !jsonObj.get("export_quality").isJsonNull()) {
        ExportQuality.validateJsonElement(jsonObj.get("export_quality"));
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("pages") != null && !jsonObj.get("pages").isJsonNull() && !jsonObj.get("pages").isJsonArray()) {
        throw new IllegalArgumentException(String.format("Expected the field `pages` to be an array in the JSON string but got `%s`", jsonObj.get("pages").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!PngExportFormat.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'PngExportFormat' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<PngExportFormat> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(PngExportFormat.class));

       return (TypeAdapter<T>) new TypeAdapter<PngExportFormat>() {
           @Override
           public void write(JsonWriter out, PngExportFormat value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public PngExportFormat read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of PngExportFormat given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of PngExportFormat
   * @throws IOException if the JSON string is invalid with respect to PngExportFormat
   */
  public static PngExportFormat fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, PngExportFormat.class);
  }

  /**
   * Convert an instance of PngExportFormat to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}


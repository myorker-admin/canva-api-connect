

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
 * The available file formats for exporting the design.
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-10-04T18:50:05.995085500+05:30[Asia/Calcutta]", comments = "Generator version: 7.14.0")
public class ExportFormatOptions {
  public static final String SERIALIZED_NAME_PDF = "pdf";
  @SerializedName(SERIALIZED_NAME_PDF)
  @javax.annotation.Nullable
  private Object pdf;

  public static final String SERIALIZED_NAME_JPG = "jpg";
  @SerializedName(SERIALIZED_NAME_JPG)
  @javax.annotation.Nullable
  private Object jpg;

  public static final String SERIALIZED_NAME_PNG = "png";
  @SerializedName(SERIALIZED_NAME_PNG)
  @javax.annotation.Nullable
  private Object png;

  public static final String SERIALIZED_NAME_SVG = "svg";
  @SerializedName(SERIALIZED_NAME_SVG)
  @javax.annotation.Nullable
  private Object svg;

  public static final String SERIALIZED_NAME_PPTX = "pptx";
  @SerializedName(SERIALIZED_NAME_PPTX)
  @javax.annotation.Nullable
  private Object pptx;

  public static final String SERIALIZED_NAME_GIF = "gif";
  @SerializedName(SERIALIZED_NAME_GIF)
  @javax.annotation.Nullable
  private Object gif;

  public static final String SERIALIZED_NAME_MP4 = "mp4";
  @SerializedName(SERIALIZED_NAME_MP4)
  @javax.annotation.Nullable
  private Object mp4;

  public ExportFormatOptions() {
  }

  public ExportFormatOptions pdf(@javax.annotation.Nullable Object pdf) {
    this.pdf = pdf;
    return this;
  }

  /**
   * Whether the design can be exported as a PDF.
   * @return pdf
   */
  @javax.annotation.Nullable
  public Object getPdf() {
    return pdf;
  }

  public void setPdf(@javax.annotation.Nullable Object pdf) {
    this.pdf = pdf;
  }


  public ExportFormatOptions jpg(@javax.annotation.Nullable Object jpg) {
    this.jpg = jpg;
    return this;
  }

  /**
   * Whether the design can be exported as a JPEG.
   * @return jpg
   */
  @javax.annotation.Nullable
  public Object getJpg() {
    return jpg;
  }

  public void setJpg(@javax.annotation.Nullable Object jpg) {
    this.jpg = jpg;
  }


  public ExportFormatOptions png(@javax.annotation.Nullable Object png) {
    this.png = png;
    return this;
  }

  /**
   * Whether the design can be exported as a PNG.
   * @return png
   */
  @javax.annotation.Nullable
  public Object getPng() {
    return png;
  }

  public void setPng(@javax.annotation.Nullable Object png) {
    this.png = png;
  }


  public ExportFormatOptions svg(@javax.annotation.Nullable Object svg) {
    this.svg = svg;
    return this;
  }

  /**
   * Whether the design can be exported as an SVG.
   * @return svg
   */
  @javax.annotation.Nullable
  public Object getSvg() {
    return svg;
  }

  public void setSvg(@javax.annotation.Nullable Object svg) {
    this.svg = svg;
  }


  public ExportFormatOptions pptx(@javax.annotation.Nullable Object pptx) {
    this.pptx = pptx;
    return this;
  }

  /**
   * Whether the design can be exported as a PPTX.
   * @return pptx
   */
  @javax.annotation.Nullable
  public Object getPptx() {
    return pptx;
  }

  public void setPptx(@javax.annotation.Nullable Object pptx) {
    this.pptx = pptx;
  }


  public ExportFormatOptions gif(@javax.annotation.Nullable Object gif) {
    this.gif = gif;
    return this;
  }

  /**
   * Whether the design can be exported as a GIF.
   * @return gif
   */
  @javax.annotation.Nullable
  public Object getGif() {
    return gif;
  }

  public void setGif(@javax.annotation.Nullable Object gif) {
    this.gif = gif;
  }


  public ExportFormatOptions mp4(@javax.annotation.Nullable Object mp4) {
    this.mp4 = mp4;
    return this;
  }

  /**
   * Whether the design can be exported as an MP4.
   * @return mp4
   */
  @javax.annotation.Nullable
  public Object getMp4() {
    return mp4;
  }

  public void setMp4(@javax.annotation.Nullable Object mp4) {
    this.mp4 = mp4;
  }



  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ExportFormatOptions exportFormatOptions = (ExportFormatOptions) o;
    return Objects.equals(this.pdf, exportFormatOptions.pdf) &&
        Objects.equals(this.jpg, exportFormatOptions.jpg) &&
        Objects.equals(this.png, exportFormatOptions.png) &&
        Objects.equals(this.svg, exportFormatOptions.svg) &&
        Objects.equals(this.pptx, exportFormatOptions.pptx) &&
        Objects.equals(this.gif, exportFormatOptions.gif) &&
        Objects.equals(this.mp4, exportFormatOptions.mp4);
  }

  @Override
  public int hashCode() {
    return Objects.hash(pdf, jpg, png, svg, pptx, gif, mp4);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ExportFormatOptions {\n");
    sb.append("    pdf: ").append(toIndentedString(pdf)).append("\n");
    sb.append("    jpg: ").append(toIndentedString(jpg)).append("\n");
    sb.append("    png: ").append(toIndentedString(png)).append("\n");
    sb.append("    svg: ").append(toIndentedString(svg)).append("\n");
    sb.append("    pptx: ").append(toIndentedString(pptx)).append("\n");
    sb.append("    gif: ").append(toIndentedString(gif)).append("\n");
    sb.append("    mp4: ").append(toIndentedString(mp4)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("pdf", "jpg", "png", "svg", "pptx", "gif", "mp4"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to ExportFormatOptions
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!ExportFormatOptions.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in ExportFormatOptions is not found in the empty JSON string", ExportFormatOptions.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!ExportFormatOptions.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `ExportFormatOptions` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!ExportFormatOptions.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'ExportFormatOptions' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<ExportFormatOptions> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(ExportFormatOptions.class));

       return (TypeAdapter<T>) new TypeAdapter<ExportFormatOptions>() {
           @Override
           public void write(JsonWriter out, ExportFormatOptions value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public ExportFormatOptions read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of ExportFormatOptions given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of ExportFormatOptions
   * @throws IOException if the JSON string is invalid with respect to ExportFormatOptions
   */
  public static ExportFormatOptions fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, ExportFormatOptions.class);
  }

  /**
   * Convert an instance of ExportFormatOptions to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}


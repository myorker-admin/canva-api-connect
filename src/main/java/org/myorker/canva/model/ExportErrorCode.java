

package org.myorker.canva.model;

import java.io.IOException;
import com.google.gson.TypeAdapter;
import com.google.gson.JsonElement;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

/**
 * If the export failed, this specifies the reason why it failed.  - &#x60;license_required&#x60;: The design contains [premium elements](https://www.canva.com/help/premium-elements/) that haven&#39;t been purchased. You can either buy the elements or upgrade to a Canva plan (such as Canva Pro) that has premium features, then try again. Alternatively, you can set &#x60;export_quality&#x60; to &#x60;regular&#x60; to export your document in regular quality. - &#x60;approval_required&#x60;: The design requires [reviewer approval](https://www.canva.com/en_au/help/design-approval/) before it can be exported. - &#x60;internal_failure&#x60;: The service encountered an error when exporting your design.
 */
@JsonAdapter(ExportErrorCode.Adapter.class)
public enum ExportErrorCode {
  
  /**
   * The design contains [premium elements](https://www.canva.com/help/premium-elements/) that haven&#39;t been purchased. You can either buy the elements or upgrade to a Canva plan (such as Canva Pro) that has premium features, then try again. Alternatively, you can set &#x60;export_quality&#x60; to &#x60;regular&#x60; to export your document in regular quality.
   */
  LICENSE_REQUIRED("license_required"),
  
  /**
   * The design requires [reviewer approval](https://www.canva.com/en_au/help/design-approval/) before it can be exported.
   */
  APPROVAL_REQUIRED("approval_required"),
  
  /**
   * The service encountered an error when exporting your design.
   */
  INTERNAL_FAILURE("internal_failure");

  private String value;

  ExportErrorCode(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static ExportErrorCode fromValue(String value) {
    for (ExportErrorCode b : ExportErrorCode.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    throw new IllegalArgumentException("Unexpected value '" + value + "'");
  }

  public static class Adapter extends TypeAdapter<ExportErrorCode> {
    @Override
    public void write(final JsonWriter jsonWriter, final ExportErrorCode enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public ExportErrorCode read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return ExportErrorCode.fromValue(value);
    }
  }

  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    ExportErrorCode.fromValue(value);
  }
}


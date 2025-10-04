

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
 * A JSON Web Key Set (JWKS) using the Edwards-curve Digital Signature Algorithm (EdDSA), as described in [RFC-8037](https://www.rfc-editor.org/rfc/rfc8037.html#appendix-A).
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-10-04T18:50:05.995085500+05:30[Asia/Calcutta]", comments = "Generator version: 7.14.0")
public class EdDsaJwk {
  public static final String SERIALIZED_NAME_KID = "kid";
  @SerializedName(SERIALIZED_NAME_KID)
  @javax.annotation.Nonnull
  private String kid;

  public static final String SERIALIZED_NAME_KTY = "kty";
  @SerializedName(SERIALIZED_NAME_KTY)
  @javax.annotation.Nonnull
  private String kty;

  public static final String SERIALIZED_NAME_CRV = "crv";
  @SerializedName(SERIALIZED_NAME_CRV)
  @javax.annotation.Nonnull
  private String crv;

  public static final String SERIALIZED_NAME_X = "x";
  @SerializedName(SERIALIZED_NAME_X)
  @javax.annotation.Nonnull
  private String x;

  public EdDsaJwk() {
  }

  public EdDsaJwk kid(@javax.annotation.Nonnull String kid) {
    this.kid = kid;
    return this;
  }

  /**
   * The &#x60;kid&#x60; (key ID) is a unique identifier for a public key. When the keys used to sign webhooks are rotated, you can use this ID to select the correct key within a JWK Set during the key rollover. The &#x60;kid&#x60; value is case-sensitive.
   * @return kid
   */
  @javax.annotation.Nonnull
  public String getKid() {
    return kid;
  }

  public void setKid(@javax.annotation.Nonnull String kid) {
    this.kid = kid;
  }


  public EdDsaJwk kty(@javax.annotation.Nonnull String kty) {
    this.kty = kty;
    return this;
  }

  /**
   * The &#x60;kty&#x60; (key type) identifies the cryptographic algorithm family used with the key, such as \&quot;RSA\&quot; or \&quot;EC\&quot;. Only Octet Key Pairs (&#x60;OKPs&#x60;) are supported. The &#x60;kty&#x60; value is case-sensitive. For more information on the &#x60;kty&#x60; property and OKPs, see [RFC-8037 — \&quot;kty\&quot; (Key Type) Parameter](https://www.rfc-editor.org/rfc/rfc8037.html#section-2).
   * @return kty
   */
  @javax.annotation.Nonnull
  public String getKty() {
    return kty;
  }

  public void setKty(@javax.annotation.Nonnull String kty) {
    this.kty = kty;
  }


  public EdDsaJwk crv(@javax.annotation.Nonnull String crv) {
    this.crv = crv;
    return this;
  }

  /**
   * The &#x60;crv&#x60; (curve) property identifies the curve used for elliptical curve encryptions. Only \&quot;Ed25519\&quot; is supported. For more information on the &#x60;crv&#x60; property, see [RFC-8037 — Key Type \&quot;OKP\&quot;](https://www.rfc-editor.org/rfc/rfc8037.html#section-2).
   * @return crv
   */
  @javax.annotation.Nonnull
  public String getCrv() {
    return crv;
  }

  public void setCrv(@javax.annotation.Nonnull String crv) {
    this.crv = crv;
  }


  public EdDsaJwk x(@javax.annotation.Nonnull String x) {
    this.x = x;
    return this;
  }

  /**
   * The &#x60;x&#x60; property is the public key of an elliptical curve encryption. The key is Base64urlUInt-encoded. For more information on the &#x60;x&#x60; property, see [RFC-8037 — \&quot;x\&quot; (X Coordinate) Parameter](https://www.rfc-editor.org/rfc/rfc8037#section-2).
   * @return x
   */
  @javax.annotation.Nonnull
  public String getX() {
    return x;
  }

  public void setX(@javax.annotation.Nonnull String x) {
    this.x = x;
  }



  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    EdDsaJwk edDsaJwk = (EdDsaJwk) o;
    return Objects.equals(this.kid, edDsaJwk.kid) &&
        Objects.equals(this.kty, edDsaJwk.kty) &&
        Objects.equals(this.crv, edDsaJwk.crv) &&
        Objects.equals(this.x, edDsaJwk.x);
  }

  @Override
  public int hashCode() {
    return Objects.hash(kid, kty, crv, x);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class EdDsaJwk {\n");
    sb.append("    kid: ").append(toIndentedString(kid)).append("\n");
    sb.append("    kty: ").append(toIndentedString(kty)).append("\n");
    sb.append("    crv: ").append(toIndentedString(crv)).append("\n");
    sb.append("    x: ").append(toIndentedString(x)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("kid", "kty", "crv", "x"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("kid", "kty", "crv", "x"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to EdDsaJwk
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!EdDsaJwk.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in EdDsaJwk is not found in the empty JSON string", EdDsaJwk.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!EdDsaJwk.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `EdDsaJwk` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : EdDsaJwk.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (!jsonObj.get("kid").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `kid` to be a primitive type in the JSON string but got `%s`", jsonObj.get("kid").toString()));
      }
      if (!jsonObj.get("kty").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `kty` to be a primitive type in the JSON string but got `%s`", jsonObj.get("kty").toString()));
      }
      if (!jsonObj.get("crv").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `crv` to be a primitive type in the JSON string but got `%s`", jsonObj.get("crv").toString()));
      }
      if (!jsonObj.get("x").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `x` to be a primitive type in the JSON string but got `%s`", jsonObj.get("x").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!EdDsaJwk.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'EdDsaJwk' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<EdDsaJwk> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(EdDsaJwk.class));

       return (TypeAdapter<T>) new TypeAdapter<EdDsaJwk>() {
           @Override
           public void write(JsonWriter out, EdDsaJwk value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public EdDsaJwk read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of EdDsaJwk given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of EdDsaJwk
   * @throws IOException if the JSON string is invalid with respect to EdDsaJwk
   */
  public static EdDsaJwk fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, EdDsaJwk.class);
  }

  /**
   * Convert an instance of EdDsaJwk to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}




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
 * Introspection result of access or refresh tokens
 */
@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-10-04T18:50:05.995085500+05:30[Asia/Calcutta]", comments = "Generator version: 7.14.0")
public class IntrospectTokenResponse {
  public static final String SERIALIZED_NAME_ACTIVE = "active";
  @SerializedName(SERIALIZED_NAME_ACTIVE)
  @javax.annotation.Nonnull
  private Boolean active;

  public static final String SERIALIZED_NAME_SCOPE = "scope";
  @SerializedName(SERIALIZED_NAME_SCOPE)
  @javax.annotation.Nullable
  private String scope;

  public static final String SERIALIZED_NAME_CLIENT = "client";
  @SerializedName(SERIALIZED_NAME_CLIENT)
  @javax.annotation.Nullable
  private String client;

  public static final String SERIALIZED_NAME_EXP = "exp";
  @SerializedName(SERIALIZED_NAME_EXP)
  @javax.annotation.Nullable
  private Long exp;

  public static final String SERIALIZED_NAME_IAT = "iat";
  @SerializedName(SERIALIZED_NAME_IAT)
  @javax.annotation.Nullable
  private Long iat;

  public static final String SERIALIZED_NAME_NBF = "nbf";
  @SerializedName(SERIALIZED_NAME_NBF)
  @javax.annotation.Nullable
  private Long nbf;

  public static final String SERIALIZED_NAME_JTI = "jti";
  @SerializedName(SERIALIZED_NAME_JTI)
  @javax.annotation.Nullable
  private String jti;

  public static final String SERIALIZED_NAME_SUB = "sub";
  @SerializedName(SERIALIZED_NAME_SUB)
  @javax.annotation.Nullable
  private String sub;

  public IntrospectTokenResponse() {
  }

  public IntrospectTokenResponse active(@javax.annotation.Nonnull Boolean active) {
    this.active = active;
    return this;
  }

  /**
   * Whether the access token is active.  If &#x60;true&#x60;, the access token is valid and active. If &#x60;false&#x60;, the access token is invalid. 
   * @return active
   */
  @javax.annotation.Nonnull
  public Boolean getActive() {
    return active;
  }

  public void setActive(@javax.annotation.Nonnull Boolean active) {
    this.active = active;
  }


  public IntrospectTokenResponse scope(@javax.annotation.Nullable String scope) {
    this.scope = scope;
    return this;
  }

  /**
   * The [scopes](https://www.canva.dev/docs/connect/appendix/scopes/) that the token has been granted.
   * @return scope
   */
  @javax.annotation.Nullable
  public String getScope() {
    return scope;
  }

  public void setScope(@javax.annotation.Nullable String scope) {
    this.scope = scope;
  }


  public IntrospectTokenResponse client(@javax.annotation.Nullable String client) {
    this.client = client;
    return this;
  }

  /**
   * The ID of the client that requested the token.
   * @return client
   */
  @javax.annotation.Nullable
  public String getClient() {
    return client;
  }

  public void setClient(@javax.annotation.Nullable String client) {
    this.client = client;
  }


  public IntrospectTokenResponse exp(@javax.annotation.Nullable Long exp) {
    this.exp = exp;
    return this;
  }

  /**
   * The expiration time of the token, as a [Unix timestamp](https://en.wikipedia.org/wiki/Unix_time) in seconds.
   * @return exp
   */
  @javax.annotation.Nullable
  public Long getExp() {
    return exp;
  }

  public void setExp(@javax.annotation.Nullable Long exp) {
    this.exp = exp;
  }


  public IntrospectTokenResponse iat(@javax.annotation.Nullable Long iat) {
    this.iat = iat;
    return this;
  }

  /**
   * When the token was issued, as a [Unix timestamp](https://en.wikipedia.org/wiki/Unix_time) in seconds.
   * @return iat
   */
  @javax.annotation.Nullable
  public Long getIat() {
    return iat;
  }

  public void setIat(@javax.annotation.Nullable Long iat) {
    this.iat = iat;
  }


  public IntrospectTokenResponse nbf(@javax.annotation.Nullable Long nbf) {
    this.nbf = nbf;
    return this;
  }

  /**
   * The \&quot;not before\&quot; time of the token, which specifies the time before which the access token most not be accepted, as a [Unix timestamp](https://en.wikipedia.org/wiki/Unix_time) in seconds.
   * @return nbf
   */
  @javax.annotation.Nullable
  public Long getNbf() {
    return nbf;
  }

  public void setNbf(@javax.annotation.Nullable Long nbf) {
    this.nbf = nbf;
  }


  public IntrospectTokenResponse jti(@javax.annotation.Nullable String jti) {
    this.jti = jti;
    return this;
  }

  /**
   * A unique ID for the access token.
   * @return jti
   */
  @javax.annotation.Nullable
  public String getJti() {
    return jti;
  }

  public void setJti(@javax.annotation.Nullable String jti) {
    this.jti = jti;
  }


  public IntrospectTokenResponse sub(@javax.annotation.Nullable String sub) {
    this.sub = sub;
    return this;
  }

  /**
   * The subject of the claim. This is the ID of the Canva user that the access token acts on behalf of.  This is an obfuscated value, so a single user has a unique ID for each integration. If the same user authorizes another integration, their ID in that other integration is different. 
   * @return sub
   */
  @javax.annotation.Nullable
  public String getSub() {
    return sub;
  }

  public void setSub(@javax.annotation.Nullable String sub) {
    this.sub = sub;
  }



  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    IntrospectTokenResponse introspectTokenResponse = (IntrospectTokenResponse) o;
    return Objects.equals(this.active, introspectTokenResponse.active) &&
        Objects.equals(this.scope, introspectTokenResponse.scope) &&
        Objects.equals(this.client, introspectTokenResponse.client) &&
        Objects.equals(this.exp, introspectTokenResponse.exp) &&
        Objects.equals(this.iat, introspectTokenResponse.iat) &&
        Objects.equals(this.nbf, introspectTokenResponse.nbf) &&
        Objects.equals(this.jti, introspectTokenResponse.jti) &&
        Objects.equals(this.sub, introspectTokenResponse.sub);
  }

  @Override
  public int hashCode() {
    return Objects.hash(active, scope, client, exp, iat, nbf, jti, sub);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class IntrospectTokenResponse {\n");
    sb.append("    active: ").append(toIndentedString(active)).append("\n");
    sb.append("    scope: ").append(toIndentedString(scope)).append("\n");
    sb.append("    client: ").append(toIndentedString(client)).append("\n");
    sb.append("    exp: ").append(toIndentedString(exp)).append("\n");
    sb.append("    iat: ").append(toIndentedString(iat)).append("\n");
    sb.append("    nbf: ").append(toIndentedString(nbf)).append("\n");
    sb.append("    jti: ").append(toIndentedString(jti)).append("\n");
    sb.append("    sub: ").append(toIndentedString(sub)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("active", "scope", "client", "exp", "iat", "nbf", "jti", "sub"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("active"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to IntrospectTokenResponse
   */
  public static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!IntrospectTokenResponse.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format("The required field(s) %s in IntrospectTokenResponse is not found in the empty JSON string", IntrospectTokenResponse.openapiRequiredFields.toString()));
        }
      }

      Set<Map.Entry<String, JsonElement>> entries = jsonElement.getAsJsonObject().entrySet();
      // check to see if the JSON string contains additional fields
      for (Map.Entry<String, JsonElement> entry : entries) {
        if (!IntrospectTokenResponse.openapiFields.contains(entry.getKey())) {
          throw new IllegalArgumentException(String.format("The field `%s` in the JSON string is not defined in the `IntrospectTokenResponse` properties. JSON: %s", entry.getKey(), jsonElement.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : IntrospectTokenResponse.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format("The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("scope") != null && !jsonObj.get("scope").isJsonNull()) && !jsonObj.get("scope").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `scope` to be a primitive type in the JSON string but got `%s`", jsonObj.get("scope").toString()));
      }
      if ((jsonObj.get("client") != null && !jsonObj.get("client").isJsonNull()) && !jsonObj.get("client").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `client` to be a primitive type in the JSON string but got `%s`", jsonObj.get("client").toString()));
      }
      if ((jsonObj.get("jti") != null && !jsonObj.get("jti").isJsonNull()) && !jsonObj.get("jti").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `jti` to be a primitive type in the JSON string but got `%s`", jsonObj.get("jti").toString()));
      }
      if ((jsonObj.get("sub") != null && !jsonObj.get("sub").isJsonNull()) && !jsonObj.get("sub").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format("Expected the field `sub` to be a primitive type in the JSON string but got `%s`", jsonObj.get("sub").toString()));
      }
  }

  public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!IntrospectTokenResponse.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'IntrospectTokenResponse' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<IntrospectTokenResponse> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(IntrospectTokenResponse.class));

       return (TypeAdapter<T>) new TypeAdapter<IntrospectTokenResponse>() {
           @Override
           public void write(JsonWriter out, IntrospectTokenResponse value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public IntrospectTokenResponse read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }

  /**
   * Create an instance of IntrospectTokenResponse given an JSON string
   *
   * @param jsonString JSON string
   * @return An instance of IntrospectTokenResponse
   * @throws IOException if the JSON string is invalid with respect to IntrospectTokenResponse
   */
  public static IntrospectTokenResponse fromJson(String jsonString) throws IOException {
    return JSON.getGson().fromJson(jsonString, IntrospectTokenResponse.class);
  }

  /**
   * Convert an instance of IntrospectTokenResponse to an JSON string
   *
   * @return JSON string
   */
  public String toJson() {
    return JSON.getGson().toJson(this);
  }
}


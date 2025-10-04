# OauthApi

All URIs are relative to *https://api.canva.com/rest*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**exchangeAccessToken**](OauthApi.md#exchangeAccessToken) | **POST** /v1/oauth/token |  |
| [**introspectToken**](OauthApi.md#introspectToken) | **POST** /v1/oauth/introspect |  |
| [**revokeTokens**](OauthApi.md#revokeTokens) | **POST** /v1/oauth/revoke |  |


<a id="exchangeAccessToken"></a>
# **exchangeAccessToken**
> ExchangeAccessTokenResponse exchangeAccessToken(grantType, codeVerifier, code, clientId, clientSecret, redirectUri, refreshToken, scope)



This endpoint implements the OAuth 2.0 &#x60;token&#x60; endpoint, as part of the Authorization Code flow with Proof Key for Code Exchange (PKCE). For more information, see [Authentication](https://www.canva.dev/docs/connect/authentication/).  To generate an access token, you must provide one of the following:  - An authorization code - A refresh token  Generating a token using either an authorization code or a refresh token allows your integration to act on behalf of a user. You must first [obtain user authorization and get an authorization code](https://www.canva.dev/docs/connect/authentication/#obtain-user-authorization).  Access tokens may be up to 4 KB in size, and are only valid for a specified period of time. The expiry time (currently 4 hours) is shown in the endpoint response and is subject to change.  **Endpoint authentication**  Requests to this endpoint require authentication with your client ID and client secret, using _one_ of the following methods:  - **Basic access authentication** (Recommended): For [basic access authentication](https://en.wikipedia.org/wiki/Basic_access_authentication), the &#x60;{credentials}&#x60; string must be a Base64 encoded value of &#x60;{client id}:{client secret}&#x60;. - **Body parameters**: Provide your integration&#39;s credentials using the &#x60;client_id&#x60; and &#x60;client_secret&#x60; body parameters.  This endpoint can&#39;t be called from a user&#39;s web-browser client because it uses client authentication with client secrets. Requests must come from your integration&#39;s backend, otherwise they&#39;ll be blocked by Canva&#39;s [Cross-Origin Resource Sharing (CORS)](https://developer.mozilla.org/en-US/docs/Web/HTTP/CORS) policy.  **Generate an access token using an authorization code**  To generate an access token with an authorization code, you must:  - Set &#x60;grant_type&#x60; to &#x60;authorization_code&#x60;. - Provide the &#x60;code_verifier&#x60; value that you generated when creating the user authorization URL. - Provide the authorization code you received after the user authorized the integration.  **Generate an access token using a refresh token**  Using the &#x60;refresh_token&#x60; value from a previous user token request, you can get a new access token with the same or smaller scope as the previous one, but with a refreshed expiry time. You will also receive a new refresh token that you can use to refresh the access token again.  To refresh an existing access token, you must:  - Set &#x60;grant_type&#x60; to &#x60;refresh_token&#x60;. - Provide the &#x60;refresh_token&#x60; from a previous token request.

### Example

```java
// Import classes:

import org.myorker.canva.ApiClient;
import org.myorker.canva.Configuration;
import org.myorker.canva.ApiException;
import org.myorker.canva.auth.*;
import org.myorker.canva.api.OauthApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.canva.com/rest");

        // Configure HTTP basic authorization: basicAuth
        HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
        basicAuth.setUsername("YOUR USERNAME");
        basicAuth.setPassword("YOUR PASSWORD");

        OauthApi apiInstance = new OauthApi(defaultClient);
        String grantType = "refresh_token"; // String | For generating an access token using a refresh token.
        String codeVerifier = "codeVerifier_example"; // String | The `code_verifier` value that you generated when creating the user authorization URL.
        String code = "code_example"; // String | The authorization code you received after the user authorized the integration.
        String clientId = "clientId_example"; // String | Your integration's unique ID, for authenticating the request.  NOTE: We recommend that you use basic access authentication instead of specifying `client_id` and `client_secret` as body parameters. 
        String clientSecret = "clientSecret_example"; // String | Your integration's client secret, for authenticating the request. Begins with `cnvca`.  NOTE: We recommend that you use basic access authentication instead of specifying `client_id` and `client_secret` as body parameters. 
        String redirectUri = "redirectUri_example"; // String | Only required if a redirect URL was supplied when you [created the user authorization URL](https://www.canva.dev/docs/connect/authentication/#create-the-authorization-url).  Must be one of those already specified by the client. If not supplied, the first redirect_uri defined for the client will be used by default. 
        String refreshToken = "refreshToken_example"; // String | The refresh token to be exchanged. You can copy this value from the successful response received when generating an access token.
        String scope = "scope_example"; // String | Optional scope value when refreshing an access token. Separate multiple [scopes](https://www.canva.dev/docs/connect/appendix/scopes/) with a single space between each scope.  The requested scope cannot include any permissions not already granted, so this parameter allows you to limit the scope when refreshing a token. If omitted, the scope for the token remains unchanged. 
        try {
            ExchangeAccessTokenResponse result = apiInstance.exchangeAccessToken(grantType, codeVerifier, code, clientId, clientSecret, redirectUri, refreshToken, scope);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OauthApi#exchangeAccessToken");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters

| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **grantType** | **String**| For generating an access token using a refresh token. | [optional] [enum: refresh_token] |
| **codeVerifier** | **String**| The &#x60;code_verifier&#x60; value that you generated when creating the user authorization URL. | [optional] |
| **code** | **String**| The authorization code you received after the user authorized the integration. | [optional] |
| **clientId** | **String**| Your integration&#39;s unique ID, for authenticating the request.  NOTE: We recommend that you use basic access authentication instead of specifying &#x60;client_id&#x60; and &#x60;client_secret&#x60; as body parameters.  | [optional] |
| **clientSecret** | **String**| Your integration&#39;s client secret, for authenticating the request. Begins with &#x60;cnvca&#x60;.  NOTE: We recommend that you use basic access authentication instead of specifying &#x60;client_id&#x60; and &#x60;client_secret&#x60; as body parameters.  | [optional] |
| **redirectUri** | **String**| Only required if a redirect URL was supplied when you [created the user authorization URL](https://www.canva.dev/docs/connect/authentication/#create-the-authorization-url).  Must be one of those already specified by the client. If not supplied, the first redirect_uri defined for the client will be used by default.  | [optional] |
| **refreshToken** | **String**| The refresh token to be exchanged. You can copy this value from the successful response received when generating an access token. | [optional] |
| **scope** | **String**| Optional scope value when refreshing an access token. Separate multiple [scopes](https://www.canva.dev/docs/connect/appendix/scopes/) with a single space between each scope.  The requested scope cannot include any permissions not already granted, so this parameter allows you to limit the scope when refreshing a token. If omitted, the scope for the token remains unchanged.  | [optional] |

### Return type

[**ExchangeAccessTokenResponse**](ExchangeAccessTokenResponse.md)

### Authorization

[basicAuth](../README.md#basicAuth)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **0** | Error Response |  -  |

<a id="introspectToken"></a>
# **introspectToken**
> IntrospectTokenResponse introspectToken(token, clientId, clientSecret)



Introspect an access token to see whether it is valid and active. You can also verify some token properties, such as its claims, scopes, and validity times.  Requests to this endpoint require authentication with your client ID and client secret, using _one_ of the following methods:  - **Basic access authentication** (Recommended): For [basic access authentication](https://en.wikipedia.org/wiki/Basic_access_authentication), the &#x60;{credentials}&#x60; string must be a Base64 encoded value of &#x60;{client id}:{client secret}&#x60;. - **Body parameters**: Provide your integration&#39;s credentials using the &#x60;client_id&#x60; and &#x60;client_secret&#x60; body parameters.  This endpoint can&#39;t be called from a user&#39;s web-browser client because it uses client authentication with client secrets. Requests must come from your integration&#39;s backend, otherwise they&#39;ll be blocked by Canva&#39;s [Cross-Origin Resource Sharing (CORS)](https://developer.mozilla.org/en-US/docs/Web/HTTP/CORS) policy.

### Example

```java
// Import classes:

import org.myorker.canva.ApiClient;
import org.myorker.canva.ApiException;
import org.myorker.canva.Configuration;
import org.myorker.canva.auth.*;
import org.myorker.canva.api.OauthApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.canva.com/rest");

        // Configure HTTP basic authorization: basicAuth
        HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
        basicAuth.setUsername("YOUR USERNAME");
        basicAuth.setPassword("YOUR PASSWORD");

        OauthApi apiInstance = new OauthApi(defaultClient);
        String token = "token_example"; // String | The token to introspect.
        String clientId = "clientId_example"; // String | Your integration's unique ID, for authenticating the request.  NOTE: We recommend that you use basic access authentication instead of specifying `client_id` and `client_secret` as body parameters. 
        String clientSecret = "clientSecret_example"; // String | Your integration's client secret, for authenticating the request. Begins with `cnvca`.  NOTE: We recommend that you use basic access authentication instead of specifying `client_id` and `client_secret` as body parameters. 
        try {
            IntrospectTokenResponse result = apiInstance.introspectToken(token, clientId, clientSecret);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OauthApi#introspectToken");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters

| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **token** | **String**| The token to introspect. | |
| **clientId** | **String**| Your integration&#39;s unique ID, for authenticating the request.  NOTE: We recommend that you use basic access authentication instead of specifying &#x60;client_id&#x60; and &#x60;client_secret&#x60; as body parameters.  | [optional] |
| **clientSecret** | **String**| Your integration&#39;s client secret, for authenticating the request. Begins with &#x60;cnvca&#x60;.  NOTE: We recommend that you use basic access authentication instead of specifying &#x60;client_id&#x60; and &#x60;client_secret&#x60; as body parameters.  | [optional] |

### Return type

[**IntrospectTokenResponse**](IntrospectTokenResponse.md)

### Authorization

[basicAuth](../README.md#basicAuth)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **0** | Error Response |  -  |

<a id="revokeTokens"></a>
# **revokeTokens**
> Object revokeTokens(token, clientId, clientSecret)



Revoke an access token or a refresh token.  If you revoke a _refresh token_, be aware that:  - The refresh token&#39;s lineage is also revoked. This means that access tokens created from that refresh token are also revoked. - The user&#39;s consent for your integration is also revoked. This means that the user must go through the OAuth process again to use your integration.  Requests to this endpoint require authentication with your client ID and client secret, using _one_ of the following methods:  - **Basic access authentication** (Recommended): For [basic access authentication](https://en.wikipedia.org/wiki/Basic_access_authentication), the &#x60;{credentials}&#x60; string must be a Base64 encoded value of &#x60;{client id}:{client secret}&#x60;. - **Body parameters**: Provide your integration&#39;s credentials using the &#x60;client_id&#x60; and &#x60;client_secret&#x60; body parameters.  This endpoint can&#39;t be called from a user&#39;s web-browser client because it uses client authentication with client secrets. Requests must come from your integration&#39;s backend, otherwise they&#39;ll be blocked by Canva&#39;s [Cross-Origin Resource Sharing (CORS)](https://developer.mozilla.org/en-US/docs/Web/HTTP/CORS) policy.

### Example

```java
// Import classes:

import org.myorker.canva.ApiClient;
import org.myorker.canva.Configuration;
import org.myorker.canva.ApiException;
import org.myorker.canva.auth.*;
import org.openapitools.client.models.*;
import org.myorker.canva.api.OauthApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.canva.com/rest");

        // Configure HTTP basic authorization: basicAuth
        HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
        basicAuth.setUsername("YOUR USERNAME");
        basicAuth.setPassword("YOUR PASSWORD");

        OauthApi apiInstance = new OauthApi(defaultClient);
        String token = "token_example"; // String | The token to revoke.
        String clientId = "clientId_example"; // String | Your integration's unique ID, for authenticating the request.  NOTE: We recommend that you use basic access authentication instead of specifying `client_id` and `client_secret` as body parameters. 
        String clientSecret = "clientSecret_example"; // String | Your integration's client secret, for authenticating the request. Begins with `cnvca`.  NOTE: We recommend that you use basic access authentication instead of specifying `client_id` and `client_secret` as body parameters. 
        try {
            Object result = apiInstance.revokeTokens(token, clientId, clientSecret);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling OauthApi#revokeTokens");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters

| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **token** | **String**| The token to revoke. | |
| **clientId** | **String**| Your integration&#39;s unique ID, for authenticating the request.  NOTE: We recommend that you use basic access authentication instead of specifying &#x60;client_id&#x60; and &#x60;client_secret&#x60; as body parameters.  | [optional] |
| **clientSecret** | **String**| Your integration&#39;s client secret, for authenticating the request. Begins with &#x60;cnvca&#x60;.  NOTE: We recommend that you use basic access authentication instead of specifying &#x60;client_id&#x60; and &#x60;client_secret&#x60; as body parameters.  | [optional] |

### Return type

**Object**

### Authorization

[basicAuth](../README.md#basicAuth)

### HTTP request headers

 - **Content-Type**: application/x-www-form-urlencoded
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **0** | Error Response |  -  |


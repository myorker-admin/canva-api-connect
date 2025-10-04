

package org.myorker.canva.api;

import org.myorker.canva.ApiCallback;
import org.myorker.canva.ApiClient;
import org.myorker.canva.ApiException;
import org.myorker.canva.ApiResponse;
import org.myorker.canva.Configuration;
import org.myorker.canva.Pair;

import com.google.gson.reflect.TypeToken;


import org.myorker.canva.model.ExchangeAccessTokenResponse;
import org.myorker.canva.model.IntrospectTokenResponse;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OauthApi {
    private ApiClient localVarApiClient;
    private int localHostIndex;
    private String localCustomBaseUrl;

    public OauthApi() {
        this(Configuration.getDefaultApiClient());
    }

    public OauthApi(ApiClient apiClient) {
        this.localVarApiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return localVarApiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.localVarApiClient = apiClient;
    }

    public int getHostIndex() {
        return localHostIndex;
    }

    public void setHostIndex(int hostIndex) {
        this.localHostIndex = hostIndex;
    }

    public String getCustomBaseUrl() {
        return localCustomBaseUrl;
    }

    public void setCustomBaseUrl(String customBaseUrl) {
        this.localCustomBaseUrl = customBaseUrl;
    }

    /**
     * Build call for exchangeAccessToken
     * @param grantType For generating an access token using a refresh token. (optional)
     * @param codeVerifier The &#x60;code_verifier&#x60; value that you generated when creating the user authorization URL. (optional)
     * @param code The authorization code you received after the user authorized the integration. (optional)
     * @param clientId Your integration&#39;s unique ID, for authenticating the request.  NOTE: We recommend that you use basic access authentication instead of specifying &#x60;client_id&#x60; and &#x60;client_secret&#x60; as body parameters.  (optional)
     * @param clientSecret Your integration&#39;s client secret, for authenticating the request. Begins with &#x60;cnvca&#x60;.  NOTE: We recommend that you use basic access authentication instead of specifying &#x60;client_id&#x60; and &#x60;client_secret&#x60; as body parameters.  (optional)
     * @param redirectUri Only required if a redirect URL was supplied when you [created the user authorization URL](https://www.canva.dev/docs/connect/authentication/#create-the-authorization-url).  Must be one of those already specified by the client. If not supplied, the first redirect_uri defined for the client will be used by default.  (optional)
     * @param refreshToken The refresh token to be exchanged. You can copy this value from the successful response received when generating an access token. (optional)
     * @param scope Optional scope value when refreshing an access token. Separate multiple [scopes](https://www.canva.dev/docs/connect/appendix/scopes/) with a single space between each scope.  The requested scope cannot include any permissions not already granted, so this parameter allows you to limit the scope when refreshing a token. If omitted, the scope for the token remains unchanged.  (optional)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call exchangeAccessTokenCall(@javax.annotation.Nullable String grantType, @javax.annotation.Nullable String codeVerifier, @javax.annotation.Nullable String code, @javax.annotation.Nullable String clientId, @javax.annotation.Nullable String clientSecret, @javax.annotation.Nullable String redirectUri, @javax.annotation.Nullable String refreshToken, @javax.annotation.Nullable String scope, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/v1/oauth/token";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        if (grantType != null) {
            localVarFormParams.put("grant_type", grantType);
        }

        if (codeVerifier != null) {
            localVarFormParams.put("code_verifier", codeVerifier);
        }

        if (code != null) {
            localVarFormParams.put("code", code);
        }

        if (clientId != null) {
            localVarFormParams.put("client_id", clientId);
        }

        if (clientSecret != null) {
            localVarFormParams.put("client_secret", clientSecret);
        }

        if (redirectUri != null) {
            localVarFormParams.put("redirect_uri", redirectUri);
        }

        if (refreshToken != null) {
            localVarFormParams.put("refresh_token", refreshToken);
        }

        if (scope != null) {
            localVarFormParams.put("scope", scope);
        }

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/x-www-form-urlencoded"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "basicAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call exchangeAccessTokenValidateBeforeCall(@javax.annotation.Nullable String grantType, @javax.annotation.Nullable String codeVerifier, @javax.annotation.Nullable String code, @javax.annotation.Nullable String clientId, @javax.annotation.Nullable String clientSecret, @javax.annotation.Nullable String redirectUri, @javax.annotation.Nullable String refreshToken, @javax.annotation.Nullable String scope, final ApiCallback _callback) throws ApiException {
        return exchangeAccessTokenCall(grantType, codeVerifier, code, clientId, clientSecret, redirectUri, refreshToken, scope, _callback);

    }

    /**
     * 
     * This endpoint implements the OAuth 2.0 &#x60;token&#x60; endpoint, as part of the Authorization Code flow with Proof Key for Code Exchange (PKCE). For more information, see [Authentication](https://www.canva.dev/docs/connect/authentication/).  To generate an access token, you must provide one of the following:  - An authorization code - A refresh token  Generating a token using either an authorization code or a refresh token allows your integration to act on behalf of a user. You must first [obtain user authorization and get an authorization code](https://www.canva.dev/docs/connect/authentication/#obtain-user-authorization).  Access tokens may be up to 4 KB in size, and are only valid for a specified period of time. The expiry time (currently 4 hours) is shown in the endpoint response and is subject to change.  **Endpoint authentication**  Requests to this endpoint require authentication with your client ID and client secret, using _one_ of the following methods:  - **Basic access authentication** (Recommended): For [basic access authentication](https://en.wikipedia.org/wiki/Basic_access_authentication), the &#x60;{credentials}&#x60; string must be a Base64 encoded value of &#x60;{client id}:{client secret}&#x60;. - **Body parameters**: Provide your integration&#39;s credentials using the &#x60;client_id&#x60; and &#x60;client_secret&#x60; body parameters.  This endpoint can&#39;t be called from a user&#39;s web-browser client because it uses client authentication with client secrets. Requests must come from your integration&#39;s backend, otherwise they&#39;ll be blocked by Canva&#39;s [Cross-Origin Resource Sharing (CORS)](https://developer.mozilla.org/en-US/docs/Web/HTTP/CORS) policy.  **Generate an access token using an authorization code**  To generate an access token with an authorization code, you must:  - Set &#x60;grant_type&#x60; to &#x60;authorization_code&#x60;. - Provide the &#x60;code_verifier&#x60; value that you generated when creating the user authorization URL. - Provide the authorization code you received after the user authorized the integration.  **Generate an access token using a refresh token**  Using the &#x60;refresh_token&#x60; value from a previous user token request, you can get a new access token with the same or smaller scope as the previous one, but with a refreshed expiry time. You will also receive a new refresh token that you can use to refresh the access token again.  To refresh an existing access token, you must:  - Set &#x60;grant_type&#x60; to &#x60;refresh_token&#x60;. - Provide the &#x60;refresh_token&#x60; from a previous token request.
     * @param grantType For generating an access token using a refresh token. (optional)
     * @param codeVerifier The &#x60;code_verifier&#x60; value that you generated when creating the user authorization URL. (optional)
     * @param code The authorization code you received after the user authorized the integration. (optional)
     * @param clientId Your integration&#39;s unique ID, for authenticating the request.  NOTE: We recommend that you use basic access authentication instead of specifying &#x60;client_id&#x60; and &#x60;client_secret&#x60; as body parameters.  (optional)
     * @param clientSecret Your integration&#39;s client secret, for authenticating the request. Begins with &#x60;cnvca&#x60;.  NOTE: We recommend that you use basic access authentication instead of specifying &#x60;client_id&#x60; and &#x60;client_secret&#x60; as body parameters.  (optional)
     * @param redirectUri Only required if a redirect URL was supplied when you [created the user authorization URL](https://www.canva.dev/docs/connect/authentication/#create-the-authorization-url).  Must be one of those already specified by the client. If not supplied, the first redirect_uri defined for the client will be used by default.  (optional)
     * @param refreshToken The refresh token to be exchanged. You can copy this value from the successful response received when generating an access token. (optional)
     * @param scope Optional scope value when refreshing an access token. Separate multiple [scopes](https://www.canva.dev/docs/connect/appendix/scopes/) with a single space between each scope.  The requested scope cannot include any permissions not already granted, so this parameter allows you to limit the scope when refreshing a token. If omitted, the scope for the token remains unchanged.  (optional)
     * @return ExchangeAccessTokenResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public ExchangeAccessTokenResponse exchangeAccessToken(@javax.annotation.Nullable String grantType, @javax.annotation.Nullable String codeVerifier, @javax.annotation.Nullable String code, @javax.annotation.Nullable String clientId, @javax.annotation.Nullable String clientSecret, @javax.annotation.Nullable String redirectUri, @javax.annotation.Nullable String refreshToken, @javax.annotation.Nullable String scope) throws ApiException {
        ApiResponse<ExchangeAccessTokenResponse> localVarResp = exchangeAccessTokenWithHttpInfo(grantType, codeVerifier, code, clientId, clientSecret, redirectUri, refreshToken, scope);
        return localVarResp.getData();
    }

    /**
     * 
     * This endpoint implements the OAuth 2.0 &#x60;token&#x60; endpoint, as part of the Authorization Code flow with Proof Key for Code Exchange (PKCE). For more information, see [Authentication](https://www.canva.dev/docs/connect/authentication/).  To generate an access token, you must provide one of the following:  - An authorization code - A refresh token  Generating a token using either an authorization code or a refresh token allows your integration to act on behalf of a user. You must first [obtain user authorization and get an authorization code](https://www.canva.dev/docs/connect/authentication/#obtain-user-authorization).  Access tokens may be up to 4 KB in size, and are only valid for a specified period of time. The expiry time (currently 4 hours) is shown in the endpoint response and is subject to change.  **Endpoint authentication**  Requests to this endpoint require authentication with your client ID and client secret, using _one_ of the following methods:  - **Basic access authentication** (Recommended): For [basic access authentication](https://en.wikipedia.org/wiki/Basic_access_authentication), the &#x60;{credentials}&#x60; string must be a Base64 encoded value of &#x60;{client id}:{client secret}&#x60;. - **Body parameters**: Provide your integration&#39;s credentials using the &#x60;client_id&#x60; and &#x60;client_secret&#x60; body parameters.  This endpoint can&#39;t be called from a user&#39;s web-browser client because it uses client authentication with client secrets. Requests must come from your integration&#39;s backend, otherwise they&#39;ll be blocked by Canva&#39;s [Cross-Origin Resource Sharing (CORS)](https://developer.mozilla.org/en-US/docs/Web/HTTP/CORS) policy.  **Generate an access token using an authorization code**  To generate an access token with an authorization code, you must:  - Set &#x60;grant_type&#x60; to &#x60;authorization_code&#x60;. - Provide the &#x60;code_verifier&#x60; value that you generated when creating the user authorization URL. - Provide the authorization code you received after the user authorized the integration.  **Generate an access token using a refresh token**  Using the &#x60;refresh_token&#x60; value from a previous user token request, you can get a new access token with the same or smaller scope as the previous one, but with a refreshed expiry time. You will also receive a new refresh token that you can use to refresh the access token again.  To refresh an existing access token, you must:  - Set &#x60;grant_type&#x60; to &#x60;refresh_token&#x60;. - Provide the &#x60;refresh_token&#x60; from a previous token request.
     * @param grantType For generating an access token using a refresh token. (optional)
     * @param codeVerifier The &#x60;code_verifier&#x60; value that you generated when creating the user authorization URL. (optional)
     * @param code The authorization code you received after the user authorized the integration. (optional)
     * @param clientId Your integration&#39;s unique ID, for authenticating the request.  NOTE: We recommend that you use basic access authentication instead of specifying &#x60;client_id&#x60; and &#x60;client_secret&#x60; as body parameters.  (optional)
     * @param clientSecret Your integration&#39;s client secret, for authenticating the request. Begins with &#x60;cnvca&#x60;.  NOTE: We recommend that you use basic access authentication instead of specifying &#x60;client_id&#x60; and &#x60;client_secret&#x60; as body parameters.  (optional)
     * @param redirectUri Only required if a redirect URL was supplied when you [created the user authorization URL](https://www.canva.dev/docs/connect/authentication/#create-the-authorization-url).  Must be one of those already specified by the client. If not supplied, the first redirect_uri defined for the client will be used by default.  (optional)
     * @param refreshToken The refresh token to be exchanged. You can copy this value from the successful response received when generating an access token. (optional)
     * @param scope Optional scope value when refreshing an access token. Separate multiple [scopes](https://www.canva.dev/docs/connect/appendix/scopes/) with a single space between each scope.  The requested scope cannot include any permissions not already granted, so this parameter allows you to limit the scope when refreshing a token. If omitted, the scope for the token remains unchanged.  (optional)
     * @return ApiResponse&lt;ExchangeAccessTokenResponse&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<ExchangeAccessTokenResponse> exchangeAccessTokenWithHttpInfo(@javax.annotation.Nullable String grantType, @javax.annotation.Nullable String codeVerifier, @javax.annotation.Nullable String code, @javax.annotation.Nullable String clientId, @javax.annotation.Nullable String clientSecret, @javax.annotation.Nullable String redirectUri, @javax.annotation.Nullable String refreshToken, @javax.annotation.Nullable String scope) throws ApiException {
        okhttp3.Call localVarCall = exchangeAccessTokenValidateBeforeCall(grantType, codeVerifier, code, clientId, clientSecret, redirectUri, refreshToken, scope, null);
        Type localVarReturnType = new TypeToken<ExchangeAccessTokenResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     * This endpoint implements the OAuth 2.0 &#x60;token&#x60; endpoint, as part of the Authorization Code flow with Proof Key for Code Exchange (PKCE). For more information, see [Authentication](https://www.canva.dev/docs/connect/authentication/).  To generate an access token, you must provide one of the following:  - An authorization code - A refresh token  Generating a token using either an authorization code or a refresh token allows your integration to act on behalf of a user. You must first [obtain user authorization and get an authorization code](https://www.canva.dev/docs/connect/authentication/#obtain-user-authorization).  Access tokens may be up to 4 KB in size, and are only valid for a specified period of time. The expiry time (currently 4 hours) is shown in the endpoint response and is subject to change.  **Endpoint authentication**  Requests to this endpoint require authentication with your client ID and client secret, using _one_ of the following methods:  - **Basic access authentication** (Recommended): For [basic access authentication](https://en.wikipedia.org/wiki/Basic_access_authentication), the &#x60;{credentials}&#x60; string must be a Base64 encoded value of &#x60;{client id}:{client secret}&#x60;. - **Body parameters**: Provide your integration&#39;s credentials using the &#x60;client_id&#x60; and &#x60;client_secret&#x60; body parameters.  This endpoint can&#39;t be called from a user&#39;s web-browser client because it uses client authentication with client secrets. Requests must come from your integration&#39;s backend, otherwise they&#39;ll be blocked by Canva&#39;s [Cross-Origin Resource Sharing (CORS)](https://developer.mozilla.org/en-US/docs/Web/HTTP/CORS) policy.  **Generate an access token using an authorization code**  To generate an access token with an authorization code, you must:  - Set &#x60;grant_type&#x60; to &#x60;authorization_code&#x60;. - Provide the &#x60;code_verifier&#x60; value that you generated when creating the user authorization URL. - Provide the authorization code you received after the user authorized the integration.  **Generate an access token using a refresh token**  Using the &#x60;refresh_token&#x60; value from a previous user token request, you can get a new access token with the same or smaller scope as the previous one, but with a refreshed expiry time. You will also receive a new refresh token that you can use to refresh the access token again.  To refresh an existing access token, you must:  - Set &#x60;grant_type&#x60; to &#x60;refresh_token&#x60;. - Provide the &#x60;refresh_token&#x60; from a previous token request.
     * @param grantType For generating an access token using a refresh token. (optional)
     * @param codeVerifier The &#x60;code_verifier&#x60; value that you generated when creating the user authorization URL. (optional)
     * @param code The authorization code you received after the user authorized the integration. (optional)
     * @param clientId Your integration&#39;s unique ID, for authenticating the request.  NOTE: We recommend that you use basic access authentication instead of specifying &#x60;client_id&#x60; and &#x60;client_secret&#x60; as body parameters.  (optional)
     * @param clientSecret Your integration&#39;s client secret, for authenticating the request. Begins with &#x60;cnvca&#x60;.  NOTE: We recommend that you use basic access authentication instead of specifying &#x60;client_id&#x60; and &#x60;client_secret&#x60; as body parameters.  (optional)
     * @param redirectUri Only required if a redirect URL was supplied when you [created the user authorization URL](https://www.canva.dev/docs/connect/authentication/#create-the-authorization-url).  Must be one of those already specified by the client. If not supplied, the first redirect_uri defined for the client will be used by default.  (optional)
     * @param refreshToken The refresh token to be exchanged. You can copy this value from the successful response received when generating an access token. (optional)
     * @param scope Optional scope value when refreshing an access token. Separate multiple [scopes](https://www.canva.dev/docs/connect/appendix/scopes/) with a single space between each scope.  The requested scope cannot include any permissions not already granted, so this parameter allows you to limit the scope when refreshing a token. If omitted, the scope for the token remains unchanged.  (optional)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call exchangeAccessTokenAsync(@javax.annotation.Nullable String grantType, @javax.annotation.Nullable String codeVerifier, @javax.annotation.Nullable String code, @javax.annotation.Nullable String clientId, @javax.annotation.Nullable String clientSecret, @javax.annotation.Nullable String redirectUri, @javax.annotation.Nullable String refreshToken, @javax.annotation.Nullable String scope, final ApiCallback<ExchangeAccessTokenResponse> _callback) throws ApiException {

        okhttp3.Call localVarCall = exchangeAccessTokenValidateBeforeCall(grantType, codeVerifier, code, clientId, clientSecret, redirectUri, refreshToken, scope, _callback);
        Type localVarReturnType = new TypeToken<ExchangeAccessTokenResponse>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for introspectToken
     * @param token The token to introspect. (required)
     * @param clientId Your integration&#39;s unique ID, for authenticating the request.  NOTE: We recommend that you use basic access authentication instead of specifying &#x60;client_id&#x60; and &#x60;client_secret&#x60; as body parameters.  (optional)
     * @param clientSecret Your integration&#39;s client secret, for authenticating the request. Begins with &#x60;cnvca&#x60;.  NOTE: We recommend that you use basic access authentication instead of specifying &#x60;client_id&#x60; and &#x60;client_secret&#x60; as body parameters.  (optional)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call introspectTokenCall(@javax.annotation.Nonnull String token, @javax.annotation.Nullable String clientId, @javax.annotation.Nullable String clientSecret, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/v1/oauth/introspect";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        if (token != null) {
            localVarFormParams.put("token", token);
        }

        if (clientId != null) {
            localVarFormParams.put("client_id", clientId);
        }

        if (clientSecret != null) {
            localVarFormParams.put("client_secret", clientSecret);
        }

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/x-www-form-urlencoded"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "basicAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call introspectTokenValidateBeforeCall(@javax.annotation.Nonnull String token, @javax.annotation.Nullable String clientId, @javax.annotation.Nullable String clientSecret, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'token' is set
        if (token == null) {
            throw new ApiException("Missing the required parameter 'token' when calling introspectToken(Async)");
        }

        return introspectTokenCall(token, clientId, clientSecret, _callback);

    }

    /**
     * 
     * Introspect an access token to see whether it is valid and active. You can also verify some token properties, such as its claims, scopes, and validity times.  Requests to this endpoint require authentication with your client ID and client secret, using _one_ of the following methods:  - **Basic access authentication** (Recommended): For [basic access authentication](https://en.wikipedia.org/wiki/Basic_access_authentication), the &#x60;{credentials}&#x60; string must be a Base64 encoded value of &#x60;{client id}:{client secret}&#x60;. - **Body parameters**: Provide your integration&#39;s credentials using the &#x60;client_id&#x60; and &#x60;client_secret&#x60; body parameters.  This endpoint can&#39;t be called from a user&#39;s web-browser client because it uses client authentication with client secrets. Requests must come from your integration&#39;s backend, otherwise they&#39;ll be blocked by Canva&#39;s [Cross-Origin Resource Sharing (CORS)](https://developer.mozilla.org/en-US/docs/Web/HTTP/CORS) policy.
     * @param token The token to introspect. (required)
     * @param clientId Your integration&#39;s unique ID, for authenticating the request.  NOTE: We recommend that you use basic access authentication instead of specifying &#x60;client_id&#x60; and &#x60;client_secret&#x60; as body parameters.  (optional)
     * @param clientSecret Your integration&#39;s client secret, for authenticating the request. Begins with &#x60;cnvca&#x60;.  NOTE: We recommend that you use basic access authentication instead of specifying &#x60;client_id&#x60; and &#x60;client_secret&#x60; as body parameters.  (optional)
     * @return IntrospectTokenResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public IntrospectTokenResponse introspectToken(@javax.annotation.Nonnull String token, @javax.annotation.Nullable String clientId, @javax.annotation.Nullable String clientSecret) throws ApiException {
        ApiResponse<IntrospectTokenResponse> localVarResp = introspectTokenWithHttpInfo(token, clientId, clientSecret);
        return localVarResp.getData();
    }

    /**
     * 
     * Introspect an access token to see whether it is valid and active. You can also verify some token properties, such as its claims, scopes, and validity times.  Requests to this endpoint require authentication with your client ID and client secret, using _one_ of the following methods:  - **Basic access authentication** (Recommended): For [basic access authentication](https://en.wikipedia.org/wiki/Basic_access_authentication), the &#x60;{credentials}&#x60; string must be a Base64 encoded value of &#x60;{client id}:{client secret}&#x60;. - **Body parameters**: Provide your integration&#39;s credentials using the &#x60;client_id&#x60; and &#x60;client_secret&#x60; body parameters.  This endpoint can&#39;t be called from a user&#39;s web-browser client because it uses client authentication with client secrets. Requests must come from your integration&#39;s backend, otherwise they&#39;ll be blocked by Canva&#39;s [Cross-Origin Resource Sharing (CORS)](https://developer.mozilla.org/en-US/docs/Web/HTTP/CORS) policy.
     * @param token The token to introspect. (required)
     * @param clientId Your integration&#39;s unique ID, for authenticating the request.  NOTE: We recommend that you use basic access authentication instead of specifying &#x60;client_id&#x60; and &#x60;client_secret&#x60; as body parameters.  (optional)
     * @param clientSecret Your integration&#39;s client secret, for authenticating the request. Begins with &#x60;cnvca&#x60;.  NOTE: We recommend that you use basic access authentication instead of specifying &#x60;client_id&#x60; and &#x60;client_secret&#x60; as body parameters.  (optional)
     * @return ApiResponse&lt;IntrospectTokenResponse&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<IntrospectTokenResponse> introspectTokenWithHttpInfo(@javax.annotation.Nonnull String token, @javax.annotation.Nullable String clientId, @javax.annotation.Nullable String clientSecret) throws ApiException {
        okhttp3.Call localVarCall = introspectTokenValidateBeforeCall(token, clientId, clientSecret, null);
        Type localVarReturnType = new TypeToken<IntrospectTokenResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     * Introspect an access token to see whether it is valid and active. You can also verify some token properties, such as its claims, scopes, and validity times.  Requests to this endpoint require authentication with your client ID and client secret, using _one_ of the following methods:  - **Basic access authentication** (Recommended): For [basic access authentication](https://en.wikipedia.org/wiki/Basic_access_authentication), the &#x60;{credentials}&#x60; string must be a Base64 encoded value of &#x60;{client id}:{client secret}&#x60;. - **Body parameters**: Provide your integration&#39;s credentials using the &#x60;client_id&#x60; and &#x60;client_secret&#x60; body parameters.  This endpoint can&#39;t be called from a user&#39;s web-browser client because it uses client authentication with client secrets. Requests must come from your integration&#39;s backend, otherwise they&#39;ll be blocked by Canva&#39;s [Cross-Origin Resource Sharing (CORS)](https://developer.mozilla.org/en-US/docs/Web/HTTP/CORS) policy.
     * @param token The token to introspect. (required)
     * @param clientId Your integration&#39;s unique ID, for authenticating the request.  NOTE: We recommend that you use basic access authentication instead of specifying &#x60;client_id&#x60; and &#x60;client_secret&#x60; as body parameters.  (optional)
     * @param clientSecret Your integration&#39;s client secret, for authenticating the request. Begins with &#x60;cnvca&#x60;.  NOTE: We recommend that you use basic access authentication instead of specifying &#x60;client_id&#x60; and &#x60;client_secret&#x60; as body parameters.  (optional)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call introspectTokenAsync(@javax.annotation.Nonnull String token, @javax.annotation.Nullable String clientId, @javax.annotation.Nullable String clientSecret, final ApiCallback<IntrospectTokenResponse> _callback) throws ApiException {

        okhttp3.Call localVarCall = introspectTokenValidateBeforeCall(token, clientId, clientSecret, _callback);
        Type localVarReturnType = new TypeToken<IntrospectTokenResponse>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for revokeTokens
     * @param token The token to revoke. (required)
     * @param clientId Your integration&#39;s unique ID, for authenticating the request.  NOTE: We recommend that you use basic access authentication instead of specifying &#x60;client_id&#x60; and &#x60;client_secret&#x60; as body parameters.  (optional)
     * @param clientSecret Your integration&#39;s client secret, for authenticating the request. Begins with &#x60;cnvca&#x60;.  NOTE: We recommend that you use basic access authentication instead of specifying &#x60;client_id&#x60; and &#x60;client_secret&#x60; as body parameters.  (optional)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call revokeTokensCall(@javax.annotation.Nonnull String token, @javax.annotation.Nullable String clientId, @javax.annotation.Nullable String clientSecret, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/v1/oauth/revoke";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        if (token != null) {
            localVarFormParams.put("token", token);
        }

        if (clientId != null) {
            localVarFormParams.put("client_id", clientId);
        }

        if (clientSecret != null) {
            localVarFormParams.put("client_secret", clientSecret);
        }

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/x-www-form-urlencoded"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "basicAuth" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call revokeTokensValidateBeforeCall(@javax.annotation.Nonnull String token, @javax.annotation.Nullable String clientId, @javax.annotation.Nullable String clientSecret, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'token' is set
        if (token == null) {
            throw new ApiException("Missing the required parameter 'token' when calling revokeTokens(Async)");
        }

        return revokeTokensCall(token, clientId, clientSecret, _callback);

    }

    /**
     * 
     * Revoke an access token or a refresh token.  If you revoke a _refresh token_, be aware that:  - The refresh token&#39;s lineage is also revoked. This means that access tokens created from that refresh token are also revoked. - The user&#39;s consent for your integration is also revoked. This means that the user must go through the OAuth process again to use your integration.  Requests to this endpoint require authentication with your client ID and client secret, using _one_ of the following methods:  - **Basic access authentication** (Recommended): For [basic access authentication](https://en.wikipedia.org/wiki/Basic_access_authentication), the &#x60;{credentials}&#x60; string must be a Base64 encoded value of &#x60;{client id}:{client secret}&#x60;. - **Body parameters**: Provide your integration&#39;s credentials using the &#x60;client_id&#x60; and &#x60;client_secret&#x60; body parameters.  This endpoint can&#39;t be called from a user&#39;s web-browser client because it uses client authentication with client secrets. Requests must come from your integration&#39;s backend, otherwise they&#39;ll be blocked by Canva&#39;s [Cross-Origin Resource Sharing (CORS)](https://developer.mozilla.org/en-US/docs/Web/HTTP/CORS) policy.
     * @param token The token to revoke. (required)
     * @param clientId Your integration&#39;s unique ID, for authenticating the request.  NOTE: We recommend that you use basic access authentication instead of specifying &#x60;client_id&#x60; and &#x60;client_secret&#x60; as body parameters.  (optional)
     * @param clientSecret Your integration&#39;s client secret, for authenticating the request. Begins with &#x60;cnvca&#x60;.  NOTE: We recommend that you use basic access authentication instead of specifying &#x60;client_id&#x60; and &#x60;client_secret&#x60; as body parameters.  (optional)
     * @return Object
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public Object revokeTokens(@javax.annotation.Nonnull String token, @javax.annotation.Nullable String clientId, @javax.annotation.Nullable String clientSecret) throws ApiException {
        ApiResponse<Object> localVarResp = revokeTokensWithHttpInfo(token, clientId, clientSecret);
        return localVarResp.getData();
    }

    /**
     * 
     * Revoke an access token or a refresh token.  If you revoke a _refresh token_, be aware that:  - The refresh token&#39;s lineage is also revoked. This means that access tokens created from that refresh token are also revoked. - The user&#39;s consent for your integration is also revoked. This means that the user must go through the OAuth process again to use your integration.  Requests to this endpoint require authentication with your client ID and client secret, using _one_ of the following methods:  - **Basic access authentication** (Recommended): For [basic access authentication](https://en.wikipedia.org/wiki/Basic_access_authentication), the &#x60;{credentials}&#x60; string must be a Base64 encoded value of &#x60;{client id}:{client secret}&#x60;. - **Body parameters**: Provide your integration&#39;s credentials using the &#x60;client_id&#x60; and &#x60;client_secret&#x60; body parameters.  This endpoint can&#39;t be called from a user&#39;s web-browser client because it uses client authentication with client secrets. Requests must come from your integration&#39;s backend, otherwise they&#39;ll be blocked by Canva&#39;s [Cross-Origin Resource Sharing (CORS)](https://developer.mozilla.org/en-US/docs/Web/HTTP/CORS) policy.
     * @param token The token to revoke. (required)
     * @param clientId Your integration&#39;s unique ID, for authenticating the request.  NOTE: We recommend that you use basic access authentication instead of specifying &#x60;client_id&#x60; and &#x60;client_secret&#x60; as body parameters.  (optional)
     * @param clientSecret Your integration&#39;s client secret, for authenticating the request. Begins with &#x60;cnvca&#x60;.  NOTE: We recommend that you use basic access authentication instead of specifying &#x60;client_id&#x60; and &#x60;client_secret&#x60; as body parameters.  (optional)
     * @return ApiResponse&lt;Object&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<Object> revokeTokensWithHttpInfo(@javax.annotation.Nonnull String token, @javax.annotation.Nullable String clientId, @javax.annotation.Nullable String clientSecret) throws ApiException {
        okhttp3.Call localVarCall = revokeTokensValidateBeforeCall(token, clientId, clientSecret, null);
        Type localVarReturnType = new TypeToken<Object>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     * Revoke an access token or a refresh token.  If you revoke a _refresh token_, be aware that:  - The refresh token&#39;s lineage is also revoked. This means that access tokens created from that refresh token are also revoked. - The user&#39;s consent for your integration is also revoked. This means that the user must go through the OAuth process again to use your integration.  Requests to this endpoint require authentication with your client ID and client secret, using _one_ of the following methods:  - **Basic access authentication** (Recommended): For [basic access authentication](https://en.wikipedia.org/wiki/Basic_access_authentication), the &#x60;{credentials}&#x60; string must be a Base64 encoded value of &#x60;{client id}:{client secret}&#x60;. - **Body parameters**: Provide your integration&#39;s credentials using the &#x60;client_id&#x60; and &#x60;client_secret&#x60; body parameters.  This endpoint can&#39;t be called from a user&#39;s web-browser client because it uses client authentication with client secrets. Requests must come from your integration&#39;s backend, otherwise they&#39;ll be blocked by Canva&#39;s [Cross-Origin Resource Sharing (CORS)](https://developer.mozilla.org/en-US/docs/Web/HTTP/CORS) policy.
     * @param token The token to revoke. (required)
     * @param clientId Your integration&#39;s unique ID, for authenticating the request.  NOTE: We recommend that you use basic access authentication instead of specifying &#x60;client_id&#x60; and &#x60;client_secret&#x60; as body parameters.  (optional)
     * @param clientSecret Your integration&#39;s client secret, for authenticating the request. Begins with &#x60;cnvca&#x60;.  NOTE: We recommend that you use basic access authentication instead of specifying &#x60;client_id&#x60; and &#x60;client_secret&#x60; as body parameters.  (optional)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call revokeTokensAsync(@javax.annotation.Nonnull String token, @javax.annotation.Nullable String clientId, @javax.annotation.Nullable String clientSecret, final ApiCallback<Object> _callback) throws ApiException {

        okhttp3.Call localVarCall = revokeTokensValidateBeforeCall(token, clientId, clientSecret, _callback);
        Type localVarReturnType = new TypeToken<Object>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
}

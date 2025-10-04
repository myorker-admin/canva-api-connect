

package org.myorker.canva.api;

import org.myorker.canva.ApiException;
import org.myorker.canva.model.ExchangeAccessTokenResponse;
import org.myorker.canva.model.IntrospectTokenResponse;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/**
 * API tests for OauthApi
 */
@Disabled
public class OauthApiTest {

    private final OauthApi api = new OauthApi();

    /**
     * This endpoint implements the OAuth 2.0 &#x60;token&#x60; endpoint, as part of the Authorization Code flow with Proof Key for Code Exchange (PKCE). For more information, see [Authentication](https://www.canva.dev/docs/connect/authentication/).  To generate an access token, you must provide one of the following:  - An authorization code - A refresh token  Generating a token using either an authorization code or a refresh token allows your integration to act on behalf of a user. You must first [obtain user authorization and get an authorization code](https://www.canva.dev/docs/connect/authentication/#obtain-user-authorization).  Access tokens may be up to 4 KB in size, and are only valid for a specified period of time. The expiry time (currently 4 hours) is shown in the endpoint response and is subject to change.  **Endpoint authentication**  Requests to this endpoint require authentication with your client ID and client secret, using _one_ of the following methods:  - **Basic access authentication** (Recommended): For [basic access authentication](https://en.wikipedia.org/wiki/Basic_access_authentication), the &#x60;{credentials}&#x60; string must be a Base64 encoded value of &#x60;{client id}:{client secret}&#x60;. - **Body parameters**: Provide your integration&#39;s credentials using the &#x60;client_id&#x60; and &#x60;client_secret&#x60; body parameters.  This endpoint can&#39;t be called from a user&#39;s web-browser client because it uses client authentication with client secrets. Requests must come from your integration&#39;s backend, otherwise they&#39;ll be blocked by Canva&#39;s [Cross-Origin Resource Sharing (CORS)](https://developer.mozilla.org/en-US/docs/Web/HTTP/CORS) policy.  **Generate an access token using an authorization code**  To generate an access token with an authorization code, you must:  - Set &#x60;grant_type&#x60; to &#x60;authorization_code&#x60;. - Provide the &#x60;code_verifier&#x60; value that you generated when creating the user authorization URL. - Provide the authorization code you received after the user authorized the integration.  **Generate an access token using a refresh token**  Using the &#x60;refresh_token&#x60; value from a previous user token request, you can get a new access token with the same or smaller scope as the previous one, but with a refreshed expiry time. You will also receive a new refresh token that you can use to refresh the access token again.  To refresh an existing access token, you must:  - Set &#x60;grant_type&#x60; to &#x60;refresh_token&#x60;. - Provide the &#x60;refresh_token&#x60; from a previous token request.
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void exchangeAccessTokenTest() throws ApiException {
        String grantType = null;
        String codeVerifier = null;
        String code = null;
        String clientId = null;
        String clientSecret = null;
        String redirectUri = null;
        String refreshToken = null;
        String scope = null;
        ExchangeAccessTokenResponse response = api.exchangeAccessToken(grantType, codeVerifier, code, clientId, clientSecret, redirectUri, refreshToken, scope);
        // TODO: test validations
    }

    /**
     * Introspect an access token to see whether it is valid and active. You can also verify some token properties, such as its claims, scopes, and validity times.  Requests to this endpoint require authentication with your client ID and client secret, using _one_ of the following methods:  - **Basic access authentication** (Recommended): For [basic access authentication](https://en.wikipedia.org/wiki/Basic_access_authentication), the &#x60;{credentials}&#x60; string must be a Base64 encoded value of &#x60;{client id}:{client secret}&#x60;. - **Body parameters**: Provide your integration&#39;s credentials using the &#x60;client_id&#x60; and &#x60;client_secret&#x60; body parameters.  This endpoint can&#39;t be called from a user&#39;s web-browser client because it uses client authentication with client secrets. Requests must come from your integration&#39;s backend, otherwise they&#39;ll be blocked by Canva&#39;s [Cross-Origin Resource Sharing (CORS)](https://developer.mozilla.org/en-US/docs/Web/HTTP/CORS) policy.
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void introspectTokenTest() throws ApiException {
        String token = null;
        String clientId = null;
        String clientSecret = null;
        IntrospectTokenResponse response = api.introspectToken(token, clientId, clientSecret);
        // TODO: test validations
    }

    /**
     * Revoke an access token or a refresh token.  If you revoke a _refresh token_, be aware that:  - The refresh token&#39;s lineage is also revoked. This means that access tokens created from that refresh token are also revoked. - The user&#39;s consent for your integration is also revoked. This means that the user must go through the OAuth process again to use your integration.  Requests to this endpoint require authentication with your client ID and client secret, using _one_ of the following methods:  - **Basic access authentication** (Recommended): For [basic access authentication](https://en.wikipedia.org/wiki/Basic_access_authentication), the &#x60;{credentials}&#x60; string must be a Base64 encoded value of &#x60;{client id}:{client secret}&#x60;. - **Body parameters**: Provide your integration&#39;s credentials using the &#x60;client_id&#x60; and &#x60;client_secret&#x60; body parameters.  This endpoint can&#39;t be called from a user&#39;s web-browser client because it uses client authentication with client secrets. Requests must come from your integration&#39;s backend, otherwise they&#39;ll be blocked by Canva&#39;s [Cross-Origin Resource Sharing (CORS)](https://developer.mozilla.org/en-US/docs/Web/HTTP/CORS) policy.
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void revokeTokensTest() throws ApiException {
        String token = null;
        String clientId = null;
        String clientSecret = null;
        Object response = api.revokeTokens(token, clientId, clientSecret);
        // TODO: test validations
    }

}

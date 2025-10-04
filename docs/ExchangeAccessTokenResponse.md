

# ExchangeAccessTokenResponse

Exchange auth token to access token.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**accessToken** | **String** | The bearer access token to use to authenticate to Canva Connect API endpoints. If requested using a &#x60;authorization_code&#x60; or &#x60;refresh_token&#x60;, this allows you to act on behalf of a user. |  |
|**refreshToken** | **String** | The token that you can use to refresh the access token. |  |
|**tokenType** | **String** | The token type returned. This is always &#x60;Bearer&#x60;. |  |
|**expiresIn** | **Long** | The expiry time (in seconds) for the token. |  |
|**scope** | **String** | The [scopes](https://www.canva.dev/docs/connect/appendix/scopes/) that the token has been granted. |  [optional] |




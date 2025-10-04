# AppApi

All URIs are relative to *https://api.canva.com/rest*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getAppJwks**](AppApi.md#getAppJwks) | **GET** /v1/apps/{appId}/jwks |  |


<a id="getAppJwks"></a>
# **getAppJwks**
> GetAppJwksResponse getAppJwks(appId)



Returns the Json Web Key Set (public keys) of an app. These keys are used to verify JWTs sent to app backends.

### Example

```java
// Import classes:

import org.myorker.canva.ApiClient;
import org.myorker.canva.ApiException;
import org.myorker.canva.Configuration;
import org.openapitools.client.models.*;
import org.myorker.canva.api.AppApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.canva.com/rest");

        AppApi apiInstance = new AppApi(defaultClient);
        String appId = "appId_example"; // String | The app ID.
        try {
            GetAppJwksResponse result = apiInstance.getAppJwks(appId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AppApi#getAppJwks");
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
| **appId** | **String**| The app ID. | |

### Return type

[**GetAppJwksResponse**](GetAppJwksResponse.md)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **0** | Error Response |  -  |


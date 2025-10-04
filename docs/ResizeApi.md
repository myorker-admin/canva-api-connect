# ResizeApi

All URIs are relative to *https://api.canva.com/rest*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**createDesignResizeJob**](ResizeApi.md#createDesignResizeJob) | **POST** /v1/resizes |  |
| [**getDesignResizeJob**](ResizeApi.md#getDesignResizeJob) | **GET** /v1/resizes/{jobId} |  |


<a id="createDesignResizeJob"></a>
# **createDesignResizeJob**
> CreateDesignResizeJobResponse createDesignResizeJob(createDesignResizeJobRequest)



&lt;Note&gt;  To use this API, your integration must act on behalf of a user that&#39;s on a Canva plan with premium features (such as Canva Pro).  &lt;/Note&gt;  Starts a new [asynchronous job](https://www.canva.dev/docs/connect/api-requests-responses/#asynchronous-job-endpoints) to create a resized copy of a design. The new resized design is added to the top level of the user&#39;s [projects](https://www.canva.com/help/find-designs-and-folders/) (&#x60;root&#x60; folder).  To resize a design into a new design, you can either:    - Use a preset design type.   - Set height and width dimensions for a custom design.  Note the following behaviors and restrictions when resizing designs: - Designs can be resized to a maximum area of 25,000,000 pixels squared. - Resizing designs using the Connect API always creates a new design. In-place resizing is currently not available in the Connect API, but can be done in the Canva UI. - Resizing a multi-page design results in all pages of the design being resized. Resizing a section of a design is only available in the Canva UI. - [Canva docs](https://www.canva.com/create/documents/) can&#39;t be resized, and other design types can&#39;t be resized to a Canva doc. - Canva Code designs can&#39;t be resized, and other design types can&#39;t be resized to a Canva Code design.  &lt;Note&gt; For more information on the workflow for using asynchronous jobs, see [API requests and responses](https://www.canva.dev/docs/connect/api-requests-responses/#asynchronous-job-endpoints). You can check the status and get the results of resize jobs created with this API using the [Get design resize job API](https://www.canva.dev/docs/connect/api-reference/resizes/get-design-resize-job/). &lt;/Note&gt;

### Example

```java
// Import classes:

import org.myorker.canva.ApiClient;
import org.myorker.canva.ApiException;
import org.myorker.canva.Configuration;
import org.myorker.canva.auth.*;
import org.openapitools.client.models.*;
import org.myorker.canva.api.ResizeApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.canva.com/rest");

        // Configure OAuth2 access token for authorization: oauthAuthCode
        OAuth oauthAuthCode = (OAuth) defaultClient.getAuthentication("oauthAuthCode");
        oauthAuthCode.setAccessToken("YOUR ACCESS TOKEN");

        ResizeApi apiInstance = new ResizeApi(defaultClient);
        CreateDesignResizeJobRequest createDesignResizeJobRequest = new CreateDesignResizeJobRequest(); // CreateDesignResizeJobRequest | 
        try {
            CreateDesignResizeJobResponse result = apiInstance.createDesignResizeJob(createDesignResizeJobRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ResizeApi#createDesignResizeJob");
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
| **createDesignResizeJobRequest** | [**CreateDesignResizeJobRequest**](CreateDesignResizeJobRequest.md)|  | [optional] |

### Return type

[**CreateDesignResizeJobResponse**](CreateDesignResizeJobResponse.md)

### Authorization

[oauthAuthCode](../README.md#oauthAuthCode)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **0** | Error Response |  -  |

<a id="getDesignResizeJob"></a>
# **getDesignResizeJob**
> GetDesignResizeJobResponse getDesignResizeJob(jobId)



&lt;Note&gt;  To use this API, your integration must act on behalf of a user that&#39;s on a Canva plan with premium features (such as Canva Pro).  &lt;/Note&gt;  Gets the result of a design resize job that was created using the [Create design resize job API](https://www.canva.dev/docs/connect/api-reference/resizes/create-design-resize-job/).  If the job is successful, the response includes a summary of the new resized design, including its metadata.  You might need to make multiple requests to this endpoint until you get a &#x60;success&#x60; or &#x60;failed&#x60; status. For more information on the workflow for using asynchronous jobs, see [API requests and responses](https://www.canva.dev/docs/connect/api-requests-responses/#asynchronous-job-endpoints).

### Example

```java
// Import classes:

import org.myorker.canva.ApiClient;
import org.myorker.canva.ApiException;
import org.myorker.canva.Configuration;
import org.myorker.canva.auth.*;
import org.openapitools.client.models.*;
import org.myorker.canva.api.ResizeApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.canva.com/rest");

        // Configure OAuth2 access token for authorization: oauthAuthCode
        OAuth oauthAuthCode = (OAuth) defaultClient.getAuthentication("oauthAuthCode");
        oauthAuthCode.setAccessToken("YOUR ACCESS TOKEN");

        ResizeApi apiInstance = new ResizeApi(defaultClient);
        String jobId = "jobId_example"; // String | The design resize job ID.
        try {
            GetDesignResizeJobResponse result = apiInstance.getDesignResizeJob(jobId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ResizeApi#getDesignResizeJob");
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
| **jobId** | **String**| The design resize job ID. | |

### Return type

[**GetDesignResizeJobResponse**](GetDesignResizeJobResponse.md)

### Authorization

[oauthAuthCode](../README.md#oauthAuthCode)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **0** | Error Response |  -  |


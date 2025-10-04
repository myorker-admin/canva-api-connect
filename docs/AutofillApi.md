# AutofillApi

All URIs are relative to *https://api.canva.com/rest*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**createDesignAutofillJob**](AutofillApi.md#createDesignAutofillJob) | **POST** /v1/autofills |  |
| [**getDesignAutofillJob**](AutofillApi.md#getDesignAutofillJob) | **GET** /v1/autofills/{jobId} |  |


<a id="createDesignAutofillJob"></a>
# **createDesignAutofillJob**
> CreateDesignAutofillJobResponse createDesignAutofillJob(createDesignAutofillJobRequest)



&lt;Warning&gt;  Soon, all brand template IDs will be updated to a new format. If your integration stores brand template IDs, you&#39;ll need to migrate to use the new IDs. After we implement this change, you&#39;ll have 6 months to migrate before the old IDs are removed.  &lt;/Warning&gt;  &lt;Note&gt;  To use this API, your integration must act on behalf of a user that&#39;s a member of a [Canva Enterprise](https://www.canva.com/enterprise/) organization.  &lt;/Note&gt;  Starts a new [asynchronous job](https://www.canva.dev/docs/connect/api-requests-responses/#asynchronous-job-endpoints) to autofill a Canva design using a brand template and input data.  To get a list of input data fields, use the [Get brand template dataset API](https://www.canva.dev/docs/connect/api-reference/brand-templates/get-brand-template-dataset/).  Available data field types to autofill include:  - Images - Text - Charts    WARNING: Chart data fields are a [preview feature](https://www.canva.dev/docs/connect/#preview-apis). There might be unannounced breaking changes to this feature which won&#39;t produce a new API version.  &lt;Note&gt;  For more information on the workflow for using asynchronous jobs, see [API requests and responses](https://www.canva.dev/docs/connect/api-requests-responses/#asynchronous-job-endpoints). You can check the status and get the results of autofill jobs created with this API using the [Get design autofill job API](https://www.canva.dev/docs/connect/api-reference/autofills/get-design-autofill-job/).  &lt;/Note&gt;

### Example

```java
// Import classes:

import org.myorker.canva.ApiClient;
import org.myorker.canva.Configuration;
import org.myorker.canva.ApiException;
import org.myorker.canva.auth.*;
import org.openapitools.client.models.*;
import org.myorker.canva.api.AutofillApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.canva.com/rest");

        // Configure OAuth2 access token for authorization: oauthAuthCode
        OAuth oauthAuthCode = (OAuth) defaultClient.getAuthentication("oauthAuthCode");
        oauthAuthCode.setAccessToken("YOUR ACCESS TOKEN");

        AutofillApi apiInstance = new AutofillApi(defaultClient);
        CreateDesignAutofillJobRequest createDesignAutofillJobRequest = new CreateDesignAutofillJobRequest(); // CreateDesignAutofillJobRequest | 
        try {
            CreateDesignAutofillJobResponse result = apiInstance.createDesignAutofillJob(createDesignAutofillJobRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AutofillApi#createDesignAutofillJob");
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
| **createDesignAutofillJobRequest** | [**CreateDesignAutofillJobRequest**](CreateDesignAutofillJobRequest.md)|  | [optional] |

### Return type

[**CreateDesignAutofillJobResponse**](CreateDesignAutofillJobResponse.md)

### Authorization

[oauthAuthCode](../README.md#oauthAuthCode)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **400** | Bad Request |  -  |
| **403** | Forbidden |  -  |
| **404** | Not Found |  -  |
| **0** | Error Response |  -  |

<a id="getDesignAutofillJob"></a>
# **getDesignAutofillJob**
> GetDesignAutofillJobResponse getDesignAutofillJob(jobId)



&lt;Note&gt;  To use this API, your integration must act on behalf of a user that&#39;s a member of a [Canva Enterprise](https://www.canva.com/enterprise/) organization.  &lt;/Note&gt;  Get the result of a design autofill job that was created using the [Create design autofill job API](https://www.canva.dev/docs/connect/api-reference/autofills/create-design-autofill-job/).  You might need to make multiple requests to this endpoint until you get a &#x60;success&#x60; or &#x60;failed&#x60; status. For more information on the workflow for using asynchronous jobs, see [API requests and responses](https://www.canva.dev/docs/connect/api-requests-responses/#asynchronous-job-endpoints).

### Example

```java
// Import classes:

import org.myorker.canva.ApiClient;
import org.myorker.canva.ApiException;
import org.myorker.canva.Configuration;
import org.myorker.canva.auth.*;
import org.openapitools.client.models.*;
import org.myorker.canva.api.AutofillApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.canva.com/rest");

        // Configure OAuth2 access token for authorization: oauthAuthCode
        OAuth oauthAuthCode = (OAuth) defaultClient.getAuthentication("oauthAuthCode");
        oauthAuthCode.setAccessToken("YOUR ACCESS TOKEN");

        AutofillApi apiInstance = new AutofillApi(defaultClient);
        String jobId = "jobId_example"; // String | The design autofill job ID.
        try {
            GetDesignAutofillJobResponse result = apiInstance.getDesignAutofillJob(jobId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AutofillApi#getDesignAutofillJob");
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
| **jobId** | **String**| The design autofill job ID. | |

### Return type

[**GetDesignAutofillJobResponse**](GetDesignAutofillJobResponse.md)

### Authorization

[oauthAuthCode](../README.md#oauthAuthCode)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **404** | Not Found |  -  |
| **403** | Forbidden |  -  |
| **0** | Error Response |  -  |


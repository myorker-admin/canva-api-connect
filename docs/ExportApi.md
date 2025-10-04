# ExportApi

All URIs are relative to *https://api.canva.com/rest*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**createDesignExportJob**](ExportApi.md#createDesignExportJob) | **POST** /v1/exports |  |
| [**getDesignExportJob**](ExportApi.md#getDesignExportJob) | **GET** /v1/exports/{exportId} |  |


<a id="createDesignExportJob"></a>
# **createDesignExportJob**
> CreateDesignExportJobResponse createDesignExportJob(createDesignExportJobRequest)



Starts a new [asynchronous job](https://www.canva.dev/docs/connect/api-requests-responses/#asynchronous-job-endpoints) to export a file from Canva. Once the exported file is generated, you can download it using the URL(s) provided. The download URLs are only valid for 24 hours.  The request requires the design ID and the exported file format type.  Supported file formats (and export file type values): PDF (&#x60;pdf&#x60;), JPG (&#x60;jpg&#x60;), PNG (&#x60;png&#x60;), GIF (&#x60;gif&#x60;), Microsoft PowerPoint (&#x60;pptx&#x60;), and MP4 (&#x60;mp4&#x60;).  &lt;Note&gt;  For more information on the workflow for using asynchronous jobs, see [API requests and responses](https://www.canva.dev/docs/connect/api-requests-responses/#asynchronous-job-endpoints). You can check the status and get the results of export jobs created with this API using the [Get design export job API](https://www.canva.dev/docs/connect/api-reference/exports/get-design-export-job/).  &lt;/Note&gt;

### Example

```java
// Import classes:

import org.myorker.canva.ApiClient;
import org.myorker.canva.ApiException;
import org.myorker.canva.Configuration;
import org.myorker.canva.auth.*;
import org.openapitools.client.models.*;
import org.myorker.canva.api.ExportApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.canva.com/rest");

        // Configure OAuth2 access token for authorization: oauthAuthCode
        OAuth oauthAuthCode = (OAuth) defaultClient.getAuthentication("oauthAuthCode");
        oauthAuthCode.setAccessToken("YOUR ACCESS TOKEN");

        ExportApi apiInstance = new ExportApi(defaultClient);
        CreateDesignExportJobRequest createDesignExportJobRequest = new CreateDesignExportJobRequest(); // CreateDesignExportJobRequest | 
        try {
            CreateDesignExportJobResponse result = apiInstance.createDesignExportJob(createDesignExportJobRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ExportApi#createDesignExportJob");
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
| **createDesignExportJobRequest** | [**CreateDesignExportJobRequest**](CreateDesignExportJobRequest.md)|  | [optional] |

### Return type

[**CreateDesignExportJobResponse**](CreateDesignExportJobResponse.md)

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

<a id="getDesignExportJob"></a>
# **getDesignExportJob**
> GetDesignExportJobResponse getDesignExportJob(exportId)



Gets the result of a design export job that was created using the [Create design export job API](https://www.canva.dev/docs/connect/api-reference/exports/create-design-export-job/).  If the job is successful, the response includes an array of download URLs. Depending on the design type and export format, there is a download URL for each page in the design. The download URLs are only valid for 24 hours.  You might need to make multiple requests to this endpoint until you get a &#x60;success&#x60; or &#x60;failed&#x60; status. For more information on the workflow for using asynchronous jobs, see [API requests and responses](https://www.canva.dev/docs/connect/api-requests-responses/#asynchronous-job-endpoints).

### Example

```java
// Import classes:

import org.myorker.canva.Configuration;
import org.myorker.canva.ApiClient;
import org.myorker.canva.ApiException;
import org.myorker.canva.auth.*;
import org.openapitools.client.models.*;
import org.myorker.canva.api.ExportApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.canva.com/rest");

        // Configure OAuth2 access token for authorization: oauthAuthCode
        OAuth oauthAuthCode = (OAuth) defaultClient.getAuthentication("oauthAuthCode");
        oauthAuthCode.setAccessToken("YOUR ACCESS TOKEN");

        ExportApi apiInstance = new ExportApi(defaultClient);
        String exportId = "exportId_example"; // String | The export job ID.
        try {
            GetDesignExportJobResponse result = apiInstance.getDesignExportJob(exportId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling ExportApi#getDesignExportJob");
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
| **exportId** | **String**| The export job ID. | |

### Return type

[**GetDesignExportJobResponse**](GetDesignExportJobResponse.md)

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


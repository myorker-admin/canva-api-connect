# DesignImportApi

All URIs are relative to *https://api.canva.com/rest*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**createDesignImportJob**](DesignImportApi.md#createDesignImportJob) | **POST** /v1/imports |  |
| [**createUrlImportJob**](DesignImportApi.md#createUrlImportJob) | **POST** /v1/url-imports |  |
| [**getDesignImportJob**](DesignImportApi.md#getDesignImportJob) | **GET** /v1/imports/{jobId} |  |
| [**getUrlImportJob**](DesignImportApi.md#getUrlImportJob) | **GET** /v1/url-imports/{jobId} |  |


<a id="createDesignImportJob"></a>
# **createDesignImportJob**
> CreateDesignImportJobResponse createDesignImportJob(importMetadata, body)



Starts a new [asynchronous job](https://www.canva.dev/docs/connect/api-requests-responses/#asynchronous-job-endpoints) to import an external file as a new design in Canva.  The request format for this endpoint has an &#x60;application/octet-stream&#x60; body of bytes, and the information about the import is provided using an &#x60;Import-Metadata&#x60; header.  Supported file types for imports are listed in [Design imports overview](https://www.canva.dev/docs/connect/api-reference/design-imports/#supported-file-types).  &lt;Note&gt;  For more information on the workflow for using asynchronous jobs, see [API requests and responses](https://www.canva.dev/docs/connect/api-requests-responses/#asynchronous-job-endpoints). You can check the status and get the results of design import jobs created with this API using the [Get design import job API](https://www.canva.dev/docs/connect/api-reference/design-imports/get-design-import-job/).  &lt;/Note&gt;

### Example

```java
// Import classes:

import org.myorker.canva.ApiException;
import org.myorker.canva.ApiClient;
import org.myorker.canva.Configuration;
import org.myorker.canva.auth.*;
import org.myorker.canva.api.DesignImportApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.canva.com/rest");

        // Configure OAuth2 access token for authorization: oauthAuthCode
        OAuth oauthAuthCode = (OAuth) defaultClient.getAuthentication("oauthAuthCode");
        oauthAuthCode.setAccessToken("YOUR ACCESS TOKEN");

        DesignImportApi apiInstance = new DesignImportApi(defaultClient);
        DesignImportMetadata importMetadata = new DesignImportMetadata(); // DesignImportMetadata | 
        File body = new File("/path/to/file"); // File | Binary of the file to import.
        try {
            CreateDesignImportJobResponse result = apiInstance.createDesignImportJob(importMetadata, body);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling DesignImportApi#createDesignImportJob");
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
| **importMetadata** | [**DesignImportMetadata**](.md)|  | |
| **body** | **File**| Binary of the file to import. | |

### Return type

[**CreateDesignImportJobResponse**](CreateDesignImportJobResponse.md)

### Authorization

[oauthAuthCode](../README.md#oauthAuthCode)

### HTTP request headers

 - **Content-Type**: application/octet-stream
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **0** | Error Response |  -  |

<a id="createUrlImportJob"></a>
# **createUrlImportJob**
> CreateUrlImportJobResponse createUrlImportJob(createUrlImportJobRequest)



Starts a new [asynchronous job](https://www.canva.dev/docs/connect/api-requests-responses/#asynchronous-job-endpoints) to import an external file from a URL as a new design in Canva.  Supported file types for imports are listed in [Design imports overview](https://www.canva.dev/docs/connect/api-reference/design-imports/#supported-file-types).  &lt;Note&gt;  For more information on the workflow for using asynchronous jobs, see [API requests and responses](https://www.canva.dev/docs/connect/api-requests-responses/#asynchronous-job-endpoints). You can check the status and get the results of design import jobs created with this API using the [Get URL import job API](https://www.canva.dev/docs/connect/api-reference/design-imports/get-url-import-job/).  &lt;/Note&gt;

### Example

```java
// Import classes:

import org.myorker.canva.ApiClient;
import org.myorker.canva.ApiException;
import org.myorker.canva.Configuration;
import org.myorker.canva.auth.*;
import org.myorker.canva.api.DesignImportApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.canva.com/rest");

        // Configure OAuth2 access token for authorization: oauthAuthCode
        OAuth oauthAuthCode = (OAuth) defaultClient.getAuthentication("oauthAuthCode");
        oauthAuthCode.setAccessToken("YOUR ACCESS TOKEN");

        DesignImportApi apiInstance = new DesignImportApi(defaultClient);
        CreateUrlImportJobRequest createUrlImportJobRequest = new CreateUrlImportJobRequest(); // CreateUrlImportJobRequest | 
        try {
            CreateUrlImportJobResponse result = apiInstance.createUrlImportJob(createUrlImportJobRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling DesignImportApi#createUrlImportJob");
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
| **createUrlImportJobRequest** | [**CreateUrlImportJobRequest**](CreateUrlImportJobRequest.md)|  | |

### Return type

[**CreateUrlImportJobResponse**](CreateUrlImportJobResponse.md)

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

<a id="getDesignImportJob"></a>
# **getDesignImportJob**
> GetDesignImportJobResponse getDesignImportJob(jobId)



Gets the result of a design import job created using the [Create design import job API](https://www.canva.dev/docs/connect/api-reference/design-imports/create-design-import-job/).  You might need to make multiple requests to this endpoint until you get a &#x60;success&#x60; or &#x60;failed&#x60; status. For more information on the workflow for using asynchronous jobs, see [API requests and responses](https://www.canva.dev/docs/connect/api-requests-responses/#asynchronous-job-endpoints).

### Example

```java
// Import classes:

import org.myorker.canva.ApiClient;
import org.myorker.canva.Configuration;
import org.myorker.canva.ApiException;
import org.myorker.canva.auth.*;
import org.openapitools.client.models.*;
import org.myorker.canva.api.DesignImportApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.canva.com/rest");

        // Configure OAuth2 access token for authorization: oauthAuthCode
        OAuth oauthAuthCode = (OAuth) defaultClient.getAuthentication("oauthAuthCode");
        oauthAuthCode.setAccessToken("YOUR ACCESS TOKEN");

        DesignImportApi apiInstance = new DesignImportApi(defaultClient);
        String jobId = "f81b26fd-a33d-4c2d-9e8c-4a7aca798b17"; // String | The design import job ID.
        try {
            GetDesignImportJobResponse result = apiInstance.getDesignImportJob(jobId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling DesignImportApi#getDesignImportJob");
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
| **jobId** | **String**| The design import job ID. | |

### Return type

[**GetDesignImportJobResponse**](GetDesignImportJobResponse.md)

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

<a id="getUrlImportJob"></a>
# **getUrlImportJob**
> GetUrlImportJobResponse getUrlImportJob(jobId)



Gets the result of a URL import job created using the [Create URL import job API](https://www.canva.dev/docs/connect/api-reference/design-imports/create-url-import-job/).  You might need to make multiple requests to this endpoint until you get a &#x60;success&#x60; or &#x60;failed&#x60; status. For more information on the workflow for using asynchronous jobs, see [API requests and responses](https://www.canva.dev/docs/connect/api-requests-responses/#asynchronous-job-endpoints).

### Example

```java
// Import classes:

import org.myorker.canva.ApiClient;
import org.myorker.canva.ApiException;
import org.myorker.canva.Configuration;
import org.myorker.canva.auth.*;
import org.openapitools.client.models.*;
import org.myorker.canva.api.DesignImportApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.canva.com/rest");

        // Configure OAuth2 access token for authorization: oauthAuthCode
        OAuth oauthAuthCode = (OAuth) defaultClient.getAuthentication("oauthAuthCode");
        oauthAuthCode.setAccessToken("YOUR ACCESS TOKEN");

        DesignImportApi apiInstance = new DesignImportApi(defaultClient);
        String jobId = "f81b26fd-a33d-4c2d-9e8c-4a7aca798b17"; // String | The ID of the URL import job.
        try {
            GetUrlImportJobResponse result = apiInstance.getUrlImportJob(jobId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling DesignImportApi#getUrlImportJob");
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
| **jobId** | **String**| The ID of the URL import job. | |

### Return type

[**GetUrlImportJobResponse**](GetUrlImportJobResponse.md)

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


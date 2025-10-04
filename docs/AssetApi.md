# AssetApi

All URIs are relative to *https://api.canva.com/rest*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**createAssetUploadJob**](AssetApi.md#createAssetUploadJob) | **POST** /v1/asset-uploads |  |
| [**createUrlAssetUploadJob**](AssetApi.md#createUrlAssetUploadJob) | **POST** /v1/url-asset-uploads |  |
| [**deleteAsset**](AssetApi.md#deleteAsset) | **DELETE** /v1/assets/{assetId} |  |
| [**getAsset**](AssetApi.md#getAsset) | **GET** /v1/assets/{assetId} |  |
| [**getAssetUploadJob**](AssetApi.md#getAssetUploadJob) | **GET** /v1/asset-uploads/{jobId} |  |
| [**getUrlAssetUploadJob**](AssetApi.md#getUrlAssetUploadJob) | **GET** /v1/url-asset-uploads/{jobId} |  |
| [**updateAsset**](AssetApi.md#updateAsset) | **PATCH** /v1/assets/{assetId} |  |


<a id="createAssetUploadJob"></a>
# **createAssetUploadJob**
> CreateAssetUploadJobResponse createAssetUploadJob(assetUploadMetadata, body)



Starts a new [asynchronous job](https://www.canva.dev/docs/connect/api-requests-responses/#asynchronous-job-endpoints) to upload an asset to the user&#39;s content library. Supported file types for assets are listed in the [Assets API overview](https://www.canva.dev/docs/connect/api-reference/assets/).  The request format for this endpoint is an &#x60;application/octet-stream&#x60; body of bytes. Attach information about the upload using an &#x60;Asset-Upload-Metadata&#x60; header.   &lt;Note&gt;  For more information on the workflow for using asynchronous jobs, see [API requests and responses](https://www.canva.dev/docs/connect/api-requests-responses/#asynchronous-job-endpoints). You can check the status and get the results of asset upload jobs created with this API using the [Get asset upload job API](https://www.canva.dev/docs/connect/api-reference/assets/get-asset-upload-job/).  &lt;/Note&gt;

### Example

```java
// Import classes:

import org.myorker.canva.ApiClient;
import org.myorker.canva.ApiException;
import org.myorker.canva.Configuration;
import org.myorker.canva.auth.*;
import org.openapitools.client.models.*;
import org.myorker.canva.api.AssetApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.canva.com/rest");

        // Configure OAuth2 access token for authorization: oauthAuthCode
        OAuth oauthAuthCode = (OAuth) defaultClient.getAuthentication("oauthAuthCode");
        oauthAuthCode.setAccessToken("YOUR ACCESS TOKEN");

        AssetApi apiInstance = new AssetApi(defaultClient);
        AssetUploadMetadata assetUploadMetadata = new AssetUploadMetadata(); // AssetUploadMetadata | 
        File body = new File("/path/to/file"); // File | Binary of the asset to upload.
        try {
            CreateAssetUploadJobResponse result = apiInstance.createAssetUploadJob(assetUploadMetadata, body);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AssetApi#createAssetUploadJob");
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
| **assetUploadMetadata** | [**AssetUploadMetadata**](.md)|  | |
| **body** | **File**| Binary of the asset to upload. | |

### Return type

[**CreateAssetUploadJobResponse**](CreateAssetUploadJobResponse.md)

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

<a id="createUrlAssetUploadJob"></a>
# **createUrlAssetUploadJob**
> CreateUrlAssetUploadJobResponse createUrlAssetUploadJob(createUrlAssetUploadJobRequest)



&lt;Warning&gt;  This API is currently provided as a preview. Be aware of the following:  - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users.  &lt;/Warning&gt;  Starts a new [asynchronous job](https://www.canva.dev/docs/connect/api-requests-responses/#asynchronous-job-endpoints) to upload an asset from a URL to the user&#39;s content library. Supported file types for assets are listed in the [Assets API overview](https://www.canva.dev/docs/connect/api-reference/assets/).  &lt;Note&gt;  Uploading a video asset from a URL is limited to a maximum 100MB file size. For importing larger video files, use the [Create asset upload job API](https://www.canva.dev/docs/connect/api-reference/assets/create-asset-upload-job/). &lt;/Note&gt;  &lt;Note&gt; For more information on the workflow for using asynchronous jobs, see [API requests and responses](https://www.canva.dev/docs/connect/api-requests-responses/#asynchronous-job-endpoints). You can check the status and get the results of asset upload jobs created with this API using the [Get asset upload job via URL API](https://www.canva.dev/docs/connect/api-reference/assets/get-url-asset-upload-job/). &lt;/Note&gt;

### Example

```java
// Import classes:

import org.myorker.canva.ApiClient;
import org.myorker.canva.ApiException;
import org.myorker.canva.Configuration;
import org.myorker.canva.auth.*;
import org.myorker.canva.api.AssetApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.canva.com/rest");

        // Configure OAuth2 access token for authorization: oauthAuthCode
        OAuth oauthAuthCode = (OAuth) defaultClient.getAuthentication("oauthAuthCode");
        oauthAuthCode.setAccessToken("YOUR ACCESS TOKEN");

        AssetApi apiInstance = new AssetApi(defaultClient);
        CreateUrlAssetUploadJobRequest createUrlAssetUploadJobRequest = new CreateUrlAssetUploadJobRequest(); // CreateUrlAssetUploadJobRequest | 
        try {
            CreateUrlAssetUploadJobResponse result = apiInstance.createUrlAssetUploadJob(createUrlAssetUploadJobRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AssetApi#createUrlAssetUploadJob");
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
| **createUrlAssetUploadJobRequest** | [**CreateUrlAssetUploadJobRequest**](CreateUrlAssetUploadJobRequest.md)|  | |

### Return type

[**CreateUrlAssetUploadJobResponse**](CreateUrlAssetUploadJobResponse.md)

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

<a id="deleteAsset"></a>
# **deleteAsset**
> deleteAsset(assetId)



You can delete an asset by specifying its &#x60;assetId&#x60;. This operation mirrors the behavior in the Canva UI. Deleting an item moves it to the trash. Deleting an asset doesn&#39;t remove it from designs that already use it.

### Example

```java
// Import classes:

import org.myorker.canva.ApiClient;
import org.myorker.canva.ApiException;
import org.myorker.canva.Configuration;
import org.myorker.canva.auth.*;
import org.myorker.canva.api.AssetApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.canva.com/rest");

        // Configure OAuth2 access token for authorization: oauthAuthCode
        OAuth oauthAuthCode = (OAuth) defaultClient.getAuthentication("oauthAuthCode");
        oauthAuthCode.setAccessToken("YOUR ACCESS TOKEN");

        AssetApi apiInstance = new AssetApi(defaultClient);
        String assetId = "assetId_example"; // String | The ID of the asset.
        try {
            apiInstance.deleteAsset(assetId);
        } catch (ApiException e) {
            System.err.println("Exception when calling AssetApi#deleteAsset");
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
| **assetId** | **String**| The ID of the asset. | |

### Return type

null (empty response body)

### Authorization

[oauthAuthCode](../README.md#oauthAuthCode)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **204** | OK |  -  |
| **0** | Error Response |  -  |

<a id="getAsset"></a>
# **getAsset**
> GetAssetResponse getAsset(assetId)



You can retrieve the metadata of an asset by specifying its &#x60;assetId&#x60;.

### Example

```java
// Import classes:

import org.myorker.canva.ApiClient;
import org.myorker.canva.ApiException;
import org.myorker.canva.Configuration;
import org.myorker.canva.auth.*;
import org.openapitools.client.models.*;
import org.myorker.canva.api.AssetApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.canva.com/rest");

        // Configure OAuth2 access token for authorization: oauthAuthCode
        OAuth oauthAuthCode = (OAuth) defaultClient.getAuthentication("oauthAuthCode");
        oauthAuthCode.setAccessToken("YOUR ACCESS TOKEN");

        AssetApi apiInstance = new AssetApi(defaultClient);
        String assetId = "assetId_example"; // String | The ID of the asset.
        try {
            GetAssetResponse result = apiInstance.getAsset(assetId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AssetApi#getAsset");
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
| **assetId** | **String**| The ID of the asset. | |

### Return type

[**GetAssetResponse**](GetAssetResponse.md)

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

<a id="getAssetUploadJob"></a>
# **getAssetUploadJob**
> GetAssetUploadJobResponse getAssetUploadJob(jobId)



Get the result of an asset upload job that was created using the [Create asset upload job API](https://www.canva.dev/docs/connect/api-reference/assets/create-asset-upload-job/).  You might need to make multiple requests to this endpoint until you get a &#x60;success&#x60; or &#x60;failed&#x60; status. For more information on the workflow for using asynchronous jobs, see [API requests and responses](https://www.canva.dev/docs/connect/api-requests-responses/#asynchronous-job-endpoints).

### Example

```java
// Import classes:

import org.myorker.canva.ApiClient;
import org.myorker.canva.ApiException;
import org.myorker.canva.Configuration;
import org.myorker.canva.auth.*;
import org.openapitools.client.models.*;
import org.myorker.canva.api.AssetApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.canva.com/rest");

        // Configure OAuth2 access token for authorization: oauthAuthCode
        OAuth oauthAuthCode = (OAuth) defaultClient.getAuthentication("oauthAuthCode");
        oauthAuthCode.setAccessToken("YOUR ACCESS TOKEN");

        AssetApi apiInstance = new AssetApi(defaultClient);
        String jobId = "jobId_example"; // String | The asset upload job ID.
        try {
            GetAssetUploadJobResponse result = apiInstance.getAssetUploadJob(jobId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AssetApi#getAssetUploadJob");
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
| **jobId** | **String**| The asset upload job ID. | |

### Return type

[**GetAssetUploadJobResponse**](GetAssetUploadJobResponse.md)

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

<a id="getUrlAssetUploadJob"></a>
# **getUrlAssetUploadJob**
> GetUrlAssetUploadJobResponse getUrlAssetUploadJob(jobId)



&lt;Warning&gt;  This API is currently provided as a preview. Be aware of the following:  - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users.  &lt;/Warning&gt;  Get the result of an asset upload job that was created using the [Create asset upload job via URL API](https://www.canva.dev/docs/connect/api-reference/assets/create-url-asset-upload-job/).  You might need to make multiple requests to this endpoint until you get a &#x60;success&#x60; or &#x60;failed&#x60; status. For more information on the workflow for using asynchronous jobs, see [API requests and responses](https://www.canva.dev/docs/connect/api-requests-responses/#asynchronous-job-endpoints).

### Example

```java
// Import classes:

import org.myorker.canva.ApiClient;
import org.myorker.canva.ApiException;
import org.myorker.canva.Configuration;
import org.myorker.canva.auth.*;
import org.openapitools.client.models.*;
import org.myorker.canva.api.AssetApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.canva.com/rest");

        // Configure OAuth2 access token for authorization: oauthAuthCode
        OAuth oauthAuthCode = (OAuth) defaultClient.getAuthentication("oauthAuthCode");
        oauthAuthCode.setAccessToken("YOUR ACCESS TOKEN");

        AssetApi apiInstance = new AssetApi(defaultClient);
        String jobId = "jobId_example"; // String | The asset upload job ID.
        try {
            GetUrlAssetUploadJobResponse result = apiInstance.getUrlAssetUploadJob(jobId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AssetApi#getUrlAssetUploadJob");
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
| **jobId** | **String**| The asset upload job ID. | |

### Return type

[**GetUrlAssetUploadJobResponse**](GetUrlAssetUploadJobResponse.md)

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

<a id="updateAsset"></a>
# **updateAsset**
> UpdateAssetResponse updateAsset(assetId, updateAssetRequest)



You can update the name and tags of an asset by specifying its &#x60;assetId&#x60;. Updating the tags replaces all existing tags of the asset.

### Example

```java
// Import classes:

import org.myorker.canva.Configuration;
import org.myorker.canva.ApiClient;
import org.myorker.canva.ApiException;
import org.myorker.canva.auth.*;
import org.myorker.canva.api.AssetApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.canva.com/rest");

        // Configure OAuth2 access token for authorization: oauthAuthCode
        OAuth oauthAuthCode = (OAuth) defaultClient.getAuthentication("oauthAuthCode");
        oauthAuthCode.setAccessToken("YOUR ACCESS TOKEN");

        AssetApi apiInstance = new AssetApi(defaultClient);
        String assetId = "assetId_example"; // String | The ID of the asset.
        UpdateAssetRequest updateAssetRequest = new UpdateAssetRequest(); // UpdateAssetRequest | 
        try {
            UpdateAssetResponse result = apiInstance.updateAsset(assetId, updateAssetRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling AssetApi#updateAsset");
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
| **assetId** | **String**| The ID of the asset. | |
| **updateAssetRequest** | [**UpdateAssetRequest**](UpdateAssetRequest.md)|  | [optional] |

### Return type

[**UpdateAssetResponse**](UpdateAssetResponse.md)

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


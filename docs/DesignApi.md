# DesignApi

All URIs are relative to *https://api.canva.com/rest*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**createDesign**](DesignApi.md#createDesign) | **POST** /v1/designs |  |
| [**getDesign**](DesignApi.md#getDesign) | **GET** /v1/designs/{designId} |  |
| [**getDesignExportFormats**](DesignApi.md#getDesignExportFormats) | **GET** /v1/designs/{designId}/export-formats |  |
| [**getDesignPages**](DesignApi.md#getDesignPages) | **GET** /v1/designs/{designId}/pages |  |
| [**listDesigns**](DesignApi.md#listDesigns) | **GET** /v1/designs |  |


<a id="createDesign"></a>
# **createDesign**
> CreateDesignResponse createDesign(createDesignRequest)



Creates a new Canva design. To create a new design, you can either:  - Use a preset design type. - Set height and width dimensions for a custom design.  Additionally, you can also provide the &#x60;asset_id&#x60; of an asset in the user&#39;s [projects](https://www.canva.com/help/find-designs-and-folders/) to add to the new design. Currently, this only supports image assets. To list the assets in a folder in the user&#39;s projects, use the [List folder items API](https://www.canva.dev/docs/connect/api-reference/folders/list-folder-items/).  NOTE: Blank designs created with this API are automatically deleted if they&#39;re not edited within 7 days. These blank designs bypass the user&#39;s Canva trash and are permanently deleted.

### Example

```java
// Import classes:

import org.myorker.canva.ApiClient;
import org.myorker.canva.ApiException;
import org.myorker.canva.Configuration;
import org.myorker.canva.auth.*;
import org.openapitools.client.models.*;
import org.myorker.canva.api.DesignApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.canva.com/rest");

        // Configure OAuth2 access token for authorization: oauthAuthCode
        OAuth oauthAuthCode = (OAuth) defaultClient.getAuthentication("oauthAuthCode");
        oauthAuthCode.setAccessToken("YOUR ACCESS TOKEN");

        DesignApi apiInstance = new DesignApi(defaultClient);
        CreateDesignRequest createDesignRequest = new CreateDesignRequest(); // CreateDesignRequest | 
        try {
            CreateDesignResponse result = apiInstance.createDesign(createDesignRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling DesignApi#createDesign");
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
| **createDesignRequest** | [**CreateDesignRequest**](CreateDesignRequest.md)|  | [optional] |

### Return type

[**CreateDesignResponse**](CreateDesignResponse.md)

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

<a id="getDesign"></a>
# **getDesign**
> GetDesignResponse getDesign(designId)



Gets the metadata for a design. This includes owner information, URLs for editing and viewing, and thumbnail information.

### Example

```java
// Import classes:

import org.myorker.canva.ApiClient;
import org.myorker.canva.Configuration;
import org.myorker.canva.ApiException;
import org.myorker.canva.auth.*;
import org.openapitools.client.models.*;
import org.myorker.canva.api.DesignApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.canva.com/rest");

        // Configure OAuth2 access token for authorization: oauthAuthCode
        OAuth oauthAuthCode = (OAuth) defaultClient.getAuthentication("oauthAuthCode");
        oauthAuthCode.setAccessToken("YOUR ACCESS TOKEN");

        DesignApi apiInstance = new DesignApi(defaultClient);
        String designId = "designId_example"; // String | The design ID.
        try {
            GetDesignResponse result = apiInstance.getDesign(designId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling DesignApi#getDesign");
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
| **designId** | **String**| The design ID. | |

### Return type

[**GetDesignResponse**](GetDesignResponse.md)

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

<a id="getDesignExportFormats"></a>
# **getDesignExportFormats**
> GetDesignExportFormatsResponse getDesignExportFormats(designId)



&lt;Warning&gt;  This API is currently provided as a preview. Be aware of the following:  - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users.  &lt;/Warning&gt;  Lists the available file formats for [exporting a design](https://www.canva.dev/docs/connect/api-reference/exports/create-design-export-job/).

### Example

```java
// Import classes:

import org.myorker.canva.Configuration;
import org.myorker.canva.ApiClient;
import org.myorker.canva.ApiException;
import org.myorker.canva.auth.*;
import org.openapitools.client.models.*;
import org.myorker.canva.api.DesignApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.canva.com/rest");

        // Configure OAuth2 access token for authorization: oauthAuthCode
        OAuth oauthAuthCode = (OAuth) defaultClient.getAuthentication("oauthAuthCode");
        oauthAuthCode.setAccessToken("YOUR ACCESS TOKEN");

        DesignApi apiInstance = new DesignApi(defaultClient);
        String designId = "designId_example"; // String | The design ID.
        try {
            GetDesignExportFormatsResponse result = apiInstance.getDesignExportFormats(designId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling DesignApi#getDesignExportFormats");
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
| **designId** | **String**| The design ID. | |

### Return type

[**GetDesignExportFormatsResponse**](GetDesignExportFormatsResponse.md)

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

<a id="getDesignPages"></a>
# **getDesignPages**
> GetDesignPagesResponse getDesignPages(designId, offset, limit)



&lt;Warning&gt;  This API is currently provided as a preview. Be aware of the following:  - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users.  &lt;/Warning&gt;  Lists metadata for pages in a design, such as page-specific thumbnails.  For the specified design, you can provide &#x60;offset&#x60; and &#x60;limit&#x60; values to specify the range of pages to return.  NOTE: Some design types don&#39;t have pages (for example, Canva docs).

### Example

```java
// Import classes:

import org.myorker.canva.ApiClient;
import org.myorker.canva.ApiException;
import org.myorker.canva.Configuration;
import org.myorker.canva.auth.*;
import org.openapitools.client.models.*;
import org.myorker.canva.api.DesignApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.canva.com/rest");

        // Configure OAuth2 access token for authorization: oauthAuthCode
        OAuth oauthAuthCode = (OAuth) defaultClient.getAuthentication("oauthAuthCode");
        oauthAuthCode.setAccessToken("YOUR ACCESS TOKEN");

        DesignApi apiInstance = new DesignApi(defaultClient);
        String designId = "designId_example"; // String | The design ID.
        Integer offset = 1; // Integer | The page index to start the range of pages to return.  Pages are indexed using one-based numbering, so the first page in a design has the index value `1`. 
        Integer limit = 50; // Integer | The number of pages to return, starting at the page index specified using the `offset` parameter.
        try {
            GetDesignPagesResponse result = apiInstance.getDesignPages(designId, offset, limit);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling DesignApi#getDesignPages");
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
| **designId** | **String**| The design ID. | |
| **offset** | **Integer**| The page index to start the range of pages to return.  Pages are indexed using one-based numbering, so the first page in a design has the index value &#x60;1&#x60;.  | [optional] [default to 1] |
| **limit** | **Integer**| The number of pages to return, starting at the page index specified using the &#x60;offset&#x60; parameter. | [optional] [default to 50] |

### Return type

[**GetDesignPagesResponse**](GetDesignPagesResponse.md)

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

<a id="listDesigns"></a>
# **listDesigns**
> GetListDesignResponse listDesigns(query, continuation, ownership, sortBy)



Lists metadata for all the designs in a Canva user&#39;s [projects](https://www.canva.com/help/find-designs-and-folders/). You can also:  - Use search terms to filter the listed designs. - Show designs either created by, or shared with the user. - Sort the results.

### Example

```java
// Import classes:

import org.myorker.canva.ApiClient;
import org.myorker.canva.ApiException;
import org.myorker.canva.Configuration;
import org.myorker.canva.auth.*;
import org.openapitools.client.models.*;
import org.myorker.canva.api.DesignApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.canva.com/rest");

        // Configure OAuth2 access token for authorization: oauthAuthCode
        OAuth oauthAuthCode = (OAuth) defaultClient.getAuthentication("oauthAuthCode");
        oauthAuthCode.setAccessToken("YOUR ACCESS TOKEN");

        DesignApi apiInstance = new DesignApi(defaultClient);
        String query = "party invites"; // String | Lets you search the user's designs, and designs shared with the user, using a search term or terms.
        String continuation = "RkFGMgXlsVTDbMd:MR3L0QjiaUzycIAjx0yMyuNiV0OildoiOwL0x32G4NjNu4FwtAQNxowUQNMMYN"; // String | If the success response contains a continuation token, the list contains more designs you can list. You can use this token as a query parameter and retrieve more designs from the list, for example `/v1/designs?continuation={continuation}`.  To retrieve all of a user's designs, you might need to make multiple requests.
        OwnershipType ownership = OwnershipType.fromValue("any"); // OwnershipType | Filter the list of designs based on the user's ownership of the designs.
        SortByType sortBy = SortByType.fromValue("relevance"); // SortByType | Sort the list of designs.
        try {
            GetListDesignResponse result = apiInstance.listDesigns(query, continuation, ownership, sortBy);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling DesignApi#listDesigns");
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
| **query** | **String**| Lets you search the user&#39;s designs, and designs shared with the user, using a search term or terms. | [optional] |
| **continuation** | **String**| If the success response contains a continuation token, the list contains more designs you can list. You can use this token as a query parameter and retrieve more designs from the list, for example &#x60;/v1/designs?continuation&#x3D;{continuation}&#x60;.  To retrieve all of a user&#39;s designs, you might need to make multiple requests. | [optional] |
| **ownership** | [**OwnershipType**](.md)| Filter the list of designs based on the user&#39;s ownership of the designs. | [optional] [default to any] [enum: any, owned, shared] |
| **sortBy** | [**SortByType**](.md)| Sort the list of designs. | [optional] [default to relevance] [enum: relevance, modified_descending, modified_ascending, title_descending, title_ascending] |

### Return type

[**GetListDesignResponse**](GetListDesignResponse.md)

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


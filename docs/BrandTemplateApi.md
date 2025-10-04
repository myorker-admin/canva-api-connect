# BrandTemplateApi

All URIs are relative to *https://api.canva.com/rest*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**getBrandTemplate**](BrandTemplateApi.md#getBrandTemplate) | **GET** /v1/brand-templates/{brandTemplateId} |  |
| [**getBrandTemplateDataset**](BrandTemplateApi.md#getBrandTemplateDataset) | **GET** /v1/brand-templates/{brandTemplateId}/dataset |  |
| [**listBrandTemplates**](BrandTemplateApi.md#listBrandTemplates) | **GET** /v1/brand-templates |  |


<a id="getBrandTemplate"></a>
# **getBrandTemplate**
> GetBrandTemplateResponse getBrandTemplate(brandTemplateId)



&lt;Warning&gt;  Soon, all brand template IDs will be updated to a new format. If your integration stores brand template IDs, you&#39;ll need to migrate to use the new IDs. After we implement this change, you&#39;ll have 6 months to migrate before the old IDs are removed.  &lt;/Warning&gt;  &lt;Note&gt;  To use this API, your integration must act on behalf of a user that&#39;s a member of a [Canva Enterprise](https://www.canva.com/enterprise/) organization.  &lt;/Note&gt;  Retrieves the metadata for a brand template.

### Example

```java
// Import classes:

import org.myorker.canva.ApiClient;
import org.myorker.canva.ApiException;
import org.myorker.canva.Configuration;
import org.myorker.canva.auth.*;
import org.openapitools.client.models.*;
import org.myorker.canva.api.BrandTemplateApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.canva.com/rest");

        // Configure OAuth2 access token for authorization: oauthAuthCode
        OAuth oauthAuthCode = (OAuth) defaultClient.getAuthentication("oauthAuthCode");
        oauthAuthCode.setAccessToken("YOUR ACCESS TOKEN");

        BrandTemplateApi apiInstance = new BrandTemplateApi(defaultClient);
        String brandTemplateId = "brandTemplateId_example"; // String | The brand template ID.
        try {
            GetBrandTemplateResponse result = apiInstance.getBrandTemplate(brandTemplateId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BrandTemplateApi#getBrandTemplate");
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
| **brandTemplateId** | **String**| The brand template ID. | |

### Return type

[**GetBrandTemplateResponse**](GetBrandTemplateResponse.md)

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

<a id="getBrandTemplateDataset"></a>
# **getBrandTemplateDataset**
> GetBrandTemplateDatasetResponse getBrandTemplateDataset(brandTemplateId)



&lt;Warning&gt;  Soon, all brand template IDs will be updated to a new format. If your integration stores brand template IDs, you&#39;ll need to migrate to use the new IDs. After we implement this change, you&#39;ll have 6 months to migrate before the old IDs are removed.  &lt;/Warning&gt;  &lt;Note&gt;  To use this API, your integration must act on behalf of a user that&#39;s a member of a [Canva Enterprise](https://www.canva.com/enterprise/) organization.  &lt;/Note&gt;  Gets the dataset definition of a brand template. If the brand template contains autofill data fields, this API returns an object with the data field names and the type of data they accept.  Available data field types include:  - Images - Text - Charts  You can autofill a brand template using the [Create a design autofill job API](https://www.canva.dev/docs/connect/api-reference/autofills/create-design-autofill-job/).  WARNING: Chart data fields are a [preview feature](https://www.canva.dev/docs/connect/#preview-apis). There might be unannounced breaking changes to this feature which won&#39;t produce a new API version.

### Example

```java
// Import classes:

import org.myorker.canva.ApiClient;
import org.myorker.canva.Configuration;
import org.myorker.canva.ApiException;
import org.myorker.canva.auth.*;
import org.openapitools.client.models.*;
import org.myorker.canva.api.BrandTemplateApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.canva.com/rest");

        // Configure OAuth2 access token for authorization: oauthAuthCode
        OAuth oauthAuthCode = (OAuth) defaultClient.getAuthentication("oauthAuthCode");
        oauthAuthCode.setAccessToken("YOUR ACCESS TOKEN");

        BrandTemplateApi apiInstance = new BrandTemplateApi(defaultClient);
        String brandTemplateId = "brandTemplateId_example"; // String | The brand template ID.
        try {
            GetBrandTemplateDatasetResponse result = apiInstance.getBrandTemplateDataset(brandTemplateId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BrandTemplateApi#getBrandTemplateDataset");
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
| **brandTemplateId** | **String**| The brand template ID. | |

### Return type

[**GetBrandTemplateDatasetResponse**](GetBrandTemplateDatasetResponse.md)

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

<a id="listBrandTemplates"></a>
# **listBrandTemplates**
> ListBrandTemplatesResponse listBrandTemplates(query, continuation, ownership, sortBy, dataset)



&lt;Warning&gt;  Soon, all brand template IDs will be updated to a new format. If your integration stores brand template IDs, you&#39;ll need to migrate to use the new IDs. After we implement this change, you&#39;ll have 6 months to migrate before the old IDs are removed.  &lt;/Warning&gt;  &lt;Note&gt;  To use this API, your integration must act on behalf of a user that&#39;s a member of a [Canva Enterprise](https://www.canva.com/enterprise/) organization.  &lt;/Note&gt;  Get a list of the [brand templates](https://www.canva.com/help/publish-team-template/) the user has access to.

### Example

```java
// Import classes:

import org.myorker.canva.ApiException;
import org.myorker.canva.ApiClient;
import org.myorker.canva.Configuration;
import org.myorker.canva.auth.*;
import org.openapitools.client.models.*;
import org.myorker.canva.api.BrandTemplateApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.canva.com/rest");

        // Configure OAuth2 access token for authorization: oauthAuthCode
        OAuth oauthAuthCode = (OAuth) defaultClient.getAuthentication("oauthAuthCode");
        oauthAuthCode.setAccessToken("YOUR ACCESS TOKEN");

        BrandTemplateApi apiInstance = new BrandTemplateApi(defaultClient);
        String query = "query_example"; // String | Lets you search the brand templates available to the user using a search term or terms.
        String continuation = "continuation_example"; // String | If the success response contains a continuation token, the user has access to more brand templates you can list. You can use this token as a query parameter and retrieve more templates from the list, for example `/v1/brand-templates?continuation={continuation}`. To retrieve all the brand templates available to the user, you might need to make multiple requests.
        OwnershipType ownership = OwnershipType.fromValue("any"); // OwnershipType | Filter the list of brand templates based on the user's ownership of the brand templates.
        SortByType sortBy = SortByType.fromValue("relevance"); // SortByType | Sort the list of brand templates.
        DatasetFilter dataset = DatasetFilter.fromValue("any"); // DatasetFilter | Filter the list of brand templates based on the brand templates' dataset definitions. Brand templates with dataset definitions are mainly used with the [Autofill APIs](https://www.canva.dev/docs/connect/api-reference/autofills/).
        try {
            ListBrandTemplatesResponse result = apiInstance.listBrandTemplates(query, continuation, ownership, sortBy, dataset);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling BrandTemplateApi#listBrandTemplates");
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
| **query** | **String**| Lets you search the brand templates available to the user using a search term or terms. | [optional] |
| **continuation** | **String**| If the success response contains a continuation token, the user has access to more brand templates you can list. You can use this token as a query parameter and retrieve more templates from the list, for example &#x60;/v1/brand-templates?continuation&#x3D;{continuation}&#x60;. To retrieve all the brand templates available to the user, you might need to make multiple requests. | [optional] |
| **ownership** | [**OwnershipType**](.md)| Filter the list of brand templates based on the user&#39;s ownership of the brand templates. | [optional] [default to any] [enum: any, owned, shared] |
| **sortBy** | [**SortByType**](.md)| Sort the list of brand templates. | [optional] [default to relevance] [enum: relevance, modified_descending, modified_ascending, title_descending, title_ascending] |
| **dataset** | [**DatasetFilter**](.md)| Filter the list of brand templates based on the brand templates&#39; dataset definitions. Brand templates with dataset definitions are mainly used with the [Autofill APIs](https://www.canva.dev/docs/connect/api-reference/autofills/). | [optional] [default to any] [enum: any, non_empty] |

### Return type

[**ListBrandTemplatesResponse**](ListBrandTemplatesResponse.md)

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


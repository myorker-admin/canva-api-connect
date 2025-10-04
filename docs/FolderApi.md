# FolderApi

All URIs are relative to *https://api.canva.com/rest*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**createFolder**](FolderApi.md#createFolder) | **POST** /v1/folders |  |
| [**deleteFolder**](FolderApi.md#deleteFolder) | **DELETE** /v1/folders/{folderId} |  |
| [**getFolder**](FolderApi.md#getFolder) | **GET** /v1/folders/{folderId} |  |
| [**listFolderItems**](FolderApi.md#listFolderItems) | **GET** /v1/folders/{folderId}/items |  |
| [**moveFolderItem**](FolderApi.md#moveFolderItem) | **POST** /v1/folders/move |  |
| [**updateFolder**](FolderApi.md#updateFolder) | **PATCH** /v1/folders/{folderId} |  |


<a id="createFolder"></a>
# **createFolder**
> CreateFolderResponse createFolder(createFolderRequest)



Creates a folder in one of the following locations:  - The top level of a Canva user&#39;s [projects](https://www.canva.com/help/find-designs-and-folders/) (using the ID &#x60;root&#x60;), - The user&#39;s Uploads folder (using the ID &#x60;uploads&#x60;), - Another folder (using the parent folder&#39;s ID).  When a folder is successfully created, the endpoint returns its folder ID, along with other information.

### Example

```java
// Import classes:

import org.myorker.canva.ApiClient;
import org.myorker.canva.ApiException;
import org.myorker.canva.Configuration;
import org.myorker.canva.auth.*;
import org.openapitools.client.models.*;
import org.myorker.canva.api.FolderApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.canva.com/rest");

        // Configure OAuth2 access token for authorization: oauthAuthCode
        OAuth oauthAuthCode = (OAuth) defaultClient.getAuthentication("oauthAuthCode");
        oauthAuthCode.setAccessToken("YOUR ACCESS TOKEN");

        FolderApi apiInstance = new FolderApi(defaultClient);
        CreateFolderRequest createFolderRequest = new CreateFolderRequest(); // CreateFolderRequest | 
        try {
            CreateFolderResponse result = apiInstance.createFolder(createFolderRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling FolderApi#createFolder");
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
| **createFolderRequest** | [**CreateFolderRequest**](CreateFolderRequest.md)|  | |

### Return type

[**CreateFolderResponse**](CreateFolderResponse.md)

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

<a id="deleteFolder"></a>
# **deleteFolder**
> deleteFolder(folderId)



Deletes a folder with the specified &#x60;folderID&#x60;. Deleting a folder moves the user&#39;s content in the folder to the [Trash](https://www.canva.com/help/deleted-designs/) and content owned by other users is moved to the top level of the owner&#39;s [projects](https://www.canva.com/help/find-designs-and-folders/).

### Example

```java
// Import classes:

import org.myorker.canva.ApiClient;
import org.myorker.canva.Configuration;
import org.myorker.canva.ApiException;
import org.myorker.canva.auth.*;
import org.myorker.canva.api.FolderApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.canva.com/rest");

        // Configure OAuth2 access token for authorization: oauthAuthCode
        OAuth oauthAuthCode = (OAuth) defaultClient.getAuthentication("oauthAuthCode");
        oauthAuthCode.setAccessToken("YOUR ACCESS TOKEN");

        FolderApi apiInstance = new FolderApi(defaultClient);
        String folderId = "FAF2lZtloor"; // String | The folder ID.
        try {
            apiInstance.deleteFolder(folderId);
        } catch (ApiException e) {
            System.err.println("Exception when calling FolderApi#deleteFolder");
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
| **folderId** | **String**| The folder ID. | |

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

<a id="getFolder"></a>
# **getFolder**
> GetFolderResponse getFolder(folderId)



Gets the name and other details of a folder using a folder&#39;s &#x60;folderID&#x60;.

### Example

```java
// Import classes:

import org.myorker.canva.ApiClient;
import org.myorker.canva.ApiException;
import org.myorker.canva.Configuration;
import org.myorker.canva.auth.*;
import org.openapitools.client.models.*;
import org.myorker.canva.api.FolderApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.canva.com/rest");

        // Configure OAuth2 access token for authorization: oauthAuthCode
        OAuth oauthAuthCode = (OAuth) defaultClient.getAuthentication("oauthAuthCode");
        oauthAuthCode.setAccessToken("YOUR ACCESS TOKEN");

        FolderApi apiInstance = new FolderApi(defaultClient);
        String folderId = "FAF2lZtloor"; // String | The folder ID.
        try {
            GetFolderResponse result = apiInstance.getFolder(folderId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling FolderApi#getFolder");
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
| **folderId** | **String**| The folder ID. | |

### Return type

[**GetFolderResponse**](GetFolderResponse.md)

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

<a id="listFolderItems"></a>
# **listFolderItems**
> ListFolderItemsResponse listFolderItems(folderId, continuation, itemTypes, sortBy)



Lists the items in a folder, including each item&#39;s &#x60;type&#x60;.  Folders can contain:  - Other folders. - Designs, such as Instagram posts, Presentations, and Documents ([Canva Docs](https://www.canva.com/create/documents/)). - Image assets.  Currently, video assets are not returned in the response.

### Example

```java
// Import classes:

import org.myorker.canva.ApiClient;
import org.myorker.canva.ApiException;
import org.myorker.canva.Configuration;
import org.myorker.canva.auth.*;
import org.myorker.canva.api.FolderApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.canva.com/rest");

        // Configure OAuth2 access token for authorization: oauthAuthCode
        OAuth oauthAuthCode = (OAuth) defaultClient.getAuthentication("oauthAuthCode");
        oauthAuthCode.setAccessToken("YOUR ACCESS TOKEN");

        FolderApi apiInstance = new FolderApi(defaultClient);
        String folderId = "FAF2lZtloor"; // String | The folder ID.
        String continuation = "RkFGMgXlsVTDbMd:MR3L0QjiaUzycIAjx0yMyuNiV0OildoiOwL0x32G4NjNu4FwtAQNxowUQNMMYN"; // String | If the success response contains a continuation token, the folder contains more items you can list. You can use this token as a query parameter and retrieve more items from the list, for example `/v1/folders/{folderId}/items?continuation={continuation}`.  To retrieve all the items in a folder, you might need to make multiple requests.
        List<FolderItemType> itemTypes = Arrays.asList(); // List<FolderItemType> | Filter the folder items to only return specified types. The available types are: `design`, `folder`, and `image`. To filter for more than one item type, provide a comma- delimited list.
        FolderItemSortBy sortBy = FolderItemSortBy.fromValue("created_ascending"); // FolderItemSortBy | Sort the list of folder items.
        try {
            ListFolderItemsResponse result = apiInstance.listFolderItems(folderId, continuation, itemTypes, sortBy);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling FolderApi#listFolderItems");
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
| **folderId** | **String**| The folder ID. | |
| **continuation** | **String**| If the success response contains a continuation token, the folder contains more items you can list. You can use this token as a query parameter and retrieve more items from the list, for example &#x60;/v1/folders/{folderId}/items?continuation&#x3D;{continuation}&#x60;.  To retrieve all the items in a folder, you might need to make multiple requests. | [optional] |
| **itemTypes** | [**List&lt;FolderItemType&gt;**](FolderItemType.md)| Filter the folder items to only return specified types. The available types are: &#x60;design&#x60;, &#x60;folder&#x60;, and &#x60;image&#x60;. To filter for more than one item type, provide a comma- delimited list. | [optional] |
| **sortBy** | [**FolderItemSortBy**](.md)| Sort the list of folder items. | [optional] [default to modified_descending] [enum: created_ascending, created_descending, modified_ascending, modified_descending, title_ascending, title_descending] |

### Return type

[**ListFolderItemsResponse**](ListFolderItemsResponse.md)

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

<a id="moveFolderItem"></a>
# **moveFolderItem**
> moveFolderItem(moveFolderItemRequest)



Moves an item to another folder. You must specify the folder ID of the destination folder, as well as the ID of the item you want to move.  NOTE: In some situations, a single item can exist in multiple folders. If you attempt to move an item that exists in multiple folders, the API returns an &#x60;item_in_multiple_folders&#x60; error. In this case, you must use the Canva UI to move the item to another folder.

### Example

```java
// Import classes:

import org.myorker.canva.ApiClient;
import org.myorker.canva.ApiException;
import org.myorker.canva.Configuration;
import org.myorker.canva.auth.*;
import org.openapitools.client.models.*;
import org.myorker.canva.api.FolderApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.canva.com/rest");

        // Configure OAuth2 access token for authorization: oauthAuthCode
        OAuth oauthAuthCode = (OAuth) defaultClient.getAuthentication("oauthAuthCode");
        oauthAuthCode.setAccessToken("YOUR ACCESS TOKEN");

        FolderApi apiInstance = new FolderApi(defaultClient);
        MoveFolderItemRequest moveFolderItemRequest = new MoveFolderItemRequest(); // MoveFolderItemRequest | 
        try {
            apiInstance.moveFolderItem(moveFolderItemRequest);
        } catch (ApiException e) {
            System.err.println("Exception when calling FolderApi#moveFolderItem");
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
| **moveFolderItemRequest** | [**MoveFolderItemRequest**](MoveFolderItemRequest.md)|  | [optional] |

### Return type

null (empty response body)

### Authorization

[oauthAuthCode](../README.md#oauthAuthCode)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **204** | OK |  -  |
| **0** | Error Response |  -  |

<a id="updateFolder"></a>
# **updateFolder**
> UpdateFolderResponse updateFolder(folderId, updateFolderRequest)



Updates a folder&#39;s details using its &#x60;folderID&#x60;. Currently, you can only update a folder&#39;s name.

### Example

```java
// Import classes:

import org.myorker.canva.ApiClient;
import org.myorker.canva.ApiException;
import org.myorker.canva.Configuration;
import org.myorker.canva.auth.*;
import org.openapitools.client.models.*;
import org.myorker.canva.api.FolderApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.canva.com/rest");

        // Configure OAuth2 access token for authorization: oauthAuthCode
        OAuth oauthAuthCode = (OAuth) defaultClient.getAuthentication("oauthAuthCode");
        oauthAuthCode.setAccessToken("YOUR ACCESS TOKEN");

        FolderApi apiInstance = new FolderApi(defaultClient);
        String folderId = "FAF2lZtloor"; // String | The folder ID.
        UpdateFolderRequest updateFolderRequest = new UpdateFolderRequest(); // UpdateFolderRequest | 
        try {
            UpdateFolderResponse result = apiInstance.updateFolder(folderId, updateFolderRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling FolderApi#updateFolder");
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
| **folderId** | **String**| The folder ID. | |
| **updateFolderRequest** | [**UpdateFolderRequest**](UpdateFolderRequest.md)|  | |

### Return type

[**UpdateFolderResponse**](UpdateFolderResponse.md)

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


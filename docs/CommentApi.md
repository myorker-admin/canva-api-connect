# CommentApi

All URIs are relative to *https://api.canva.com/rest*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**createComment**](CommentApi.md#createComment) | **POST** /v1/comments |  |
| [**createReply**](CommentApi.md#createReply) | **POST** /v1/designs/{designId}/comments/{threadId}/replies |  |
| [**createReplyDeprecated**](CommentApi.md#createReplyDeprecated) | **POST** /v1/comments/{commentId}/replies |  |
| [**createThread**](CommentApi.md#createThread) | **POST** /v1/designs/{designId}/comments |  |
| [**getReply**](CommentApi.md#getReply) | **GET** /v1/designs/{designId}/comments/{threadId}/replies/{replyId} |  |
| [**getThread**](CommentApi.md#getThread) | **GET** /v1/designs/{designId}/comments/{threadId} |  |
| [**listReplies**](CommentApi.md#listReplies) | **GET** /v1/designs/{designId}/comments/{threadId}/replies |  |


<a id="createComment"></a>
# **createComment**
> CreateCommentResponse createComment(createCommentRequest)



&lt;Warning&gt;  This API is deprecated, so you should use the [Create thread](https://www.canva.dev/docs/connect/api-reference/comments/create-thread/) API instead.  &lt;/Warning&gt;  &lt;Warning&gt;  This API is currently provided as a preview. Be aware of the following:  - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users.  &lt;/Warning&gt;  Create a new top-level comment on a design. For information on comments and how they&#39;re used in the Canva UI, see the [Canva Help Center](https://www.canva.com/help/comments/). A design can have a maximum of 1000 comments.

### Example

```java
// Import classes:

import org.myorker.canva.ApiClient;
import org.myorker.canva.ApiException;
import org.myorker.canva.Configuration;
import org.myorker.canva.auth.*;
import org.openapitools.client.models.*;
import org.myorker.canva.api.CommentApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.canva.com/rest");

        // Configure OAuth2 access token for authorization: oauthAuthCode
        OAuth oauthAuthCode = (OAuth) defaultClient.getAuthentication("oauthAuthCode");
        oauthAuthCode.setAccessToken("YOUR ACCESS TOKEN");

        CommentApi apiInstance = new CommentApi(defaultClient);
        CreateCommentRequest createCommentRequest = new CreateCommentRequest(); // CreateCommentRequest | 
        try {
            CreateCommentResponse result = apiInstance.createComment(createCommentRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling CommentApi#createComment");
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
| **createCommentRequest** | [**CreateCommentRequest**](CreateCommentRequest.md)|  | |

### Return type

[**CreateCommentResponse**](CreateCommentResponse.md)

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

<a id="createReply"></a>
# **createReply**
> CreateReplyV2Response createReply(designId, threadId, createReplyV2Request)



&lt;Warning&gt;  This API is currently provided as a preview. Be aware of the following:  - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users.  &lt;/Warning&gt;  Creates a reply to a comment or suggestion thread on a design. To reply to an existing thread, you must provide the ID of the thread which is returned when a thread is created, or from the &#x60;thread_id&#x60; value of an existing reply in the thread. Each thread can have a maximum of 100 replies created for it.  For information on comments and how they&#39;re used in the Canva UI, see the [Canva Help Center](https://www.canva.com/help/comments/).

### Example

```java
// Import classes:

import org.myorker.canva.Configuration;
import org.myorker.canva.ApiClient;
import org.myorker.canva.ApiException;
import org.myorker.canva.auth.*;
import org.openapitools.client.models.*;
import org.myorker.canva.api.CommentApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.canva.com/rest");

        // Configure OAuth2 access token for authorization: oauthAuthCode
        OAuth oauthAuthCode = (OAuth) defaultClient.getAuthentication("oauthAuthCode");
        oauthAuthCode.setAccessToken("YOUR ACCESS TOKEN");

        CommentApi apiInstance = new CommentApi(defaultClient);
        String designId = "designId_example"; // String | The design ID.
        String threadId = "KeAbiEAjZEj"; // String | The ID of the thread.
        CreateReplyV2Request createReplyV2Request = new CreateReplyV2Request(); // CreateReplyV2Request | 
        try {
            CreateReplyV2Response result = apiInstance.createReply(designId, threadId, createReplyV2Request);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling CommentApi#createReply");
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
| **threadId** | **String**| The ID of the thread. | |
| **createReplyV2Request** | [**CreateReplyV2Request**](CreateReplyV2Request.md)|  | |

### Return type

[**CreateReplyV2Response**](CreateReplyV2Response.md)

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

<a id="createReplyDeprecated"></a>
# **createReplyDeprecated**
> CreateReplyResponse createReplyDeprecated(commentId, createReplyRequest)



&lt;Warning&gt;  This API is deprecated, so you should use the [Create reply](https://www.canva.dev/docs/connect/api-reference/comments/create-reply/) API instead.  &lt;/Warning&gt;  &lt;Warning&gt;  This API is currently provided as a preview. Be aware of the following: - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users.  &lt;/Warning&gt;  Creates a reply to a comment in a design. To reply to an existing thread of comments, you can use either the &#x60;id&#x60; of the parent (original) comment, or the &#x60;thread_id&#x60; of a comment in the thread. Each comment can have a maximum of 100 replies created for it.  For information on comments and how they&#39;re used in the Canva UI, see the [Canva Help Center](https://www.canva.com/help/comments/).

### Example

```java
// Import classes:

import org.myorker.canva.ApiClient;
import org.myorker.canva.ApiException;
import org.myorker.canva.Configuration;
import org.myorker.canva.auth.*;
import org.myorker.canva.api.CommentApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.canva.com/rest");

        // Configure OAuth2 access token for authorization: oauthAuthCode
        OAuth oauthAuthCode = (OAuth) defaultClient.getAuthentication("oauthAuthCode");
        oauthAuthCode.setAccessToken("YOUR ACCESS TOKEN");

        CommentApi apiInstance = new CommentApi(defaultClient);
        String commentId = "KeAZEAjijEb"; // String | The ID of the comment.
        CreateReplyRequest createReplyRequest = new CreateReplyRequest(); // CreateReplyRequest | 
        try {
            CreateReplyResponse result = apiInstance.createReplyDeprecated(commentId, createReplyRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling CommentApi#createReplyDeprecated");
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
| **commentId** | **String**| The ID of the comment. | |
| **createReplyRequest** | [**CreateReplyRequest**](CreateReplyRequest.md)|  | |

### Return type

[**CreateReplyResponse**](CreateReplyResponse.md)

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

<a id="createThread"></a>
# **createThread**
> CreateThreadResponse createThread(designId, createThreadRequest)



&lt;Warning&gt; This API is currently provided as a preview. Be aware of the following: - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users. &lt;/Warning&gt;  Creates a new comment thread on a design. For information on comments and how they&#39;re used in the Canva UI, see the [Canva Help Center](https://www.canva.com/help/comments/).

### Example

```java
// Import classes:

import org.myorker.canva.ApiClient;
import org.myorker.canva.ApiException;
import org.myorker.canva.Configuration;
import org.myorker.canva.auth.*;
import org.openapitools.client.models.*;
import org.myorker.canva.api.CommentApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.canva.com/rest");

        // Configure OAuth2 access token for authorization: oauthAuthCode
        OAuth oauthAuthCode = (OAuth) defaultClient.getAuthentication("oauthAuthCode");
        oauthAuthCode.setAccessToken("YOUR ACCESS TOKEN");

        CommentApi apiInstance = new CommentApi(defaultClient);
        String designId = "designId_example"; // String | The design ID.
        CreateThreadRequest createThreadRequest = new CreateThreadRequest(); // CreateThreadRequest | 
        try {
            CreateThreadResponse result = apiInstance.createThread(designId, createThreadRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling CommentApi#createThread");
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
| **createThreadRequest** | [**CreateThreadRequest**](CreateThreadRequest.md)|  | |

### Return type

[**CreateThreadResponse**](CreateThreadResponse.md)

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

<a id="getReply"></a>
# **getReply**
> GetReplyResponse getReply(designId, threadId, replyId)



&lt;Warning&gt;  This API is currently provided as a preview. Be aware of the following:  - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users.  &lt;/Warning&gt;  Gets a reply to a comment or suggestion thread on a design. For information on comments and how they&#39;re used in the Canva UI, see the [Canva Help Center](https://www.canva.com/help/comments/).

### Example

```java
// Import classes:

import org.myorker.canva.ApiClient;
import org.myorker.canva.ApiException;
import org.myorker.canva.Configuration;
import org.myorker.canva.auth.*;
import org.myorker.canva.api.CommentApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.canva.com/rest");

        // Configure OAuth2 access token for authorization: oauthAuthCode
        OAuth oauthAuthCode = (OAuth) defaultClient.getAuthentication("oauthAuthCode");
        oauthAuthCode.setAccessToken("YOUR ACCESS TOKEN");

        CommentApi apiInstance = new CommentApi(defaultClient);
        String designId = "designId_example"; // String | The design ID.
        String threadId = "KeAbiEAjZEj"; // String | The ID of the thread.
        String replyId = "KeAZEAjijEb"; // String | The ID of the reply.
        try {
            GetReplyResponse result = apiInstance.getReply(designId, threadId, replyId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling CommentApi#getReply");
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
| **threadId** | **String**| The ID of the thread. | |
| **replyId** | **String**| The ID of the reply. | |

### Return type

[**GetReplyResponse**](GetReplyResponse.md)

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

<a id="getThread"></a>
# **getThread**
> GetThreadResponse getThread(designId, threadId)



&lt;Warning&gt;  This API is currently provided as a preview. Be aware of the following:  - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users.  &lt;/Warning&gt;  Gets a comment or suggestion thread on a design. To retrieve a reply to a comment thread, use the [Get reply](https://www.canva.dev/docs/connect/api-reference/comments/get-reply/) API. For information on comments and how they&#39;re used in the Canva UI, see the [Canva Help Center](https://www.canva.com/help/comments/).

### Example

```java
// Import classes:

import org.myorker.canva.ApiClient;
import org.myorker.canva.ApiException;
import org.myorker.canva.Configuration;
import org.myorker.canva.auth.*;
import org.myorker.canva.api.CommentApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.canva.com/rest");

        // Configure OAuth2 access token for authorization: oauthAuthCode
        OAuth oauthAuthCode = (OAuth) defaultClient.getAuthentication("oauthAuthCode");
        oauthAuthCode.setAccessToken("YOUR ACCESS TOKEN");

        CommentApi apiInstance = new CommentApi(defaultClient);
        String designId = "designId_example"; // String | The design ID.
        String threadId = "KeAbiEAjZEj"; // String | The ID of the thread.
        try {
            GetThreadResponse result = apiInstance.getThread(designId, threadId);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling CommentApi#getThread");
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
| **threadId** | **String**| The ID of the thread. | |

### Return type

[**GetThreadResponse**](GetThreadResponse.md)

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

<a id="listReplies"></a>
# **listReplies**
> ListRepliesResponse listReplies(designId, threadId, limit, continuation)



&lt;Warning&gt; This API is currently provided as a preview. Be aware of the following: - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users. &lt;/Warning&gt;  Retrieves a list of replies for a comment or suggestion thread on a design.  For information on comments and how they&#39;re used in the Canva UI, see the [Canva Help Center](https://www.canva.com/help/comments/).

### Example

```java
// Import classes:

import org.myorker.canva.ApiClient;
import org.myorker.canva.ApiException;
import org.myorker.canva.Configuration;
import org.myorker.canva.auth.*;
import org.openapitools.client.models.*;
import org.myorker.canva.api.CommentApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://api.canva.com/rest");

        // Configure OAuth2 access token for authorization: oauthAuthCode
        OAuth oauthAuthCode = (OAuth) defaultClient.getAuthentication("oauthAuthCode");
        oauthAuthCode.setAccessToken("YOUR ACCESS TOKEN");

        CommentApi apiInstance = new CommentApi(defaultClient);
        String designId = "designId_example"; // String | The design ID.
        String threadId = "KeAbiEAjZEj"; // String | The ID of the thread.
        Integer limit = 50; // Integer | 
        String continuation = "continuation_example"; // String | If the success response contains a continuation token, the list contains more items you can list. You can use this token as a query parameter and retrieve more items from the list, for example `?continuation={continuation}`.  To retrieve all items, you might need to make multiple requests.
        try {
            ListRepliesResponse result = apiInstance.listReplies(designId, threadId, limit, continuation);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling CommentApi#listReplies");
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
| **threadId** | **String**| The ID of the thread. | |
| **limit** | **Integer**|  | [optional] [default to 50] |
| **continuation** | **String**| If the success response contains a continuation token, the list contains more items you can list. You can use this token as a query parameter and retrieve more items from the list, for example &#x60;?continuation&#x3D;{continuation}&#x60;.  To retrieve all items, you might need to make multiple requests. | [optional] |

### Return type

[**ListRepliesResponse**](ListRepliesResponse.md)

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


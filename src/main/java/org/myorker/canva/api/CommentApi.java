

package org.myorker.canva.api;

import org.myorker.canva.ApiCallback;
import org.myorker.canva.ApiClient;
import org.myorker.canva.ApiException;
import org.myorker.canva.ApiResponse;
import org.myorker.canva.Configuration;
import org.myorker.canva.Pair;

import com.google.gson.reflect.TypeToken;


import org.myorker.canva.model.CreateCommentRequest;
import org.myorker.canva.model.CreateCommentResponse;
import org.myorker.canva.model.CreateReplyRequest;
import org.myorker.canva.model.CreateReplyResponse;
import org.myorker.canva.model.CreateReplyV2Request;
import org.myorker.canva.model.CreateReplyV2Response;
import org.myorker.canva.model.CreateThreadRequest;
import org.myorker.canva.model.CreateThreadResponse;
import org.myorker.canva.model.GetReplyResponse;
import org.myorker.canva.model.GetThreadResponse;
import org.myorker.canva.model.ListRepliesResponse;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CommentApi {
    private ApiClient localVarApiClient;
    private int localHostIndex;
    private String localCustomBaseUrl;

    public CommentApi() {
        this(Configuration.getDefaultApiClient());
    }

    public CommentApi(ApiClient apiClient) {
        this.localVarApiClient = apiClient;
    }

    public ApiClient getApiClient() {
        return localVarApiClient;
    }

    public void setApiClient(ApiClient apiClient) {
        this.localVarApiClient = apiClient;
    }

    public int getHostIndex() {
        return localHostIndex;
    }

    public void setHostIndex(int hostIndex) {
        this.localHostIndex = hostIndex;
    }

    public String getCustomBaseUrl() {
        return localCustomBaseUrl;
    }

    public void setCustomBaseUrl(String customBaseUrl) {
        this.localCustomBaseUrl = customBaseUrl;
    }

    /**
     * Build call for createComment
     * @param createCommentRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public okhttp3.Call createCommentCall(@javax.annotation.Nonnull CreateCommentRequest createCommentRequest, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = createCommentRequest;

        // create path and map variables
        String localVarPath = "/v1/comments";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "oauthAuthCode" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @Deprecated
    @SuppressWarnings("rawtypes")
    private okhttp3.Call createCommentValidateBeforeCall(@javax.annotation.Nonnull CreateCommentRequest createCommentRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'createCommentRequest' is set
        if (createCommentRequest == null) {
            throw new ApiException("Missing the required parameter 'createCommentRequest' when calling createComment(Async)");
        }

        return createCommentCall(createCommentRequest, _callback);

    }

    /**
     * 
     * &lt;Warning&gt;  This API is deprecated, so you should use the [Create thread](https://www.canva.dev/docs/connect/api-reference/comments/create-thread/) API instead.  &lt;/Warning&gt;  &lt;Warning&gt;  This API is currently provided as a preview. Be aware of the following:  - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users.  &lt;/Warning&gt;  Create a new top-level comment on a design. For information on comments and how they&#39;re used in the Canva UI, see the [Canva Help Center](https://www.canva.com/help/comments/). A design can have a maximum of 1000 comments.
     * @param createCommentRequest  (required)
     * @return CreateCommentResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public CreateCommentResponse createComment(@javax.annotation.Nonnull CreateCommentRequest createCommentRequest) throws ApiException {
        ApiResponse<CreateCommentResponse> localVarResp = createCommentWithHttpInfo(createCommentRequest);
        return localVarResp.getData();
    }

    /**
     * 
     * &lt;Warning&gt;  This API is deprecated, so you should use the [Create thread](https://www.canva.dev/docs/connect/api-reference/comments/create-thread/) API instead.  &lt;/Warning&gt;  &lt;Warning&gt;  This API is currently provided as a preview. Be aware of the following:  - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users.  &lt;/Warning&gt;  Create a new top-level comment on a design. For information on comments and how they&#39;re used in the Canva UI, see the [Canva Help Center](https://www.canva.com/help/comments/). A design can have a maximum of 1000 comments.
     * @param createCommentRequest  (required)
     * @return ApiResponse&lt;CreateCommentResponse&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public ApiResponse<CreateCommentResponse> createCommentWithHttpInfo(@javax.annotation.Nonnull CreateCommentRequest createCommentRequest) throws ApiException {
        okhttp3.Call localVarCall = createCommentValidateBeforeCall(createCommentRequest, null);
        Type localVarReturnType = new TypeToken<CreateCommentResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     * &lt;Warning&gt;  This API is deprecated, so you should use the [Create thread](https://www.canva.dev/docs/connect/api-reference/comments/create-thread/) API instead.  &lt;/Warning&gt;  &lt;Warning&gt;  This API is currently provided as a preview. Be aware of the following:  - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users.  &lt;/Warning&gt;  Create a new top-level comment on a design. For information on comments and how they&#39;re used in the Canva UI, see the [Canva Help Center](https://www.canva.com/help/comments/). A design can have a maximum of 1000 comments.
     * @param createCommentRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public okhttp3.Call createCommentAsync(@javax.annotation.Nonnull CreateCommentRequest createCommentRequest, final ApiCallback<CreateCommentResponse> _callback) throws ApiException {

        okhttp3.Call localVarCall = createCommentValidateBeforeCall(createCommentRequest, _callback);
        Type localVarReturnType = new TypeToken<CreateCommentResponse>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for createReply
     * @param designId The design ID. (required)
     * @param threadId The ID of the thread. (required)
     * @param createReplyV2Request  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call createReplyCall(@javax.annotation.Nonnull String designId, @javax.annotation.Nonnull String threadId, @javax.annotation.Nonnull CreateReplyV2Request createReplyV2Request, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = createReplyV2Request;

        // create path and map variables
        String localVarPath = "/v1/designs/{designId}/comments/{threadId}/replies"
            .replace("{" + "designId" + "}", localVarApiClient.escapeString(designId.toString()))
            .replace("{" + "threadId" + "}", localVarApiClient.escapeString(threadId.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "oauthAuthCode" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call createReplyValidateBeforeCall(@javax.annotation.Nonnull String designId, @javax.annotation.Nonnull String threadId, @javax.annotation.Nonnull CreateReplyV2Request createReplyV2Request, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'designId' is set
        if (designId == null) {
            throw new ApiException("Missing the required parameter 'designId' when calling createReply(Async)");
        }

        // verify the required parameter 'threadId' is set
        if (threadId == null) {
            throw new ApiException("Missing the required parameter 'threadId' when calling createReply(Async)");
        }

        // verify the required parameter 'createReplyV2Request' is set
        if (createReplyV2Request == null) {
            throw new ApiException("Missing the required parameter 'createReplyV2Request' when calling createReply(Async)");
        }

        return createReplyCall(designId, threadId, createReplyV2Request, _callback);

    }

    /**
     * 
     * &lt;Warning&gt;  This API is currently provided as a preview. Be aware of the following:  - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users.  &lt;/Warning&gt;  Creates a reply to a comment or suggestion thread on a design. To reply to an existing thread, you must provide the ID of the thread which is returned when a thread is created, or from the &#x60;thread_id&#x60; value of an existing reply in the thread. Each thread can have a maximum of 100 replies created for it.  For information on comments and how they&#39;re used in the Canva UI, see the [Canva Help Center](https://www.canva.com/help/comments/).
     * @param designId The design ID. (required)
     * @param threadId The ID of the thread. (required)
     * @param createReplyV2Request  (required)
     * @return CreateReplyV2Response
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public CreateReplyV2Response createReply(@javax.annotation.Nonnull String designId, @javax.annotation.Nonnull String threadId, @javax.annotation.Nonnull CreateReplyV2Request createReplyV2Request) throws ApiException {
        ApiResponse<CreateReplyV2Response> localVarResp = createReplyWithHttpInfo(designId, threadId, createReplyV2Request);
        return localVarResp.getData();
    }

    /**
     * 
     * &lt;Warning&gt;  This API is currently provided as a preview. Be aware of the following:  - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users.  &lt;/Warning&gt;  Creates a reply to a comment or suggestion thread on a design. To reply to an existing thread, you must provide the ID of the thread which is returned when a thread is created, or from the &#x60;thread_id&#x60; value of an existing reply in the thread. Each thread can have a maximum of 100 replies created for it.  For information on comments and how they&#39;re used in the Canva UI, see the [Canva Help Center](https://www.canva.com/help/comments/).
     * @param designId The design ID. (required)
     * @param threadId The ID of the thread. (required)
     * @param createReplyV2Request  (required)
     * @return ApiResponse&lt;CreateReplyV2Response&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<CreateReplyV2Response> createReplyWithHttpInfo(@javax.annotation.Nonnull String designId, @javax.annotation.Nonnull String threadId, @javax.annotation.Nonnull CreateReplyV2Request createReplyV2Request) throws ApiException {
        okhttp3.Call localVarCall = createReplyValidateBeforeCall(designId, threadId, createReplyV2Request, null);
        Type localVarReturnType = new TypeToken<CreateReplyV2Response>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     * &lt;Warning&gt;  This API is currently provided as a preview. Be aware of the following:  - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users.  &lt;/Warning&gt;  Creates a reply to a comment or suggestion thread on a design. To reply to an existing thread, you must provide the ID of the thread which is returned when a thread is created, or from the &#x60;thread_id&#x60; value of an existing reply in the thread. Each thread can have a maximum of 100 replies created for it.  For information on comments and how they&#39;re used in the Canva UI, see the [Canva Help Center](https://www.canva.com/help/comments/).
     * @param designId The design ID. (required)
     * @param threadId The ID of the thread. (required)
     * @param createReplyV2Request  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call createReplyAsync(@javax.annotation.Nonnull String designId, @javax.annotation.Nonnull String threadId, @javax.annotation.Nonnull CreateReplyV2Request createReplyV2Request, final ApiCallback<CreateReplyV2Response> _callback) throws ApiException {

        okhttp3.Call localVarCall = createReplyValidateBeforeCall(designId, threadId, createReplyV2Request, _callback);
        Type localVarReturnType = new TypeToken<CreateReplyV2Response>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for createReplyDeprecated
     * @param commentId The ID of the comment. (required)
     * @param createReplyRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public okhttp3.Call createReplyDeprecatedCall(@javax.annotation.Nonnull String commentId, @javax.annotation.Nonnull CreateReplyRequest createReplyRequest, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = createReplyRequest;

        // create path and map variables
        String localVarPath = "/v1/comments/{commentId}/replies"
            .replace("{" + "commentId" + "}", localVarApiClient.escapeString(commentId.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "oauthAuthCode" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @Deprecated
    @SuppressWarnings("rawtypes")
    private okhttp3.Call createReplyDeprecatedValidateBeforeCall(@javax.annotation.Nonnull String commentId, @javax.annotation.Nonnull CreateReplyRequest createReplyRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'commentId' is set
        if (commentId == null) {
            throw new ApiException("Missing the required parameter 'commentId' when calling createReplyDeprecated(Async)");
        }

        // verify the required parameter 'createReplyRequest' is set
        if (createReplyRequest == null) {
            throw new ApiException("Missing the required parameter 'createReplyRequest' when calling createReplyDeprecated(Async)");
        }

        return createReplyDeprecatedCall(commentId, createReplyRequest, _callback);

    }

    /**
     * 
     * &lt;Warning&gt;  This API is deprecated, so you should use the [Create reply](https://www.canva.dev/docs/connect/api-reference/comments/create-reply/) API instead.  &lt;/Warning&gt;  &lt;Warning&gt;  This API is currently provided as a preview. Be aware of the following: - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users.  &lt;/Warning&gt;  Creates a reply to a comment in a design. To reply to an existing thread of comments, you can use either the &#x60;id&#x60; of the parent (original) comment, or the &#x60;thread_id&#x60; of a comment in the thread. Each comment can have a maximum of 100 replies created for it.  For information on comments and how they&#39;re used in the Canva UI, see the [Canva Help Center](https://www.canva.com/help/comments/).
     * @param commentId The ID of the comment. (required)
     * @param createReplyRequest  (required)
     * @return CreateReplyResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public CreateReplyResponse createReplyDeprecated(@javax.annotation.Nonnull String commentId, @javax.annotation.Nonnull CreateReplyRequest createReplyRequest) throws ApiException {
        ApiResponse<CreateReplyResponse> localVarResp = createReplyDeprecatedWithHttpInfo(commentId, createReplyRequest);
        return localVarResp.getData();
    }

    /**
     * 
     * &lt;Warning&gt;  This API is deprecated, so you should use the [Create reply](https://www.canva.dev/docs/connect/api-reference/comments/create-reply/) API instead.  &lt;/Warning&gt;  &lt;Warning&gt;  This API is currently provided as a preview. Be aware of the following: - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users.  &lt;/Warning&gt;  Creates a reply to a comment in a design. To reply to an existing thread of comments, you can use either the &#x60;id&#x60; of the parent (original) comment, or the &#x60;thread_id&#x60; of a comment in the thread. Each comment can have a maximum of 100 replies created for it.  For information on comments and how they&#39;re used in the Canva UI, see the [Canva Help Center](https://www.canva.com/help/comments/).
     * @param commentId The ID of the comment. (required)
     * @param createReplyRequest  (required)
     * @return ApiResponse&lt;CreateReplyResponse&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public ApiResponse<CreateReplyResponse> createReplyDeprecatedWithHttpInfo(@javax.annotation.Nonnull String commentId, @javax.annotation.Nonnull CreateReplyRequest createReplyRequest) throws ApiException {
        okhttp3.Call localVarCall = createReplyDeprecatedValidateBeforeCall(commentId, createReplyRequest, null);
        Type localVarReturnType = new TypeToken<CreateReplyResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     * &lt;Warning&gt;  This API is deprecated, so you should use the [Create reply](https://www.canva.dev/docs/connect/api-reference/comments/create-reply/) API instead.  &lt;/Warning&gt;  &lt;Warning&gt;  This API is currently provided as a preview. Be aware of the following: - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users.  &lt;/Warning&gt;  Creates a reply to a comment in a design. To reply to an existing thread of comments, you can use either the &#x60;id&#x60; of the parent (original) comment, or the &#x60;thread_id&#x60; of a comment in the thread. Each comment can have a maximum of 100 replies created for it.  For information on comments and how they&#39;re used in the Canva UI, see the [Canva Help Center](https://www.canva.com/help/comments/).
     * @param commentId The ID of the comment. (required)
     * @param createReplyRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     * @deprecated
     */
    @Deprecated
    public okhttp3.Call createReplyDeprecatedAsync(@javax.annotation.Nonnull String commentId, @javax.annotation.Nonnull CreateReplyRequest createReplyRequest, final ApiCallback<CreateReplyResponse> _callback) throws ApiException {

        okhttp3.Call localVarCall = createReplyDeprecatedValidateBeforeCall(commentId, createReplyRequest, _callback);
        Type localVarReturnType = new TypeToken<CreateReplyResponse>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for createThread
     * @param designId The design ID. (required)
     * @param createThreadRequest  (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call createThreadCall(@javax.annotation.Nonnull String designId, @javax.annotation.Nonnull CreateThreadRequest createThreadRequest, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = createThreadRequest;

        // create path and map variables
        String localVarPath = "/v1/designs/{designId}/comments"
            .replace("{" + "designId" + "}", localVarApiClient.escapeString(designId.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "oauthAuthCode" };
        return localVarApiClient.buildCall(basePath, localVarPath, "POST", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call createThreadValidateBeforeCall(@javax.annotation.Nonnull String designId, @javax.annotation.Nonnull CreateThreadRequest createThreadRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'designId' is set
        if (designId == null) {
            throw new ApiException("Missing the required parameter 'designId' when calling createThread(Async)");
        }

        // verify the required parameter 'createThreadRequest' is set
        if (createThreadRequest == null) {
            throw new ApiException("Missing the required parameter 'createThreadRequest' when calling createThread(Async)");
        }

        return createThreadCall(designId, createThreadRequest, _callback);

    }

    /**
     * 
     * &lt;Warning&gt; This API is currently provided as a preview. Be aware of the following: - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users. &lt;/Warning&gt;  Creates a new comment thread on a design. For information on comments and how they&#39;re used in the Canva UI, see the [Canva Help Center](https://www.canva.com/help/comments/).
     * @param designId The design ID. (required)
     * @param createThreadRequest  (required)
     * @return CreateThreadResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public CreateThreadResponse createThread(@javax.annotation.Nonnull String designId, @javax.annotation.Nonnull CreateThreadRequest createThreadRequest) throws ApiException {
        ApiResponse<CreateThreadResponse> localVarResp = createThreadWithHttpInfo(designId, createThreadRequest);
        return localVarResp.getData();
    }

    /**
     * 
     * &lt;Warning&gt; This API is currently provided as a preview. Be aware of the following: - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users. &lt;/Warning&gt;  Creates a new comment thread on a design. For information on comments and how they&#39;re used in the Canva UI, see the [Canva Help Center](https://www.canva.com/help/comments/).
     * @param designId The design ID. (required)
     * @param createThreadRequest  (required)
     * @return ApiResponse&lt;CreateThreadResponse&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<CreateThreadResponse> createThreadWithHttpInfo(@javax.annotation.Nonnull String designId, @javax.annotation.Nonnull CreateThreadRequest createThreadRequest) throws ApiException {
        okhttp3.Call localVarCall = createThreadValidateBeforeCall(designId, createThreadRequest, null);
        Type localVarReturnType = new TypeToken<CreateThreadResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     * &lt;Warning&gt; This API is currently provided as a preview. Be aware of the following: - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users. &lt;/Warning&gt;  Creates a new comment thread on a design. For information on comments and how they&#39;re used in the Canva UI, see the [Canva Help Center](https://www.canva.com/help/comments/).
     * @param designId The design ID. (required)
     * @param createThreadRequest  (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call createThreadAsync(@javax.annotation.Nonnull String designId, @javax.annotation.Nonnull CreateThreadRequest createThreadRequest, final ApiCallback<CreateThreadResponse> _callback) throws ApiException {

        okhttp3.Call localVarCall = createThreadValidateBeforeCall(designId, createThreadRequest, _callback);
        Type localVarReturnType = new TypeToken<CreateThreadResponse>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for getReply
     * @param designId The design ID. (required)
     * @param threadId The ID of the thread. (required)
     * @param replyId The ID of the reply. (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call getReplyCall(@javax.annotation.Nonnull String designId, @javax.annotation.Nonnull String threadId, @javax.annotation.Nonnull String replyId, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/v1/designs/{designId}/comments/{threadId}/replies/{replyId}"
            .replace("{" + "designId" + "}", localVarApiClient.escapeString(designId.toString()))
            .replace("{" + "threadId" + "}", localVarApiClient.escapeString(threadId.toString()))
            .replace("{" + "replyId" + "}", localVarApiClient.escapeString(replyId.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "oauthAuthCode" };
        return localVarApiClient.buildCall(basePath, localVarPath, "GET", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call getReplyValidateBeforeCall(@javax.annotation.Nonnull String designId, @javax.annotation.Nonnull String threadId, @javax.annotation.Nonnull String replyId, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'designId' is set
        if (designId == null) {
            throw new ApiException("Missing the required parameter 'designId' when calling getReply(Async)");
        }

        // verify the required parameter 'threadId' is set
        if (threadId == null) {
            throw new ApiException("Missing the required parameter 'threadId' when calling getReply(Async)");
        }

        // verify the required parameter 'replyId' is set
        if (replyId == null) {
            throw new ApiException("Missing the required parameter 'replyId' when calling getReply(Async)");
        }

        return getReplyCall(designId, threadId, replyId, _callback);

    }

    /**
     * 
     * &lt;Warning&gt;  This API is currently provided as a preview. Be aware of the following:  - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users.  &lt;/Warning&gt;  Gets a reply to a comment or suggestion thread on a design. For information on comments and how they&#39;re used in the Canva UI, see the [Canva Help Center](https://www.canva.com/help/comments/).
     * @param designId The design ID. (required)
     * @param threadId The ID of the thread. (required)
     * @param replyId The ID of the reply. (required)
     * @return GetReplyResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public GetReplyResponse getReply(@javax.annotation.Nonnull String designId, @javax.annotation.Nonnull String threadId, @javax.annotation.Nonnull String replyId) throws ApiException {
        ApiResponse<GetReplyResponse> localVarResp = getReplyWithHttpInfo(designId, threadId, replyId);
        return localVarResp.getData();
    }

    /**
     * 
     * &lt;Warning&gt;  This API is currently provided as a preview. Be aware of the following:  - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users.  &lt;/Warning&gt;  Gets a reply to a comment or suggestion thread on a design. For information on comments and how they&#39;re used in the Canva UI, see the [Canva Help Center](https://www.canva.com/help/comments/).
     * @param designId The design ID. (required)
     * @param threadId The ID of the thread. (required)
     * @param replyId The ID of the reply. (required)
     * @return ApiResponse&lt;GetReplyResponse&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<GetReplyResponse> getReplyWithHttpInfo(@javax.annotation.Nonnull String designId, @javax.annotation.Nonnull String threadId, @javax.annotation.Nonnull String replyId) throws ApiException {
        okhttp3.Call localVarCall = getReplyValidateBeforeCall(designId, threadId, replyId, null);
        Type localVarReturnType = new TypeToken<GetReplyResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     * &lt;Warning&gt;  This API is currently provided as a preview. Be aware of the following:  - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users.  &lt;/Warning&gt;  Gets a reply to a comment or suggestion thread on a design. For information on comments and how they&#39;re used in the Canva UI, see the [Canva Help Center](https://www.canva.com/help/comments/).
     * @param designId The design ID. (required)
     * @param threadId The ID of the thread. (required)
     * @param replyId The ID of the reply. (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call getReplyAsync(@javax.annotation.Nonnull String designId, @javax.annotation.Nonnull String threadId, @javax.annotation.Nonnull String replyId, final ApiCallback<GetReplyResponse> _callback) throws ApiException {

        okhttp3.Call localVarCall = getReplyValidateBeforeCall(designId, threadId, replyId, _callback);
        Type localVarReturnType = new TypeToken<GetReplyResponse>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for getThread
     * @param designId The design ID. (required)
     * @param threadId The ID of the thread. (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call getThreadCall(@javax.annotation.Nonnull String designId, @javax.annotation.Nonnull String threadId, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/v1/designs/{designId}/comments/{threadId}"
            .replace("{" + "designId" + "}", localVarApiClient.escapeString(designId.toString()))
            .replace("{" + "threadId" + "}", localVarApiClient.escapeString(threadId.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "oauthAuthCode" };
        return localVarApiClient.buildCall(basePath, localVarPath, "GET", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call getThreadValidateBeforeCall(@javax.annotation.Nonnull String designId, @javax.annotation.Nonnull String threadId, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'designId' is set
        if (designId == null) {
            throw new ApiException("Missing the required parameter 'designId' when calling getThread(Async)");
        }

        // verify the required parameter 'threadId' is set
        if (threadId == null) {
            throw new ApiException("Missing the required parameter 'threadId' when calling getThread(Async)");
        }

        return getThreadCall(designId, threadId, _callback);

    }

    /**
     * 
     * &lt;Warning&gt;  This API is currently provided as a preview. Be aware of the following:  - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users.  &lt;/Warning&gt;  Gets a comment or suggestion thread on a design. To retrieve a reply to a comment thread, use the [Get reply](https://www.canva.dev/docs/connect/api-reference/comments/get-reply/) API. For information on comments and how they&#39;re used in the Canva UI, see the [Canva Help Center](https://www.canva.com/help/comments/).
     * @param designId The design ID. (required)
     * @param threadId The ID of the thread. (required)
     * @return GetThreadResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public GetThreadResponse getThread(@javax.annotation.Nonnull String designId, @javax.annotation.Nonnull String threadId) throws ApiException {
        ApiResponse<GetThreadResponse> localVarResp = getThreadWithHttpInfo(designId, threadId);
        return localVarResp.getData();
    }

    /**
     * 
     * &lt;Warning&gt;  This API is currently provided as a preview. Be aware of the following:  - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users.  &lt;/Warning&gt;  Gets a comment or suggestion thread on a design. To retrieve a reply to a comment thread, use the [Get reply](https://www.canva.dev/docs/connect/api-reference/comments/get-reply/) API. For information on comments and how they&#39;re used in the Canva UI, see the [Canva Help Center](https://www.canva.com/help/comments/).
     * @param designId The design ID. (required)
     * @param threadId The ID of the thread. (required)
     * @return ApiResponse&lt;GetThreadResponse&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<GetThreadResponse> getThreadWithHttpInfo(@javax.annotation.Nonnull String designId, @javax.annotation.Nonnull String threadId) throws ApiException {
        okhttp3.Call localVarCall = getThreadValidateBeforeCall(designId, threadId, null);
        Type localVarReturnType = new TypeToken<GetThreadResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     * &lt;Warning&gt;  This API is currently provided as a preview. Be aware of the following:  - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users.  &lt;/Warning&gt;  Gets a comment or suggestion thread on a design. To retrieve a reply to a comment thread, use the [Get reply](https://www.canva.dev/docs/connect/api-reference/comments/get-reply/) API. For information on comments and how they&#39;re used in the Canva UI, see the [Canva Help Center](https://www.canva.com/help/comments/).
     * @param designId The design ID. (required)
     * @param threadId The ID of the thread. (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call getThreadAsync(@javax.annotation.Nonnull String designId, @javax.annotation.Nonnull String threadId, final ApiCallback<GetThreadResponse> _callback) throws ApiException {

        okhttp3.Call localVarCall = getThreadValidateBeforeCall(designId, threadId, _callback);
        Type localVarReturnType = new TypeToken<GetThreadResponse>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for listReplies
     * @param designId The design ID. (required)
     * @param threadId The ID of the thread. (required)
     * @param limit  (optional, default to 50)
     * @param continuation If the success response contains a continuation token, the list contains more items you can list. You can use this token as a query parameter and retrieve more items from the list, for example &#x60;?continuation&#x3D;{continuation}&#x60;.  To retrieve all items, you might need to make multiple requests. (optional)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call listRepliesCall(@javax.annotation.Nonnull String designId, @javax.annotation.Nonnull String threadId, @javax.annotation.Nullable Integer limit, @javax.annotation.Nullable String continuation, final ApiCallback _callback) throws ApiException {
        String basePath = null;
        // Operation Servers
        String[] localBasePaths = new String[] {  };

        // Determine Base Path to Use
        if (localCustomBaseUrl != null){
            basePath = localCustomBaseUrl;
        } else if ( localBasePaths.length > 0 ) {
            basePath = localBasePaths[localHostIndex];
        } else {
            basePath = null;
        }

        Object localVarPostBody = null;

        // create path and map variables
        String localVarPath = "/v1/designs/{designId}/comments/{threadId}/replies"
            .replace("{" + "designId" + "}", localVarApiClient.escapeString(designId.toString()))
            .replace("{" + "threadId" + "}", localVarApiClient.escapeString(threadId.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        if (limit != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("limit", limit));
        }

        if (continuation != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("continuation", continuation));
        }

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "oauthAuthCode" };
        return localVarApiClient.buildCall(basePath, localVarPath, "GET", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call listRepliesValidateBeforeCall(@javax.annotation.Nonnull String designId, @javax.annotation.Nonnull String threadId, @javax.annotation.Nullable Integer limit, @javax.annotation.Nullable String continuation, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'designId' is set
        if (designId == null) {
            throw new ApiException("Missing the required parameter 'designId' when calling listReplies(Async)");
        }

        // verify the required parameter 'threadId' is set
        if (threadId == null) {
            throw new ApiException("Missing the required parameter 'threadId' when calling listReplies(Async)");
        }

        return listRepliesCall(designId, threadId, limit, continuation, _callback);

    }

    /**
     * 
     * &lt;Warning&gt; This API is currently provided as a preview. Be aware of the following: - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users. &lt;/Warning&gt;  Retrieves a list of replies for a comment or suggestion thread on a design.  For information on comments and how they&#39;re used in the Canva UI, see the [Canva Help Center](https://www.canva.com/help/comments/).
     * @param designId The design ID. (required)
     * @param threadId The ID of the thread. (required)
     * @param limit  (optional, default to 50)
     * @param continuation If the success response contains a continuation token, the list contains more items you can list. You can use this token as a query parameter and retrieve more items from the list, for example &#x60;?continuation&#x3D;{continuation}&#x60;.  To retrieve all items, you might need to make multiple requests. (optional)
     * @return ListRepliesResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public ListRepliesResponse listReplies(@javax.annotation.Nonnull String designId, @javax.annotation.Nonnull String threadId, @javax.annotation.Nullable Integer limit, @javax.annotation.Nullable String continuation) throws ApiException {
        ApiResponse<ListRepliesResponse> localVarResp = listRepliesWithHttpInfo(designId, threadId, limit, continuation);
        return localVarResp.getData();
    }

    /**
     * 
     * &lt;Warning&gt; This API is currently provided as a preview. Be aware of the following: - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users. &lt;/Warning&gt;  Retrieves a list of replies for a comment or suggestion thread on a design.  For information on comments and how they&#39;re used in the Canva UI, see the [Canva Help Center](https://www.canva.com/help/comments/).
     * @param designId The design ID. (required)
     * @param threadId The ID of the thread. (required)
     * @param limit  (optional, default to 50)
     * @param continuation If the success response contains a continuation token, the list contains more items you can list. You can use this token as a query parameter and retrieve more items from the list, for example &#x60;?continuation&#x3D;{continuation}&#x60;.  To retrieve all items, you might need to make multiple requests. (optional)
     * @return ApiResponse&lt;ListRepliesResponse&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<ListRepliesResponse> listRepliesWithHttpInfo(@javax.annotation.Nonnull String designId, @javax.annotation.Nonnull String threadId, @javax.annotation.Nullable Integer limit, @javax.annotation.Nullable String continuation) throws ApiException {
        okhttp3.Call localVarCall = listRepliesValidateBeforeCall(designId, threadId, limit, continuation, null);
        Type localVarReturnType = new TypeToken<ListRepliesResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     * &lt;Warning&gt; This API is currently provided as a preview. Be aware of the following: - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users. &lt;/Warning&gt;  Retrieves a list of replies for a comment or suggestion thread on a design.  For information on comments and how they&#39;re used in the Canva UI, see the [Canva Help Center](https://www.canva.com/help/comments/).
     * @param designId The design ID. (required)
     * @param threadId The ID of the thread. (required)
     * @param limit  (optional, default to 50)
     * @param continuation If the success response contains a continuation token, the list contains more items you can list. You can use this token as a query parameter and retrieve more items from the list, for example &#x60;?continuation&#x3D;{continuation}&#x60;.  To retrieve all items, you might need to make multiple requests. (optional)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call listRepliesAsync(@javax.annotation.Nonnull String designId, @javax.annotation.Nonnull String threadId, @javax.annotation.Nullable Integer limit, @javax.annotation.Nullable String continuation, final ApiCallback<ListRepliesResponse> _callback) throws ApiException {

        okhttp3.Call localVarCall = listRepliesValidateBeforeCall(designId, threadId, limit, continuation, _callback);
        Type localVarReturnType = new TypeToken<ListRepliesResponse>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
}

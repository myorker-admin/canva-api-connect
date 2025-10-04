

package org.myorker.canva.api;

import org.myorker.canva.ApiCallback;
import org.myorker.canva.ApiClient;
import org.myorker.canva.ApiException;
import org.myorker.canva.ApiResponse;
import org.myorker.canva.Configuration;
import org.myorker.canva.Pair;

import com.google.gson.reflect.TypeToken;


import org.myorker.canva.model.CreateFolderRequest;
import org.myorker.canva.model.CreateFolderResponse;
import org.myorker.canva.model.FolderItemSortBy;
import org.myorker.canva.model.FolderItemType;
import org.myorker.canva.model.GetFolderResponse;
import org.myorker.canva.model.ListFolderItemsResponse;
import org.myorker.canva.model.MoveFolderItemRequest;
import org.myorker.canva.model.UpdateFolderRequest;
import org.myorker.canva.model.UpdateFolderResponse;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FolderApi {
    private ApiClient localVarApiClient;
    private int localHostIndex;
    private String localCustomBaseUrl;

    public FolderApi() {
        this(Configuration.getDefaultApiClient());
    }

    public FolderApi(ApiClient apiClient) {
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
     * Build call for createFolder
     * @param createFolderRequest  (required)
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
    public okhttp3.Call createFolderCall(@javax.annotation.Nonnull CreateFolderRequest createFolderRequest, final ApiCallback _callback) throws ApiException {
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

        Object localVarPostBody = createFolderRequest;

        // create path and map variables
        String localVarPath = "/v1/folders";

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
    private okhttp3.Call createFolderValidateBeforeCall(@javax.annotation.Nonnull CreateFolderRequest createFolderRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'createFolderRequest' is set
        if (createFolderRequest == null) {
            throw new ApiException("Missing the required parameter 'createFolderRequest' when calling createFolder(Async)");
        }

        return createFolderCall(createFolderRequest, _callback);

    }

    /**
     * 
     * Creates a folder in one of the following locations:  - The top level of a Canva user&#39;s [projects](https://www.canva.com/help/find-designs-and-folders/) (using the ID &#x60;root&#x60;), - The user&#39;s Uploads folder (using the ID &#x60;uploads&#x60;), - Another folder (using the parent folder&#39;s ID).  When a folder is successfully created, the endpoint returns its folder ID, along with other information.
     * @param createFolderRequest  (required)
     * @return CreateFolderResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public CreateFolderResponse createFolder(@javax.annotation.Nonnull CreateFolderRequest createFolderRequest) throws ApiException {
        ApiResponse<CreateFolderResponse> localVarResp = createFolderWithHttpInfo(createFolderRequest);
        return localVarResp.getData();
    }

    /**
     * 
     * Creates a folder in one of the following locations:  - The top level of a Canva user&#39;s [projects](https://www.canva.com/help/find-designs-and-folders/) (using the ID &#x60;root&#x60;), - The user&#39;s Uploads folder (using the ID &#x60;uploads&#x60;), - Another folder (using the parent folder&#39;s ID).  When a folder is successfully created, the endpoint returns its folder ID, along with other information.
     * @param createFolderRequest  (required)
     * @return ApiResponse&lt;CreateFolderResponse&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<CreateFolderResponse> createFolderWithHttpInfo(@javax.annotation.Nonnull CreateFolderRequest createFolderRequest) throws ApiException {
        okhttp3.Call localVarCall = createFolderValidateBeforeCall(createFolderRequest, null);
        Type localVarReturnType = new TypeToken<CreateFolderResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     * Creates a folder in one of the following locations:  - The top level of a Canva user&#39;s [projects](https://www.canva.com/help/find-designs-and-folders/) (using the ID &#x60;root&#x60;), - The user&#39;s Uploads folder (using the ID &#x60;uploads&#x60;), - Another folder (using the parent folder&#39;s ID).  When a folder is successfully created, the endpoint returns its folder ID, along with other information.
     * @param createFolderRequest  (required)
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
    public okhttp3.Call createFolderAsync(@javax.annotation.Nonnull CreateFolderRequest createFolderRequest, final ApiCallback<CreateFolderResponse> _callback) throws ApiException {

        okhttp3.Call localVarCall = createFolderValidateBeforeCall(createFolderRequest, _callback);
        Type localVarReturnType = new TypeToken<CreateFolderResponse>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for deleteFolder
     * @param folderId The folder ID. (required)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 204 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call deleteFolderCall(@javax.annotation.Nonnull String folderId, final ApiCallback _callback) throws ApiException {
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
        String localVarPath = "/v1/folders/{folderId}"
            .replace("{" + "folderId" + "}", localVarApiClient.escapeString(folderId.toString()));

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
        return localVarApiClient.buildCall(basePath, localVarPath, "DELETE", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call deleteFolderValidateBeforeCall(@javax.annotation.Nonnull String folderId, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'folderId' is set
        if (folderId == null) {
            throw new ApiException("Missing the required parameter 'folderId' when calling deleteFolder(Async)");
        }

        return deleteFolderCall(folderId, _callback);

    }

    /**
     * 
     * Deletes a folder with the specified &#x60;folderID&#x60;. Deleting a folder moves the user&#39;s content in the folder to the [Trash](https://www.canva.com/help/deleted-designs/) and content owned by other users is moved to the top level of the owner&#39;s [projects](https://www.canva.com/help/find-designs-and-folders/).
     * @param folderId The folder ID. (required)
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 204 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public void deleteFolder(@javax.annotation.Nonnull String folderId) throws ApiException {
        deleteFolderWithHttpInfo(folderId);
    }

    /**
     * 
     * Deletes a folder with the specified &#x60;folderID&#x60;. Deleting a folder moves the user&#39;s content in the folder to the [Trash](https://www.canva.com/help/deleted-designs/) and content owned by other users is moved to the top level of the owner&#39;s [projects](https://www.canva.com/help/find-designs-and-folders/).
     * @param folderId The folder ID. (required)
     * @return ApiResponse&lt;Void&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 204 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<Void> deleteFolderWithHttpInfo(@javax.annotation.Nonnull String folderId) throws ApiException {
        okhttp3.Call localVarCall = deleteFolderValidateBeforeCall(folderId, null);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     *  (asynchronously)
     * Deletes a folder with the specified &#x60;folderID&#x60;. Deleting a folder moves the user&#39;s content in the folder to the [Trash](https://www.canva.com/help/deleted-designs/) and content owned by other users is moved to the top level of the owner&#39;s [projects](https://www.canva.com/help/find-designs-and-folders/).
     * @param folderId The folder ID. (required)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 204 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call deleteFolderAsync(@javax.annotation.Nonnull String folderId, final ApiCallback<Void> _callback) throws ApiException {

        okhttp3.Call localVarCall = deleteFolderValidateBeforeCall(folderId, _callback);
        localVarApiClient.executeAsync(localVarCall, _callback);
        return localVarCall;
    }
    /**
     * Build call for getFolder
     * @param folderId The folder ID. (required)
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
    public okhttp3.Call getFolderCall(@javax.annotation.Nonnull String folderId, final ApiCallback _callback) throws ApiException {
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
        String localVarPath = "/v1/folders/{folderId}"
            .replace("{" + "folderId" + "}", localVarApiClient.escapeString(folderId.toString()));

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
    private okhttp3.Call getFolderValidateBeforeCall(@javax.annotation.Nonnull String folderId, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'folderId' is set
        if (folderId == null) {
            throw new ApiException("Missing the required parameter 'folderId' when calling getFolder(Async)");
        }

        return getFolderCall(folderId, _callback);

    }

    /**
     * 
     * Gets the name and other details of a folder using a folder&#39;s &#x60;folderID&#x60;.
     * @param folderId The folder ID. (required)
     * @return GetFolderResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public GetFolderResponse getFolder(@javax.annotation.Nonnull String folderId) throws ApiException {
        ApiResponse<GetFolderResponse> localVarResp = getFolderWithHttpInfo(folderId);
        return localVarResp.getData();
    }

    /**
     * 
     * Gets the name and other details of a folder using a folder&#39;s &#x60;folderID&#x60;.
     * @param folderId The folder ID. (required)
     * @return ApiResponse&lt;GetFolderResponse&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<GetFolderResponse> getFolderWithHttpInfo(@javax.annotation.Nonnull String folderId) throws ApiException {
        okhttp3.Call localVarCall = getFolderValidateBeforeCall(folderId, null);
        Type localVarReturnType = new TypeToken<GetFolderResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     * Gets the name and other details of a folder using a folder&#39;s &#x60;folderID&#x60;.
     * @param folderId The folder ID. (required)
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
    public okhttp3.Call getFolderAsync(@javax.annotation.Nonnull String folderId, final ApiCallback<GetFolderResponse> _callback) throws ApiException {

        okhttp3.Call localVarCall = getFolderValidateBeforeCall(folderId, _callback);
        Type localVarReturnType = new TypeToken<GetFolderResponse>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for listFolderItems
     * @param folderId The folder ID. (required)
     * @param continuation If the success response contains a continuation token, the folder contains more items you can list. You can use this token as a query parameter and retrieve more items from the list, for example &#x60;/v1/folders/{folderId}/items?continuation&#x3D;{continuation}&#x60;.  To retrieve all the items in a folder, you might need to make multiple requests. (optional)
     * @param itemTypes Filter the folder items to only return specified types. The available types are: &#x60;design&#x60;, &#x60;folder&#x60;, and &#x60;image&#x60;. To filter for more than one item type, provide a comma- delimited list. (optional)
     * @param sortBy Sort the list of folder items. (optional, default to modified_descending)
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
    public okhttp3.Call listFolderItemsCall(@javax.annotation.Nonnull String folderId, @javax.annotation.Nullable String continuation, @javax.annotation.Nullable List<FolderItemType> itemTypes, @javax.annotation.Nullable FolderItemSortBy sortBy, final ApiCallback _callback) throws ApiException {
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
        String localVarPath = "/v1/folders/{folderId}/items"
            .replace("{" + "folderId" + "}", localVarApiClient.escapeString(folderId.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        if (continuation != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("continuation", continuation));
        }

        if (itemTypes != null) {
            localVarCollectionQueryParams.addAll(localVarApiClient.parameterToPairs("csv", "item_types", itemTypes));
        }

        if (sortBy != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("sort_by", sortBy));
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
    private okhttp3.Call listFolderItemsValidateBeforeCall(@javax.annotation.Nonnull String folderId, @javax.annotation.Nullable String continuation, @javax.annotation.Nullable List<FolderItemType> itemTypes, @javax.annotation.Nullable FolderItemSortBy sortBy, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'folderId' is set
        if (folderId == null) {
            throw new ApiException("Missing the required parameter 'folderId' when calling listFolderItems(Async)");
        }

        return listFolderItemsCall(folderId, continuation, itemTypes, sortBy, _callback);

    }

    /**
     * 
     * Lists the items in a folder, including each item&#39;s &#x60;type&#x60;.  Folders can contain:  - Other folders. - Designs, such as Instagram posts, Presentations, and Documents ([Canva Docs](https://www.canva.com/create/documents/)). - Image assets.  Currently, video assets are not returned in the response.
     * @param folderId The folder ID. (required)
     * @param continuation If the success response contains a continuation token, the folder contains more items you can list. You can use this token as a query parameter and retrieve more items from the list, for example &#x60;/v1/folders/{folderId}/items?continuation&#x3D;{continuation}&#x60;.  To retrieve all the items in a folder, you might need to make multiple requests. (optional)
     * @param itemTypes Filter the folder items to only return specified types. The available types are: &#x60;design&#x60;, &#x60;folder&#x60;, and &#x60;image&#x60;. To filter for more than one item type, provide a comma- delimited list. (optional)
     * @param sortBy Sort the list of folder items. (optional, default to modified_descending)
     * @return ListFolderItemsResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public ListFolderItemsResponse listFolderItems(@javax.annotation.Nonnull String folderId, @javax.annotation.Nullable String continuation, @javax.annotation.Nullable List<FolderItemType> itemTypes, @javax.annotation.Nullable FolderItemSortBy sortBy) throws ApiException {
        ApiResponse<ListFolderItemsResponse> localVarResp = listFolderItemsWithHttpInfo(folderId, continuation, itemTypes, sortBy);
        return localVarResp.getData();
    }

    /**
     * 
     * Lists the items in a folder, including each item&#39;s &#x60;type&#x60;.  Folders can contain:  - Other folders. - Designs, such as Instagram posts, Presentations, and Documents ([Canva Docs](https://www.canva.com/create/documents/)). - Image assets.  Currently, video assets are not returned in the response.
     * @param folderId The folder ID. (required)
     * @param continuation If the success response contains a continuation token, the folder contains more items you can list. You can use this token as a query parameter and retrieve more items from the list, for example &#x60;/v1/folders/{folderId}/items?continuation&#x3D;{continuation}&#x60;.  To retrieve all the items in a folder, you might need to make multiple requests. (optional)
     * @param itemTypes Filter the folder items to only return specified types. The available types are: &#x60;design&#x60;, &#x60;folder&#x60;, and &#x60;image&#x60;. To filter for more than one item type, provide a comma- delimited list. (optional)
     * @param sortBy Sort the list of folder items. (optional, default to modified_descending)
     * @return ApiResponse&lt;ListFolderItemsResponse&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<ListFolderItemsResponse> listFolderItemsWithHttpInfo(@javax.annotation.Nonnull String folderId, @javax.annotation.Nullable String continuation, @javax.annotation.Nullable List<FolderItemType> itemTypes, @javax.annotation.Nullable FolderItemSortBy sortBy) throws ApiException {
        okhttp3.Call localVarCall = listFolderItemsValidateBeforeCall(folderId, continuation, itemTypes, sortBy, null);
        Type localVarReturnType = new TypeToken<ListFolderItemsResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     * Lists the items in a folder, including each item&#39;s &#x60;type&#x60;.  Folders can contain:  - Other folders. - Designs, such as Instagram posts, Presentations, and Documents ([Canva Docs](https://www.canva.com/create/documents/)). - Image assets.  Currently, video assets are not returned in the response.
     * @param folderId The folder ID. (required)
     * @param continuation If the success response contains a continuation token, the folder contains more items you can list. You can use this token as a query parameter and retrieve more items from the list, for example &#x60;/v1/folders/{folderId}/items?continuation&#x3D;{continuation}&#x60;.  To retrieve all the items in a folder, you might need to make multiple requests. (optional)
     * @param itemTypes Filter the folder items to only return specified types. The available types are: &#x60;design&#x60;, &#x60;folder&#x60;, and &#x60;image&#x60;. To filter for more than one item type, provide a comma- delimited list. (optional)
     * @param sortBy Sort the list of folder items. (optional, default to modified_descending)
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
    public okhttp3.Call listFolderItemsAsync(@javax.annotation.Nonnull String folderId, @javax.annotation.Nullable String continuation, @javax.annotation.Nullable List<FolderItemType> itemTypes, @javax.annotation.Nullable FolderItemSortBy sortBy, final ApiCallback<ListFolderItemsResponse> _callback) throws ApiException {

        okhttp3.Call localVarCall = listFolderItemsValidateBeforeCall(folderId, continuation, itemTypes, sortBy, _callback);
        Type localVarReturnType = new TypeToken<ListFolderItemsResponse>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for moveFolderItem
     * @param moveFolderItemRequest  (optional)
     * @param _callback Callback for upload/download progress
     * @return Call to execute
     * @throws ApiException If fail to serialize the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 204 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call moveFolderItemCall(@javax.annotation.Nullable MoveFolderItemRequest moveFolderItemRequest, final ApiCallback _callback) throws ApiException {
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

        Object localVarPostBody = moveFolderItemRequest;

        // create path and map variables
        String localVarPath = "/v1/folders/move";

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
    private okhttp3.Call moveFolderItemValidateBeforeCall(@javax.annotation.Nullable MoveFolderItemRequest moveFolderItemRequest, final ApiCallback _callback) throws ApiException {
        return moveFolderItemCall(moveFolderItemRequest, _callback);

    }

    /**
     * 
     * Moves an item to another folder. You must specify the folder ID of the destination folder, as well as the ID of the item you want to move.  NOTE: In some situations, a single item can exist in multiple folders. If you attempt to move an item that exists in multiple folders, the API returns an &#x60;item_in_multiple_folders&#x60; error. In this case, you must use the Canva UI to move the item to another folder.
     * @param moveFolderItemRequest  (optional)
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 204 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public void moveFolderItem(@javax.annotation.Nullable MoveFolderItemRequest moveFolderItemRequest) throws ApiException {
        moveFolderItemWithHttpInfo(moveFolderItemRequest);
    }

    /**
     * 
     * Moves an item to another folder. You must specify the folder ID of the destination folder, as well as the ID of the item you want to move.  NOTE: In some situations, a single item can exist in multiple folders. If you attempt to move an item that exists in multiple folders, the API returns an &#x60;item_in_multiple_folders&#x60; error. In this case, you must use the Canva UI to move the item to another folder.
     * @param moveFolderItemRequest  (optional)
     * @return ApiResponse&lt;Void&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 204 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<Void> moveFolderItemWithHttpInfo(@javax.annotation.Nullable MoveFolderItemRequest moveFolderItemRequest) throws ApiException {
        okhttp3.Call localVarCall = moveFolderItemValidateBeforeCall(moveFolderItemRequest, null);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     *  (asynchronously)
     * Moves an item to another folder. You must specify the folder ID of the destination folder, as well as the ID of the item you want to move.  NOTE: In some situations, a single item can exist in multiple folders. If you attempt to move an item that exists in multiple folders, the API returns an &#x60;item_in_multiple_folders&#x60; error. In this case, you must use the Canva UI to move the item to another folder.
     * @param moveFolderItemRequest  (optional)
     * @param _callback The callback to be executed when the API call finishes
     * @return The request call
     * @throws ApiException If fail to process the API call, e.g. serializing the request body object
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 204 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public okhttp3.Call moveFolderItemAsync(@javax.annotation.Nullable MoveFolderItemRequest moveFolderItemRequest, final ApiCallback<Void> _callback) throws ApiException {

        okhttp3.Call localVarCall = moveFolderItemValidateBeforeCall(moveFolderItemRequest, _callback);
        localVarApiClient.executeAsync(localVarCall, _callback);
        return localVarCall;
    }
    /**
     * Build call for updateFolder
     * @param folderId The folder ID. (required)
     * @param updateFolderRequest  (required)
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
    public okhttp3.Call updateFolderCall(@javax.annotation.Nonnull String folderId, @javax.annotation.Nonnull UpdateFolderRequest updateFolderRequest, final ApiCallback _callback) throws ApiException {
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

        Object localVarPostBody = updateFolderRequest;

        // create path and map variables
        String localVarPath = "/v1/folders/{folderId}"
            .replace("{" + "folderId" + "}", localVarApiClient.escapeString(folderId.toString()));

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
        return localVarApiClient.buildCall(basePath, localVarPath, "PATCH", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call updateFolderValidateBeforeCall(@javax.annotation.Nonnull String folderId, @javax.annotation.Nonnull UpdateFolderRequest updateFolderRequest, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'folderId' is set
        if (folderId == null) {
            throw new ApiException("Missing the required parameter 'folderId' when calling updateFolder(Async)");
        }

        // verify the required parameter 'updateFolderRequest' is set
        if (updateFolderRequest == null) {
            throw new ApiException("Missing the required parameter 'updateFolderRequest' when calling updateFolder(Async)");
        }

        return updateFolderCall(folderId, updateFolderRequest, _callback);

    }

    /**
     * 
     * Updates a folder&#39;s details using its &#x60;folderID&#x60;. Currently, you can only update a folder&#39;s name.
     * @param folderId The folder ID. (required)
     * @param updateFolderRequest  (required)
     * @return UpdateFolderResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public UpdateFolderResponse updateFolder(@javax.annotation.Nonnull String folderId, @javax.annotation.Nonnull UpdateFolderRequest updateFolderRequest) throws ApiException {
        ApiResponse<UpdateFolderResponse> localVarResp = updateFolderWithHttpInfo(folderId, updateFolderRequest);
        return localVarResp.getData();
    }

    /**
     * 
     * Updates a folder&#39;s details using its &#x60;folderID&#x60;. Currently, you can only update a folder&#39;s name.
     * @param folderId The folder ID. (required)
     * @param updateFolderRequest  (required)
     * @return ApiResponse&lt;UpdateFolderResponse&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<UpdateFolderResponse> updateFolderWithHttpInfo(@javax.annotation.Nonnull String folderId, @javax.annotation.Nonnull UpdateFolderRequest updateFolderRequest) throws ApiException {
        okhttp3.Call localVarCall = updateFolderValidateBeforeCall(folderId, updateFolderRequest, null);
        Type localVarReturnType = new TypeToken<UpdateFolderResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     * Updates a folder&#39;s details using its &#x60;folderID&#x60;. Currently, you can only update a folder&#39;s name.
     * @param folderId The folder ID. (required)
     * @param updateFolderRequest  (required)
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
    public okhttp3.Call updateFolderAsync(@javax.annotation.Nonnull String folderId, @javax.annotation.Nonnull UpdateFolderRequest updateFolderRequest, final ApiCallback<UpdateFolderResponse> _callback) throws ApiException {

        okhttp3.Call localVarCall = updateFolderValidateBeforeCall(folderId, updateFolderRequest, _callback);
        Type localVarReturnType = new TypeToken<UpdateFolderResponse>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
}

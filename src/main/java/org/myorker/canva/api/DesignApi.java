

package org.myorker.canva.api;

import org.myorker.canva.ApiCallback;
import org.myorker.canva.ApiClient;
import org.myorker.canva.ApiException;
import org.myorker.canva.ApiResponse;
import org.myorker.canva.Configuration;
import org.myorker.canva.Pair;

import com.google.gson.reflect.TypeToken;


import org.myorker.canva.model.CreateDesignRequest;
import org.myorker.canva.model.CreateDesignResponse;
import org.myorker.canva.model.GetDesignExportFormatsResponse;
import org.myorker.canva.model.GetDesignPagesResponse;
import org.myorker.canva.model.GetDesignResponse;
import org.myorker.canva.model.GetListDesignResponse;
import org.myorker.canva.model.OwnershipType;
import org.myorker.canva.model.SortByType;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DesignApi {
    private ApiClient localVarApiClient;
    private int localHostIndex;
    private String localCustomBaseUrl;

    public DesignApi() {
        this(Configuration.getDefaultApiClient());
    }

    public DesignApi(ApiClient apiClient) {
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
     * Build call for createDesign
     * @param createDesignRequest  (optional)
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
    public okhttp3.Call createDesignCall(@javax.annotation.Nullable CreateDesignRequest createDesignRequest, final ApiCallback _callback) throws ApiException {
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

        Object localVarPostBody = createDesignRequest;

        // create path and map variables
        String localVarPath = "/v1/designs";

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
    private okhttp3.Call createDesignValidateBeforeCall(@javax.annotation.Nullable CreateDesignRequest createDesignRequest, final ApiCallback _callback) throws ApiException {
        return createDesignCall(createDesignRequest, _callback);

    }

    /**
     * 
     * Creates a new Canva design. To create a new design, you can either:  - Use a preset design type. - Set height and width dimensions for a custom design.  Additionally, you can also provide the &#x60;asset_id&#x60; of an asset in the user&#39;s [projects](https://www.canva.com/help/find-designs-and-folders/) to add to the new design. Currently, this only supports image assets. To list the assets in a folder in the user&#39;s projects, use the [List folder items API](https://www.canva.dev/docs/connect/api-reference/folders/list-folder-items/).  NOTE: Blank designs created with this API are automatically deleted if they&#39;re not edited within 7 days. These blank designs bypass the user&#39;s Canva trash and are permanently deleted.
     * @param createDesignRequest  (optional)
     * @return CreateDesignResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public CreateDesignResponse createDesign(@javax.annotation.Nullable CreateDesignRequest createDesignRequest) throws ApiException {
        ApiResponse<CreateDesignResponse> localVarResp = createDesignWithHttpInfo(createDesignRequest);
        return localVarResp.getData();
    }

    /**
     * 
     * Creates a new Canva design. To create a new design, you can either:  - Use a preset design type. - Set height and width dimensions for a custom design.  Additionally, you can also provide the &#x60;asset_id&#x60; of an asset in the user&#39;s [projects](https://www.canva.com/help/find-designs-and-folders/) to add to the new design. Currently, this only supports image assets. To list the assets in a folder in the user&#39;s projects, use the [List folder items API](https://www.canva.dev/docs/connect/api-reference/folders/list-folder-items/).  NOTE: Blank designs created with this API are automatically deleted if they&#39;re not edited within 7 days. These blank designs bypass the user&#39;s Canva trash and are permanently deleted.
     * @param createDesignRequest  (optional)
     * @return ApiResponse&lt;CreateDesignResponse&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<CreateDesignResponse> createDesignWithHttpInfo(@javax.annotation.Nullable CreateDesignRequest createDesignRequest) throws ApiException {
        okhttp3.Call localVarCall = createDesignValidateBeforeCall(createDesignRequest, null);
        Type localVarReturnType = new TypeToken<CreateDesignResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     * Creates a new Canva design. To create a new design, you can either:  - Use a preset design type. - Set height and width dimensions for a custom design.  Additionally, you can also provide the &#x60;asset_id&#x60; of an asset in the user&#39;s [projects](https://www.canva.com/help/find-designs-and-folders/) to add to the new design. Currently, this only supports image assets. To list the assets in a folder in the user&#39;s projects, use the [List folder items API](https://www.canva.dev/docs/connect/api-reference/folders/list-folder-items/).  NOTE: Blank designs created with this API are automatically deleted if they&#39;re not edited within 7 days. These blank designs bypass the user&#39;s Canva trash and are permanently deleted.
     * @param createDesignRequest  (optional)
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
    public okhttp3.Call createDesignAsync(@javax.annotation.Nullable CreateDesignRequest createDesignRequest, final ApiCallback<CreateDesignResponse> _callback) throws ApiException {

        okhttp3.Call localVarCall = createDesignValidateBeforeCall(createDesignRequest, _callback);
        Type localVarReturnType = new TypeToken<CreateDesignResponse>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for getDesign
     * @param designId The design ID. (required)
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
    public okhttp3.Call getDesignCall(@javax.annotation.Nonnull String designId, final ApiCallback _callback) throws ApiException {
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
        String localVarPath = "/v1/designs/{designId}"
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
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "oauthAuthCode" };
        return localVarApiClient.buildCall(basePath, localVarPath, "GET", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call getDesignValidateBeforeCall(@javax.annotation.Nonnull String designId, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'designId' is set
        if (designId == null) {
            throw new ApiException("Missing the required parameter 'designId' when calling getDesign(Async)");
        }

        return getDesignCall(designId, _callback);

    }

    /**
     * 
     * Gets the metadata for a design. This includes owner information, URLs for editing and viewing, and thumbnail information.
     * @param designId The design ID. (required)
     * @return GetDesignResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public GetDesignResponse getDesign(@javax.annotation.Nonnull String designId) throws ApiException {
        ApiResponse<GetDesignResponse> localVarResp = getDesignWithHttpInfo(designId);
        return localVarResp.getData();
    }

    /**
     * 
     * Gets the metadata for a design. This includes owner information, URLs for editing and viewing, and thumbnail information.
     * @param designId The design ID. (required)
     * @return ApiResponse&lt;GetDesignResponse&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<GetDesignResponse> getDesignWithHttpInfo(@javax.annotation.Nonnull String designId) throws ApiException {
        okhttp3.Call localVarCall = getDesignValidateBeforeCall(designId, null);
        Type localVarReturnType = new TypeToken<GetDesignResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     * Gets the metadata for a design. This includes owner information, URLs for editing and viewing, and thumbnail information.
     * @param designId The design ID. (required)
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
    public okhttp3.Call getDesignAsync(@javax.annotation.Nonnull String designId, final ApiCallback<GetDesignResponse> _callback) throws ApiException {

        okhttp3.Call localVarCall = getDesignValidateBeforeCall(designId, _callback);
        Type localVarReturnType = new TypeToken<GetDesignResponse>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for getDesignExportFormats
     * @param designId The design ID. (required)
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
    public okhttp3.Call getDesignExportFormatsCall(@javax.annotation.Nonnull String designId, final ApiCallback _callback) throws ApiException {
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
        String localVarPath = "/v1/designs/{designId}/export-formats"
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
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        String[] localVarAuthNames = new String[] { "oauthAuthCode" };
        return localVarApiClient.buildCall(basePath, localVarPath, "GET", localVarQueryParams, localVarCollectionQueryParams, localVarPostBody, localVarHeaderParams, localVarCookieParams, localVarFormParams, localVarAuthNames, _callback);
    }

    @SuppressWarnings("rawtypes")
    private okhttp3.Call getDesignExportFormatsValidateBeforeCall(@javax.annotation.Nonnull String designId, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'designId' is set
        if (designId == null) {
            throw new ApiException("Missing the required parameter 'designId' when calling getDesignExportFormats(Async)");
        }

        return getDesignExportFormatsCall(designId, _callback);

    }

    /**
     * 
     * &lt;Warning&gt;  This API is currently provided as a preview. Be aware of the following:  - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users.  &lt;/Warning&gt;  Lists the available file formats for [exporting a design](https://www.canva.dev/docs/connect/api-reference/exports/create-design-export-job/).
     * @param designId The design ID. (required)
     * @return GetDesignExportFormatsResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public GetDesignExportFormatsResponse getDesignExportFormats(@javax.annotation.Nonnull String designId) throws ApiException {
        ApiResponse<GetDesignExportFormatsResponse> localVarResp = getDesignExportFormatsWithHttpInfo(designId);
        return localVarResp.getData();
    }

    /**
     * 
     * &lt;Warning&gt;  This API is currently provided as a preview. Be aware of the following:  - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users.  &lt;/Warning&gt;  Lists the available file formats for [exporting a design](https://www.canva.dev/docs/connect/api-reference/exports/create-design-export-job/).
     * @param designId The design ID. (required)
     * @return ApiResponse&lt;GetDesignExportFormatsResponse&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<GetDesignExportFormatsResponse> getDesignExportFormatsWithHttpInfo(@javax.annotation.Nonnull String designId) throws ApiException {
        okhttp3.Call localVarCall = getDesignExportFormatsValidateBeforeCall(designId, null);
        Type localVarReturnType = new TypeToken<GetDesignExportFormatsResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     * &lt;Warning&gt;  This API is currently provided as a preview. Be aware of the following:  - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users.  &lt;/Warning&gt;  Lists the available file formats for [exporting a design](https://www.canva.dev/docs/connect/api-reference/exports/create-design-export-job/).
     * @param designId The design ID. (required)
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
    public okhttp3.Call getDesignExportFormatsAsync(@javax.annotation.Nonnull String designId, final ApiCallback<GetDesignExportFormatsResponse> _callback) throws ApiException {

        okhttp3.Call localVarCall = getDesignExportFormatsValidateBeforeCall(designId, _callback);
        Type localVarReturnType = new TypeToken<GetDesignExportFormatsResponse>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for getDesignPages
     * @param designId The design ID. (required)
     * @param offset The page index to start the range of pages to return.  Pages are indexed using one-based numbering, so the first page in a design has the index value &#x60;1&#x60;.  (optional, default to 1)
     * @param limit The number of pages to return, starting at the page index specified using the &#x60;offset&#x60; parameter. (optional, default to 50)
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
    public okhttp3.Call getDesignPagesCall(@javax.annotation.Nonnull String designId, @javax.annotation.Nullable Integer offset, @javax.annotation.Nullable Integer limit, final ApiCallback _callback) throws ApiException {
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
        String localVarPath = "/v1/designs/{designId}/pages"
            .replace("{" + "designId" + "}", localVarApiClient.escapeString(designId.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        if (offset != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("offset", offset));
        }

        if (limit != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("limit", limit));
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
    private okhttp3.Call getDesignPagesValidateBeforeCall(@javax.annotation.Nonnull String designId, @javax.annotation.Nullable Integer offset, @javax.annotation.Nullable Integer limit, final ApiCallback _callback) throws ApiException {
        // verify the required parameter 'designId' is set
        if (designId == null) {
            throw new ApiException("Missing the required parameter 'designId' when calling getDesignPages(Async)");
        }

        return getDesignPagesCall(designId, offset, limit, _callback);

    }

    /**
     * 
     * &lt;Warning&gt;  This API is currently provided as a preview. Be aware of the following:  - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users.  &lt;/Warning&gt;  Lists metadata for pages in a design, such as page-specific thumbnails.  For the specified design, you can provide &#x60;offset&#x60; and &#x60;limit&#x60; values to specify the range of pages to return.  NOTE: Some design types don&#39;t have pages (for example, Canva docs).
     * @param designId The design ID. (required)
     * @param offset The page index to start the range of pages to return.  Pages are indexed using one-based numbering, so the first page in a design has the index value &#x60;1&#x60;.  (optional, default to 1)
     * @param limit The number of pages to return, starting at the page index specified using the &#x60;offset&#x60; parameter. (optional, default to 50)
     * @return GetDesignPagesResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public GetDesignPagesResponse getDesignPages(@javax.annotation.Nonnull String designId, @javax.annotation.Nullable Integer offset, @javax.annotation.Nullable Integer limit) throws ApiException {
        ApiResponse<GetDesignPagesResponse> localVarResp = getDesignPagesWithHttpInfo(designId, offset, limit);
        return localVarResp.getData();
    }

    /**
     * 
     * &lt;Warning&gt;  This API is currently provided as a preview. Be aware of the following:  - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users.  &lt;/Warning&gt;  Lists metadata for pages in a design, such as page-specific thumbnails.  For the specified design, you can provide &#x60;offset&#x60; and &#x60;limit&#x60; values to specify the range of pages to return.  NOTE: Some design types don&#39;t have pages (for example, Canva docs).
     * @param designId The design ID. (required)
     * @param offset The page index to start the range of pages to return.  Pages are indexed using one-based numbering, so the first page in a design has the index value &#x60;1&#x60;.  (optional, default to 1)
     * @param limit The number of pages to return, starting at the page index specified using the &#x60;offset&#x60; parameter. (optional, default to 50)
     * @return ApiResponse&lt;GetDesignPagesResponse&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<GetDesignPagesResponse> getDesignPagesWithHttpInfo(@javax.annotation.Nonnull String designId, @javax.annotation.Nullable Integer offset, @javax.annotation.Nullable Integer limit) throws ApiException {
        okhttp3.Call localVarCall = getDesignPagesValidateBeforeCall(designId, offset, limit, null);
        Type localVarReturnType = new TypeToken<GetDesignPagesResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     * &lt;Warning&gt;  This API is currently provided as a preview. Be aware of the following:  - There might be unannounced breaking changes. - Any breaking changes to preview APIs won&#39;t produce a new [API version](https://www.canva.dev/docs/connect/versions/). - Public integrations that use preview APIs will not pass the review process, and can&#39;t be made available to all Canva users.  &lt;/Warning&gt;  Lists metadata for pages in a design, such as page-specific thumbnails.  For the specified design, you can provide &#x60;offset&#x60; and &#x60;limit&#x60; values to specify the range of pages to return.  NOTE: Some design types don&#39;t have pages (for example, Canva docs).
     * @param designId The design ID. (required)
     * @param offset The page index to start the range of pages to return.  Pages are indexed using one-based numbering, so the first page in a design has the index value &#x60;1&#x60;.  (optional, default to 1)
     * @param limit The number of pages to return, starting at the page index specified using the &#x60;offset&#x60; parameter. (optional, default to 50)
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
    public okhttp3.Call getDesignPagesAsync(@javax.annotation.Nonnull String designId, @javax.annotation.Nullable Integer offset, @javax.annotation.Nullable Integer limit, final ApiCallback<GetDesignPagesResponse> _callback) throws ApiException {

        okhttp3.Call localVarCall = getDesignPagesValidateBeforeCall(designId, offset, limit, _callback);
        Type localVarReturnType = new TypeToken<GetDesignPagesResponse>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
    /**
     * Build call for listDesigns
     * @param query Lets you search the user&#39;s designs, and designs shared with the user, using a search term or terms. (optional)
     * @param continuation If the success response contains a continuation token, the list contains more designs you can list. You can use this token as a query parameter and retrieve more designs from the list, for example &#x60;/v1/designs?continuation&#x3D;{continuation}&#x60;.  To retrieve all of a user&#39;s designs, you might need to make multiple requests. (optional)
     * @param ownership Filter the list of designs based on the user&#39;s ownership of the designs. (optional, default to any)
     * @param sortBy Sort the list of designs. (optional, default to relevance)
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
    public okhttp3.Call listDesignsCall(@javax.annotation.Nullable String query, @javax.annotation.Nullable String continuation, @javax.annotation.Nullable OwnershipType ownership, @javax.annotation.Nullable SortByType sortBy, final ApiCallback _callback) throws ApiException {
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
        String localVarPath = "/v1/designs";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        List<Pair> localVarCollectionQueryParams = new ArrayList<Pair>();
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        Map<String, String> localVarCookieParams = new HashMap<String, String>();
        Map<String, Object> localVarFormParams = new HashMap<String, Object>();

        if (query != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("query", query));
        }

        if (continuation != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("continuation", continuation));
        }

        if (ownership != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("ownership", ownership));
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
    private okhttp3.Call listDesignsValidateBeforeCall(@javax.annotation.Nullable String query, @javax.annotation.Nullable String continuation, @javax.annotation.Nullable OwnershipType ownership, @javax.annotation.Nullable SortByType sortBy, final ApiCallback _callback) throws ApiException {
        return listDesignsCall(query, continuation, ownership, sortBy, _callback);

    }

    /**
     * 
     * Lists metadata for all the designs in a Canva user&#39;s [projects](https://www.canva.com/help/find-designs-and-folders/). You can also:  - Use search terms to filter the listed designs. - Show designs either created by, or shared with the user. - Sort the results.
     * @param query Lets you search the user&#39;s designs, and designs shared with the user, using a search term or terms. (optional)
     * @param continuation If the success response contains a continuation token, the list contains more designs you can list. You can use this token as a query parameter and retrieve more designs from the list, for example &#x60;/v1/designs?continuation&#x3D;{continuation}&#x60;.  To retrieve all of a user&#39;s designs, you might need to make multiple requests. (optional)
     * @param ownership Filter the list of designs based on the user&#39;s ownership of the designs. (optional, default to any)
     * @param sortBy Sort the list of designs. (optional, default to relevance)
     * @return GetListDesignResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public GetListDesignResponse listDesigns(@javax.annotation.Nullable String query, @javax.annotation.Nullable String continuation, @javax.annotation.Nullable OwnershipType ownership, @javax.annotation.Nullable SortByType sortBy) throws ApiException {
        ApiResponse<GetListDesignResponse> localVarResp = listDesignsWithHttpInfo(query, continuation, ownership, sortBy);
        return localVarResp.getData();
    }

    /**
     * 
     * Lists metadata for all the designs in a Canva user&#39;s [projects](https://www.canva.com/help/find-designs-and-folders/). You can also:  - Use search terms to filter the listed designs. - Show designs either created by, or shared with the user. - Sort the results.
     * @param query Lets you search the user&#39;s designs, and designs shared with the user, using a search term or terms. (optional)
     * @param continuation If the success response contains a continuation token, the list contains more designs you can list. You can use this token as a query parameter and retrieve more designs from the list, for example &#x60;/v1/designs?continuation&#x3D;{continuation}&#x60;.  To retrieve all of a user&#39;s designs, you might need to make multiple requests. (optional)
     * @param ownership Filter the list of designs based on the user&#39;s ownership of the designs. (optional, default to any)
     * @param sortBy Sort the list of designs. (optional, default to relevance)
     * @return ApiResponse&lt;GetListDesignResponse&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @http.response.details
     <table border="1">
       <caption>Response Details</caption>
        <tr><td> Status Code </td><td> Description </td><td> Response Headers </td></tr>
        <tr><td> 200 </td><td> OK </td><td>  -  </td></tr>
        <tr><td> 0 </td><td> Error Response </td><td>  -  </td></tr>
     </table>
     */
    public ApiResponse<GetListDesignResponse> listDesignsWithHttpInfo(@javax.annotation.Nullable String query, @javax.annotation.Nullable String continuation, @javax.annotation.Nullable OwnershipType ownership, @javax.annotation.Nullable SortByType sortBy) throws ApiException {
        okhttp3.Call localVarCall = listDesignsValidateBeforeCall(query, continuation, ownership, sortBy, null);
        Type localVarReturnType = new TypeToken<GetListDesignResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     *  (asynchronously)
     * Lists metadata for all the designs in a Canva user&#39;s [projects](https://www.canva.com/help/find-designs-and-folders/). You can also:  - Use search terms to filter the listed designs. - Show designs either created by, or shared with the user. - Sort the results.
     * @param query Lets you search the user&#39;s designs, and designs shared with the user, using a search term or terms. (optional)
     * @param continuation If the success response contains a continuation token, the list contains more designs you can list. You can use this token as a query parameter and retrieve more designs from the list, for example &#x60;/v1/designs?continuation&#x3D;{continuation}&#x60;.  To retrieve all of a user&#39;s designs, you might need to make multiple requests. (optional)
     * @param ownership Filter the list of designs based on the user&#39;s ownership of the designs. (optional, default to any)
     * @param sortBy Sort the list of designs. (optional, default to relevance)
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
    public okhttp3.Call listDesignsAsync(@javax.annotation.Nullable String query, @javax.annotation.Nullable String continuation, @javax.annotation.Nullable OwnershipType ownership, @javax.annotation.Nullable SortByType sortBy, final ApiCallback<GetListDesignResponse> _callback) throws ApiException {

        okhttp3.Call localVarCall = listDesignsValidateBeforeCall(query, continuation, ownership, sortBy, _callback);
        Type localVarReturnType = new TypeToken<GetListDesignResponse>(){}.getType();
        localVarApiClient.executeAsync(localVarCall, localVarReturnType, _callback);
        return localVarCall;
    }
}

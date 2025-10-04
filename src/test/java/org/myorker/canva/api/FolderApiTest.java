

package org.myorker.canva.api;

import org.myorker.canva.ApiException;
import org.myorker.canva.model.CreateFolderRequest;
import org.myorker.canva.model.CreateFolderResponse;
import org.myorker.canva.model.FolderItemSortBy;
import org.myorker.canva.model.FolderItemType;
import org.myorker.canva.model.GetFolderResponse;
import org.myorker.canva.model.ListFolderItemsResponse;
import org.myorker.canva.model.MoveFolderItemRequest;
import org.myorker.canva.model.UpdateFolderRequest;
import org.myorker.canva.model.UpdateFolderResponse;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.List;

/**
 * API tests for FolderApi
 */
@Disabled
public class FolderApiTest {

    private final FolderApi api = new FolderApi();

    /**
     * Creates a folder in one of the following locations:  - The top level of a Canva user&#39;s [projects](https://www.canva.com/help/find-designs-and-folders/) (using the ID &#x60;root&#x60;), - The user&#39;s Uploads folder (using the ID &#x60;uploads&#x60;), - Another folder (using the parent folder&#39;s ID).  When a folder is successfully created, the endpoint returns its folder ID, along with other information.
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void createFolderTest() throws ApiException {
        CreateFolderRequest createFolderRequest = null;
        CreateFolderResponse response = api.createFolder(createFolderRequest);
        // TODO: test validations
    }

    /**
     * Deletes a folder with the specified &#x60;folderID&#x60;. Deleting a folder moves the user&#39;s content in the folder to the [Trash](https://www.canva.com/help/deleted-designs/) and content owned by other users is moved to the top level of the owner&#39;s [projects](https://www.canva.com/help/find-designs-and-folders/).
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void deleteFolderTest() throws ApiException {
        String folderId = null;
        api.deleteFolder(folderId);
        // TODO: test validations
    }

    /**
     * Gets the name and other details of a folder using a folder&#39;s &#x60;folderID&#x60;.
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void getFolderTest() throws ApiException {
        String folderId = null;
        GetFolderResponse response = api.getFolder(folderId);
        // TODO: test validations
    }

    /**
     * Lists the items in a folder, including each item&#39;s &#x60;type&#x60;.  Folders can contain:  - Other folders. - Designs, such as Instagram posts, Presentations, and Documents ([Canva Docs](https://www.canva.com/create/documents/)). - Image assets.  Currently, video assets are not returned in the response.
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void listFolderItemsTest() throws ApiException {
        String folderId = null;
        String continuation = null;
        List<FolderItemType> itemTypes = null;
        FolderItemSortBy sortBy = null;
        ListFolderItemsResponse response = api.listFolderItems(folderId, continuation, itemTypes, sortBy);
        // TODO: test validations
    }

    /**
     * Moves an item to another folder. You must specify the folder ID of the destination folder, as well as the ID of the item you want to move.  NOTE: In some situations, a single item can exist in multiple folders. If you attempt to move an item that exists in multiple folders, the API returns an &#x60;item_in_multiple_folders&#x60; error. In this case, you must use the Canva UI to move the item to another folder.
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void moveFolderItemTest() throws ApiException {
        MoveFolderItemRequest moveFolderItemRequest = null;
        api.moveFolderItem(moveFolderItemRequest);
        // TODO: test validations
    }

    /**
     * Updates a folder&#39;s details using its &#x60;folderID&#x60;. Currently, you can only update a folder&#39;s name.
     *
     * @throws ApiException if the Api call fails
     */
    @Test
    public void updateFolderTest() throws ApiException {
        String folderId = null;
        UpdateFolderRequest updateFolderRequest = null;
        UpdateFolderResponse response = api.updateFolder(folderId, updateFolderRequest);
        // TODO: test validations
    }

}

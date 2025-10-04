

# Asset

The asset object, which contains metadata about the asset.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**type** | **AssetType** |  |  |
|**id** | **String** | The ID of the asset. |  |
|**name** | **String** | The name of the asset. |  |
|**tags** | **List&lt;String&gt;** | The user-facing tags attached to the asset. Users can add these tags to their uploaded assets, and they can search their uploaded assets in the Canva UI by searching for these tags. For information on how users use tags, see the [Canva Help Center page on asset tags](https://www.canva.com/help/add-edit-tags/). |  |
|**importStatus** | [**ImportStatus**](ImportStatus.md) |  |  [optional] |
|**createdAt** | **Long** | When the asset was added to Canva, as a Unix timestamp (in seconds since the Unix Epoch). |  |
|**updatedAt** | **Long** | When the asset was last updated in Canva, as a Unix timestamp (in seconds since the Unix Epoch). |  |
|**owner** | [**TeamUserSummary**](TeamUserSummary.md) |  |  |
|**thumbnail** | [**Thumbnail**](Thumbnail.md) |  |  [optional] |






# CreateDesignRequest

Body parameters for creating a new design. At least one of `design_type` or `asset_id` must be defined to create a new design.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**designType** | [**DesignTypeInput**](DesignTypeInput.md) |  |  [optional] |
|**assetId** | **String** | The ID of an asset to insert into the created design. Currently, this only supports image assets. |  [optional] |
|**title** | **String** | The name of the design. |  [optional] |




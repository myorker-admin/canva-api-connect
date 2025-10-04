

# ListRepliesResponse

Successful response from a `listReplies` request.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**continuation** | **String** | If the success response contains a continuation token, the list contains more items you can list. You can use this token as a query parameter and retrieve more items from the list, for example &#x60;?continuation&#x3D;{continuation}&#x60;.  To retrieve all items, you might need to make multiple requests. |  [optional] |
|**items** | [**List&lt;Reply&gt;**](Reply.md) |  |  |




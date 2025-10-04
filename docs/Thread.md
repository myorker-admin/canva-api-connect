

# Thread

A discussion thread on a design.  The `type` of the thread can be found in the `thread_type` object, along with additional type-specific properties. The `author` of the thread might be missing if that user account no longer exists.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | The ID of the thread.  You can use this ID to create replies to the thread using the [Create reply API](https://www.canva.dev/docs/connect/api-reference/comments/create-reply/). |  |
|**designId** | **String** | The ID of the design that the discussion thread is on. |  |
|**threadType** | [**ThreadType**](ThreadType.md) |  |  |
|**author** | [**User**](User.md) |  |  [optional] |
|**createdAt** | **Long** | When the thread was created, as a Unix timestamp (in seconds since the Unix Epoch). |  |
|**updatedAt** | **Long** | When the thread was last updated, as a Unix timestamp (in seconds since the Unix Epoch). |  |




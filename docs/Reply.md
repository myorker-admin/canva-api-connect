

# Reply

A reply to a thread.  The `author` of the reply might be missing if that user account no longer exists.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | The ID of the reply. |  |
|**designId** | **String** | The ID of the design that the thread for this reply is attached to. |  |
|**threadId** | **String** | The ID of the thread this reply is in. |  |
|**author** | [**User**](User.md) |  |  [optional] |
|**content** | [**CommentContent**](CommentContent.md) |  |  |
|**mentions** | [**Map&lt;String, UserMention&gt;**](UserMention.md) | The Canva users mentioned in the comment thread or reply. |  |
|**createdAt** | **Long** | When the reply was created, as a Unix timestamp (in seconds since the Unix Epoch). |  |
|**updatedAt** | **Long** | When the reply was last updated, as a Unix timestamp (in seconds since the Unix Epoch). |  |




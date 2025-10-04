

# ParentComment

Data about the comment, including the message, author, and the object (such as a design) the comment is attached to.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**type** | [**TypeEnum**](#TypeEnum) |  |  |
|**id** | **String** | The ID of the comment.  You can use this ID to create replies to the comment using the [Create reply API](https://www.canva.dev/docs/connect/api-reference/comments/create-reply/). |  |
|**attachedTo** | [**DesignCommentObject**](DesignCommentObject.md) |  |  [optional] |
|**message** | **String** | The comment message. This is the comment body shown in the Canva UI. User mentions are shown here in the format &#x60;[user_id:team_id]&#x60;. |  |
|**author** | [**User**](User.md) |  |  |
|**createdAt** | **Long** | When the comment or reply was created, as a Unix timestamp (in seconds since the Unix Epoch). |  [optional] |
|**updatedAt** | **Long** | When the comment or reply was last updated, as a Unix timestamp (in seconds since the Unix Epoch). |  [optional] |
|**mentions** | [**Map&lt;String, TeamUser&gt;**](TeamUser.md) | The Canva users mentioned in the comment. |  |
|**assignee** | [**User**](User.md) |  |  [optional] |
|**resolver** | [**User**](User.md) |  |  [optional] |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| PARENT | &quot;parent&quot; |




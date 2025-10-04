

# Comment

The comment object, which contains metadata about the comment. Deprecated in favor of the new `thread` object.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**type** | [**TypeEnum**](#TypeEnum) |  |  |
|**id** | **String** | The ID of the comment. |  |
|**attachedTo** | [**DesignCommentObject**](DesignCommentObject.md) |  |  [optional] |
|**message** | **String** | The comment message. This is the comment body shown in the Canva UI. User mentions are shown here in the format &#x60;[user_id:team_id]&#x60;. |  |
|**author** | [**User**](User.md) |  |  |
|**createdAt** | **Long** | When the comment or reply was created, as a Unix timestamp (in seconds since the Unix Epoch). |  [optional] |
|**updatedAt** | **Long** | When the comment or reply was last updated, as a Unix timestamp (in seconds since the Unix Epoch). |  [optional] |
|**mentions** | [**Map&lt;String, TeamUser&gt;**](TeamUser.md) | The Canva users mentioned in the comment. |  |
|**assignee** | [**User**](User.md) |  |  [optional] |
|**resolver** | [**User**](User.md) |  |  [optional] |
|**threadId** | **String** | The ID of the comment thread this reply is in. This ID is the same as the &#x60;id&#x60; of the parent comment. |  |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| PARENT | &quot;parent&quot; |
| REPLY | &quot;reply&quot; |




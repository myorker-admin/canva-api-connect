

# CommentNotificationContent

The notification content for when someone comments on a design.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**type** | [**TypeEnum**](#TypeEnum) |  |  |
|**triggeringUser** | [**User**](User.md) |  |  |
|**receivingTeamUser** | [**TeamUser**](TeamUser.md) |  |  |
|**design** | [**DesignSummary**](DesignSummary.md) |  |  |
|**commentUrl** | **String** | A URL to the design, focused on the new comment.  The &#x60;comment_url&#x60; property is deprecated. For details of the comment event, use the &#x60;comment_event&#x60; property instead. |  [optional] |
|**comment** | [**CommentEventDeprecated**](CommentEventDeprecated.md) |  |  [optional] |
|**commentEvent** | [**CommentEvent**](CommentEvent.md) |  |  [optional] |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| COMMENT | &quot;comment&quot; |




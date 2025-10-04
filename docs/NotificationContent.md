

# NotificationContent

The notification content object, which contains metadata about the event.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**type** | [**TypeEnum**](#TypeEnum) |  |  |
|**triggeringUser** | [**User**](User.md) |  |  |
|**receivingTeamUser** | [**TeamUser**](TeamUser.md) |  |  |
|**design** | [**DesignSummary**](DesignSummary.md) |  |  |
|**shareUrl** | **String** | A URL that the user who receives the notification can use to access the shared design. |  |
|**share** | [**ShareAction**](ShareAction.md) |  |  [optional] |
|**folder** | [**FolderSummary**](FolderSummary.md) |  |  |
|**commentUrl** | **String** | A URL to the design, focused on the new comment.  The &#x60;comment_url&#x60; property is deprecated. For details of the comment event, use the &#x60;comment_event&#x60; property instead. |  [optional] |
|**comment** | [**CommentEventDeprecated**](CommentEventDeprecated.md) |  |  [optional] |
|**commentEvent** | [**CommentEvent**](CommentEvent.md) |  |  [optional] |
|**grantAccessUrl** | **String** | A URL, which is scoped only to the user that can grant the requested access to the design, that approves the requested access. |  |
|**initialRequestingUser** | [**TeamUser**](TeamUser.md) |  |  |
|**requestedGroups** | [**List&lt;Group&gt;**](Group.md) |  |  |
|**approveUrl** | **String** | A URL, which is scoped only to the user requested to review the design, that links to the design with the approval UI opened. |  |
|**approvalRequest** | [**ApprovalRequestAction**](ApprovalRequestAction.md) |  |  |
|**respondingGroups** | [**List&lt;Group&gt;**](Group.md) |  |  |
|**approvalResponse** | [**ApprovalResponseAction**](ApprovalResponseAction.md) |  |  |
|**receivingUser** | [**User**](User.md) |  |  |
|**invitingTeam** | [**Team**](Team.md) |  |  |
|**suggestionEventType** | [**SuggestionEventType**](SuggestionEventType.md) |  |  |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| SHARE_DESIGN | &quot;share_design&quot; |
| SHARE_FOLDER | &quot;share_folder&quot; |
| COMMENT | &quot;comment&quot; |
| DESIGN_ACCESS_REQUESTED | &quot;design_access_requested&quot; |
| DESIGN_APPROVAL_REQUESTED | &quot;design_approval_requested&quot; |
| DESIGN_APPROVAL_RESPONSE | &quot;design_approval_response&quot; |
| DESIGN_APPROVAL_REVIEWER_INVALIDATED | &quot;design_approval_reviewer_invalidated&quot; |
| DESIGN_MENTION | &quot;design_mention&quot; |
| TEAM_INVITE | &quot;team_invite&quot; |
| FOLDER_ACCESS_REQUESTED | &quot;folder_access_requested&quot; |
| SUGGESTION | &quot;suggestion&quot; |




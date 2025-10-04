

# DesignApprovalResponseNotificationContent

The notification content for when someone approves a design or gives feedback.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**type** | [**TypeEnum**](#TypeEnum) |  |  |
|**triggeringUser** | [**User**](User.md) |  |  |
|**receivingTeamUser** | [**TeamUser**](TeamUser.md) |  |  |
|**initialRequestingUser** | [**TeamUser**](TeamUser.md) |  |  |
|**respondingGroups** | [**List&lt;Group&gt;**](Group.md) |  |  |
|**design** | [**DesignSummary**](DesignSummary.md) |  |  |
|**approvalResponse** | [**ApprovalResponseAction**](ApprovalResponseAction.md) |  |  |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| DESIGN_APPROVAL_RESPONSE | &quot;design_approval_response&quot; |




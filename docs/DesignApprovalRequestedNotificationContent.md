

# DesignApprovalRequestedNotificationContent

The notification content for when someone requests a user to [approve a design](https://www.canva.com/help/get-approval/).

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**type** | [**TypeEnum**](#TypeEnum) |  |  |
|**triggeringUser** | [**User**](User.md) |  |  |
|**initialRequestingUser** | [**TeamUser**](TeamUser.md) |  |  |
|**receivingTeamUser** | [**TeamUser**](TeamUser.md) |  |  |
|**requestedGroups** | [**List&lt;Group&gt;**](Group.md) |  |  |
|**design** | [**DesignSummary**](DesignSummary.md) |  |  |
|**approveUrl** | **String** | A URL, which is scoped only to the user requested to review the design, that links to the design with the approval UI opened. |  |
|**approvalRequest** | [**ApprovalRequestAction**](ApprovalRequestAction.md) |  |  |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| DESIGN_APPROVAL_REQUESTED | &quot;design_approval_requested&quot; |




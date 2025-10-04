

# DesignAccessRequestedNotificationContent

The notification content for when someone requests access to a design.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**type** | [**TypeEnum**](#TypeEnum) |  |  |
|**triggeringUser** | [**TeamUser**](TeamUser.md) |  |  |
|**receivingTeamUser** | [**TeamUser**](TeamUser.md) |  |  |
|**design** | [**DesignSummary**](DesignSummary.md) |  |  |
|**grantAccessUrl** | **String** | A URL, which is scoped only to the user that can grant the requested access to the design, that approves the requested access. |  |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| DESIGN_ACCESS_REQUESTED | &quot;design_access_requested&quot; |




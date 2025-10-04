

package org.myorker.canva.model;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.ArrayList;


import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.HashMap;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.JsonElement;

import org.myorker.canva.JSON;

@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-10-04T18:50:05.995085500+05:30[Asia/Calcutta]", comments = "Generator version: 7.14.0")
public class NotificationContent extends AbstractOpenApiSchema {
    private static final Logger log = Logger.getLogger(NotificationContent.class.getName());

    public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
        @SuppressWarnings("unchecked")
        @Override
        public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
            if (!NotificationContent.class.isAssignableFrom(type.getRawType())) {
                return null; // this class only serializes 'NotificationContent' and its subtypes
            }
            final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
            final TypeAdapter<ShareDesignNotificationContent> adapterShareDesignNotificationContent = gson.getDelegateAdapter(this, TypeToken.get(ShareDesignNotificationContent.class));
            final TypeAdapter<ShareFolderNotificationContent> adapterShareFolderNotificationContent = gson.getDelegateAdapter(this, TypeToken.get(ShareFolderNotificationContent.class));
            final TypeAdapter<CommentNotificationContent> adapterCommentNotificationContent = gson.getDelegateAdapter(this, TypeToken.get(CommentNotificationContent.class));
            final TypeAdapter<DesignAccessRequestedNotificationContent> adapterDesignAccessRequestedNotificationContent = gson.getDelegateAdapter(this, TypeToken.get(DesignAccessRequestedNotificationContent.class));
            final TypeAdapter<DesignApprovalRequestedNotificationContent> adapterDesignApprovalRequestedNotificationContent = gson.getDelegateAdapter(this, TypeToken.get(DesignApprovalRequestedNotificationContent.class));
            final TypeAdapter<DesignApprovalResponseNotificationContent> adapterDesignApprovalResponseNotificationContent = gson.getDelegateAdapter(this, TypeToken.get(DesignApprovalResponseNotificationContent.class));
            final TypeAdapter<DesignApprovalReviewerInvalidatedNotificationContent> adapterDesignApprovalReviewerInvalidatedNotificationContent = gson.getDelegateAdapter(this, TypeToken.get(DesignApprovalReviewerInvalidatedNotificationContent.class));
            final TypeAdapter<DesignMentionNotificationContent> adapterDesignMentionNotificationContent = gson.getDelegateAdapter(this, TypeToken.get(DesignMentionNotificationContent.class));
            final TypeAdapter<TeamInviteNotificationContent> adapterTeamInviteNotificationContent = gson.getDelegateAdapter(this, TypeToken.get(TeamInviteNotificationContent.class));
            final TypeAdapter<FolderAccessRequestedNotificationContent> adapterFolderAccessRequestedNotificationContent = gson.getDelegateAdapter(this, TypeToken.get(FolderAccessRequestedNotificationContent.class));
            final TypeAdapter<SuggestionNotificationContent> adapterSuggestionNotificationContent = gson.getDelegateAdapter(this, TypeToken.get(SuggestionNotificationContent.class));

            return (TypeAdapter<T>) new TypeAdapter<NotificationContent>() {
                @Override
                public void write(JsonWriter out, NotificationContent value) throws IOException {
                    if (value == null || value.getActualInstance() == null) {
                        elementAdapter.write(out, null);
                        return;
                    }

                    // check if the actual instance is of the type `ShareDesignNotificationContent`
                    if (value.getActualInstance() instanceof ShareDesignNotificationContent) {
                        JsonElement element = adapterShareDesignNotificationContent.toJsonTree((ShareDesignNotificationContent)value.getActualInstance());
                        elementAdapter.write(out, element);
                        return;
                    }
                    // check if the actual instance is of the type `ShareFolderNotificationContent`
                    if (value.getActualInstance() instanceof ShareFolderNotificationContent) {
                        JsonElement element = adapterShareFolderNotificationContent.toJsonTree((ShareFolderNotificationContent)value.getActualInstance());
                        elementAdapter.write(out, element);
                        return;
                    }
                    // check if the actual instance is of the type `CommentNotificationContent`
                    if (value.getActualInstance() instanceof CommentNotificationContent) {
                        JsonElement element = adapterCommentNotificationContent.toJsonTree((CommentNotificationContent)value.getActualInstance());
                        elementAdapter.write(out, element);
                        return;
                    }
                    // check if the actual instance is of the type `DesignAccessRequestedNotificationContent`
                    if (value.getActualInstance() instanceof DesignAccessRequestedNotificationContent) {
                        JsonElement element = adapterDesignAccessRequestedNotificationContent.toJsonTree((DesignAccessRequestedNotificationContent)value.getActualInstance());
                        elementAdapter.write(out, element);
                        return;
                    }
                    // check if the actual instance is of the type `DesignApprovalRequestedNotificationContent`
                    if (value.getActualInstance() instanceof DesignApprovalRequestedNotificationContent) {
                        JsonElement element = adapterDesignApprovalRequestedNotificationContent.toJsonTree((DesignApprovalRequestedNotificationContent)value.getActualInstance());
                        elementAdapter.write(out, element);
                        return;
                    }
                    // check if the actual instance is of the type `DesignApprovalResponseNotificationContent`
                    if (value.getActualInstance() instanceof DesignApprovalResponseNotificationContent) {
                        JsonElement element = adapterDesignApprovalResponseNotificationContent.toJsonTree((DesignApprovalResponseNotificationContent)value.getActualInstance());
                        elementAdapter.write(out, element);
                        return;
                    }
                    // check if the actual instance is of the type `DesignApprovalReviewerInvalidatedNotificationContent`
                    if (value.getActualInstance() instanceof DesignApprovalReviewerInvalidatedNotificationContent) {
                        JsonElement element = adapterDesignApprovalReviewerInvalidatedNotificationContent.toJsonTree((DesignApprovalReviewerInvalidatedNotificationContent)value.getActualInstance());
                        elementAdapter.write(out, element);
                        return;
                    }
                    // check if the actual instance is of the type `DesignMentionNotificationContent`
                    if (value.getActualInstance() instanceof DesignMentionNotificationContent) {
                        JsonElement element = adapterDesignMentionNotificationContent.toJsonTree((DesignMentionNotificationContent)value.getActualInstance());
                        elementAdapter.write(out, element);
                        return;
                    }
                    // check if the actual instance is of the type `TeamInviteNotificationContent`
                    if (value.getActualInstance() instanceof TeamInviteNotificationContent) {
                        JsonElement element = adapterTeamInviteNotificationContent.toJsonTree((TeamInviteNotificationContent)value.getActualInstance());
                        elementAdapter.write(out, element);
                        return;
                    }
                    // check if the actual instance is of the type `FolderAccessRequestedNotificationContent`
                    if (value.getActualInstance() instanceof FolderAccessRequestedNotificationContent) {
                        JsonElement element = adapterFolderAccessRequestedNotificationContent.toJsonTree((FolderAccessRequestedNotificationContent)value.getActualInstance());
                        elementAdapter.write(out, element);
                        return;
                    }
                    // check if the actual instance is of the type `SuggestionNotificationContent`
                    if (value.getActualInstance() instanceof SuggestionNotificationContent) {
                        JsonElement element = adapterSuggestionNotificationContent.toJsonTree((SuggestionNotificationContent)value.getActualInstance());
                        elementAdapter.write(out, element);
                        return;
                    }
                    throw new IOException("Failed to serialize as the type doesn't match oneOf schemas: CommentNotificationContent, DesignAccessRequestedNotificationContent, DesignApprovalRequestedNotificationContent, DesignApprovalResponseNotificationContent, DesignApprovalReviewerInvalidatedNotificationContent, DesignMentionNotificationContent, FolderAccessRequestedNotificationContent, ShareDesignNotificationContent, ShareFolderNotificationContent, SuggestionNotificationContent, TeamInviteNotificationContent");
                }

                @Override
                public NotificationContent read(JsonReader in) throws IOException {
                    Object deserialized = null;
                    JsonElement jsonElement = elementAdapter.read(in);

                    int match = 0;
                    ArrayList<String> errorMessages = new ArrayList<>();
                    TypeAdapter actualAdapter = elementAdapter;

                    // deserialize ShareDesignNotificationContent
                    try {
                        // validate the JSON object to see if any exception is thrown
                        ShareDesignNotificationContent.validateJsonElement(jsonElement);
                        actualAdapter = adapterShareDesignNotificationContent;
                        match++;
                        log.log(Level.FINER, "Input data matches schema 'ShareDesignNotificationContent'");
                    } catch (Exception e) {
                        // deserialization failed, continue
                        errorMessages.add(String.format("Deserialization for ShareDesignNotificationContent failed with `%s`.", e.getMessage()));
                        log.log(Level.FINER, "Input data does not match schema 'ShareDesignNotificationContent'", e);
                    }
                    // deserialize ShareFolderNotificationContent
                    try {
                        // validate the JSON object to see if any exception is thrown
                        ShareFolderNotificationContent.validateJsonElement(jsonElement);
                        actualAdapter = adapterShareFolderNotificationContent;
                        match++;
                        log.log(Level.FINER, "Input data matches schema 'ShareFolderNotificationContent'");
                    } catch (Exception e) {
                        // deserialization failed, continue
                        errorMessages.add(String.format("Deserialization for ShareFolderNotificationContent failed with `%s`.", e.getMessage()));
                        log.log(Level.FINER, "Input data does not match schema 'ShareFolderNotificationContent'", e);
                    }
                    // deserialize CommentNotificationContent
                    try {
                        // validate the JSON object to see if any exception is thrown
                        CommentNotificationContent.validateJsonElement(jsonElement);
                        actualAdapter = adapterCommentNotificationContent;
                        match++;
                        log.log(Level.FINER, "Input data matches schema 'CommentNotificationContent'");
                    } catch (Exception e) {
                        // deserialization failed, continue
                        errorMessages.add(String.format("Deserialization for CommentNotificationContent failed with `%s`.", e.getMessage()));
                        log.log(Level.FINER, "Input data does not match schema 'CommentNotificationContent'", e);
                    }
                    // deserialize DesignAccessRequestedNotificationContent
                    try {
                        // validate the JSON object to see if any exception is thrown
                        DesignAccessRequestedNotificationContent.validateJsonElement(jsonElement);
                        actualAdapter = adapterDesignAccessRequestedNotificationContent;
                        match++;
                        log.log(Level.FINER, "Input data matches schema 'DesignAccessRequestedNotificationContent'");
                    } catch (Exception e) {
                        // deserialization failed, continue
                        errorMessages.add(String.format("Deserialization for DesignAccessRequestedNotificationContent failed with `%s`.", e.getMessage()));
                        log.log(Level.FINER, "Input data does not match schema 'DesignAccessRequestedNotificationContent'", e);
                    }
                    // deserialize DesignApprovalRequestedNotificationContent
                    try {
                        // validate the JSON object to see if any exception is thrown
                        DesignApprovalRequestedNotificationContent.validateJsonElement(jsonElement);
                        actualAdapter = adapterDesignApprovalRequestedNotificationContent;
                        match++;
                        log.log(Level.FINER, "Input data matches schema 'DesignApprovalRequestedNotificationContent'");
                    } catch (Exception e) {
                        // deserialization failed, continue
                        errorMessages.add(String.format("Deserialization for DesignApprovalRequestedNotificationContent failed with `%s`.", e.getMessage()));
                        log.log(Level.FINER, "Input data does not match schema 'DesignApprovalRequestedNotificationContent'", e);
                    }
                    // deserialize DesignApprovalResponseNotificationContent
                    try {
                        // validate the JSON object to see if any exception is thrown
                        DesignApprovalResponseNotificationContent.validateJsonElement(jsonElement);
                        actualAdapter = adapterDesignApprovalResponseNotificationContent;
                        match++;
                        log.log(Level.FINER, "Input data matches schema 'DesignApprovalResponseNotificationContent'");
                    } catch (Exception e) {
                        // deserialization failed, continue
                        errorMessages.add(String.format("Deserialization for DesignApprovalResponseNotificationContent failed with `%s`.", e.getMessage()));
                        log.log(Level.FINER, "Input data does not match schema 'DesignApprovalResponseNotificationContent'", e);
                    }
                    // deserialize DesignApprovalReviewerInvalidatedNotificationContent
                    try {
                        // validate the JSON object to see if any exception is thrown
                        DesignApprovalReviewerInvalidatedNotificationContent.validateJsonElement(jsonElement);
                        actualAdapter = adapterDesignApprovalReviewerInvalidatedNotificationContent;
                        match++;
                        log.log(Level.FINER, "Input data matches schema 'DesignApprovalReviewerInvalidatedNotificationContent'");
                    } catch (Exception e) {
                        // deserialization failed, continue
                        errorMessages.add(String.format("Deserialization for DesignApprovalReviewerInvalidatedNotificationContent failed with `%s`.", e.getMessage()));
                        log.log(Level.FINER, "Input data does not match schema 'DesignApprovalReviewerInvalidatedNotificationContent'", e);
                    }
                    // deserialize DesignMentionNotificationContent
                    try {
                        // validate the JSON object to see if any exception is thrown
                        DesignMentionNotificationContent.validateJsonElement(jsonElement);
                        actualAdapter = adapterDesignMentionNotificationContent;
                        match++;
                        log.log(Level.FINER, "Input data matches schema 'DesignMentionNotificationContent'");
                    } catch (Exception e) {
                        // deserialization failed, continue
                        errorMessages.add(String.format("Deserialization for DesignMentionNotificationContent failed with `%s`.", e.getMessage()));
                        log.log(Level.FINER, "Input data does not match schema 'DesignMentionNotificationContent'", e);
                    }
                    // deserialize TeamInviteNotificationContent
                    try {
                        // validate the JSON object to see if any exception is thrown
                        TeamInviteNotificationContent.validateJsonElement(jsonElement);
                        actualAdapter = adapterTeamInviteNotificationContent;
                        match++;
                        log.log(Level.FINER, "Input data matches schema 'TeamInviteNotificationContent'");
                    } catch (Exception e) {
                        // deserialization failed, continue
                        errorMessages.add(String.format("Deserialization for TeamInviteNotificationContent failed with `%s`.", e.getMessage()));
                        log.log(Level.FINER, "Input data does not match schema 'TeamInviteNotificationContent'", e);
                    }
                    // deserialize FolderAccessRequestedNotificationContent
                    try {
                        // validate the JSON object to see if any exception is thrown
                        FolderAccessRequestedNotificationContent.validateJsonElement(jsonElement);
                        actualAdapter = adapterFolderAccessRequestedNotificationContent;
                        match++;
                        log.log(Level.FINER, "Input data matches schema 'FolderAccessRequestedNotificationContent'");
                    } catch (Exception e) {
                        // deserialization failed, continue
                        errorMessages.add(String.format("Deserialization for FolderAccessRequestedNotificationContent failed with `%s`.", e.getMessage()));
                        log.log(Level.FINER, "Input data does not match schema 'FolderAccessRequestedNotificationContent'", e);
                    }
                    // deserialize SuggestionNotificationContent
                    try {
                        // validate the JSON object to see if any exception is thrown
                        SuggestionNotificationContent.validateJsonElement(jsonElement);
                        actualAdapter = adapterSuggestionNotificationContent;
                        match++;
                        log.log(Level.FINER, "Input data matches schema 'SuggestionNotificationContent'");
                    } catch (Exception e) {
                        // deserialization failed, continue
                        errorMessages.add(String.format("Deserialization for SuggestionNotificationContent failed with `%s`.", e.getMessage()));
                        log.log(Level.FINER, "Input data does not match schema 'SuggestionNotificationContent'", e);
                    }

                    if (match == 1) {
                        NotificationContent ret = new NotificationContent();
                        ret.setActualInstance(actualAdapter.fromJsonTree(jsonElement));
                        return ret;
                    }

                    throw new IOException(String.format("Failed deserialization for NotificationContent: %d classes match result, expected 1. Detailed failure message for oneOf schemas: %s. JSON: %s", match, errorMessages, jsonElement.toString()));
                }
            }.nullSafe();
        }
    }

    // store a list of schema names defined in oneOf
    public static final Map<String, Class<?>> schemas = new HashMap<String, Class<?>>();

    public NotificationContent() {
        super("oneOf", Boolean.FALSE);
    }

    public NotificationContent(Object o) {
        super("oneOf", Boolean.FALSE);
        setActualInstance(o);
    }

    static {
        schemas.put("ShareDesignNotificationContent", ShareDesignNotificationContent.class);
        schemas.put("ShareFolderNotificationContent", ShareFolderNotificationContent.class);
        schemas.put("CommentNotificationContent", CommentNotificationContent.class);
        schemas.put("DesignAccessRequestedNotificationContent", DesignAccessRequestedNotificationContent.class);
        schemas.put("DesignApprovalRequestedNotificationContent", DesignApprovalRequestedNotificationContent.class);
        schemas.put("DesignApprovalResponseNotificationContent", DesignApprovalResponseNotificationContent.class);
        schemas.put("DesignApprovalReviewerInvalidatedNotificationContent", DesignApprovalReviewerInvalidatedNotificationContent.class);
        schemas.put("DesignMentionNotificationContent", DesignMentionNotificationContent.class);
        schemas.put("TeamInviteNotificationContent", TeamInviteNotificationContent.class);
        schemas.put("FolderAccessRequestedNotificationContent", FolderAccessRequestedNotificationContent.class);
        schemas.put("SuggestionNotificationContent", SuggestionNotificationContent.class);
    }

    @Override
    public Map<String, Class<?>> getSchemas() {
        return NotificationContent.schemas;
    }

    /**
     * Set the instance that matches the oneOf child schema, check
     * the instance parameter is valid against the oneOf child schemas:
     * CommentNotificationContent, DesignAccessRequestedNotificationContent, DesignApprovalRequestedNotificationContent, DesignApprovalResponseNotificationContent, DesignApprovalReviewerInvalidatedNotificationContent, DesignMentionNotificationContent, FolderAccessRequestedNotificationContent, ShareDesignNotificationContent, ShareFolderNotificationContent, SuggestionNotificationContent, TeamInviteNotificationContent
     *
     * It could be an instance of the 'oneOf' schemas.
     */
    @Override
    public void setActualInstance(Object instance) {
        if (instance instanceof ShareDesignNotificationContent) {
            super.setActualInstance(instance);
            return;
        }

        if (instance instanceof ShareFolderNotificationContent) {
            super.setActualInstance(instance);
            return;
        }

        if (instance instanceof CommentNotificationContent) {
            super.setActualInstance(instance);
            return;
        }

        if (instance instanceof DesignAccessRequestedNotificationContent) {
            super.setActualInstance(instance);
            return;
        }

        if (instance instanceof DesignApprovalRequestedNotificationContent) {
            super.setActualInstance(instance);
            return;
        }

        if (instance instanceof DesignApprovalResponseNotificationContent) {
            super.setActualInstance(instance);
            return;
        }

        if (instance instanceof DesignApprovalReviewerInvalidatedNotificationContent) {
            super.setActualInstance(instance);
            return;
        }

        if (instance instanceof DesignMentionNotificationContent) {
            super.setActualInstance(instance);
            return;
        }

        if (instance instanceof TeamInviteNotificationContent) {
            super.setActualInstance(instance);
            return;
        }

        if (instance instanceof FolderAccessRequestedNotificationContent) {
            super.setActualInstance(instance);
            return;
        }

        if (instance instanceof SuggestionNotificationContent) {
            super.setActualInstance(instance);
            return;
        }

        throw new RuntimeException("Invalid instance type. Must be CommentNotificationContent, DesignAccessRequestedNotificationContent, DesignApprovalRequestedNotificationContent, DesignApprovalResponseNotificationContent, DesignApprovalReviewerInvalidatedNotificationContent, DesignMentionNotificationContent, FolderAccessRequestedNotificationContent, ShareDesignNotificationContent, ShareFolderNotificationContent, SuggestionNotificationContent, TeamInviteNotificationContent");
    }

    /**
     * Get the actual instance, which can be the following:
     * CommentNotificationContent, DesignAccessRequestedNotificationContent, DesignApprovalRequestedNotificationContent, DesignApprovalResponseNotificationContent, DesignApprovalReviewerInvalidatedNotificationContent, DesignMentionNotificationContent, FolderAccessRequestedNotificationContent, ShareDesignNotificationContent, ShareFolderNotificationContent, SuggestionNotificationContent, TeamInviteNotificationContent
     *
     * @return The actual instance (CommentNotificationContent, DesignAccessRequestedNotificationContent, DesignApprovalRequestedNotificationContent, DesignApprovalResponseNotificationContent, DesignApprovalReviewerInvalidatedNotificationContent, DesignMentionNotificationContent, FolderAccessRequestedNotificationContent, ShareDesignNotificationContent, ShareFolderNotificationContent, SuggestionNotificationContent, TeamInviteNotificationContent)
     */
    @SuppressWarnings("unchecked")
    @Override
    public Object getActualInstance() {
        return super.getActualInstance();
    }

    /**
     * Get the actual instance of `ShareDesignNotificationContent`. If the actual instance is not `ShareDesignNotificationContent`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `ShareDesignNotificationContent`
     * @throws ClassCastException if the instance is not `ShareDesignNotificationContent`
     */
    public ShareDesignNotificationContent getShareDesignNotificationContent() throws ClassCastException {
        return (ShareDesignNotificationContent)super.getActualInstance();
    }

    /**
     * Get the actual instance of `ShareFolderNotificationContent`. If the actual instance is not `ShareFolderNotificationContent`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `ShareFolderNotificationContent`
     * @throws ClassCastException if the instance is not `ShareFolderNotificationContent`
     */
    public ShareFolderNotificationContent getShareFolderNotificationContent() throws ClassCastException {
        return (ShareFolderNotificationContent)super.getActualInstance();
    }

    /**
     * Get the actual instance of `CommentNotificationContent`. If the actual instance is not `CommentNotificationContent`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `CommentNotificationContent`
     * @throws ClassCastException if the instance is not `CommentNotificationContent`
     */
    public CommentNotificationContent getCommentNotificationContent() throws ClassCastException {
        return (CommentNotificationContent)super.getActualInstance();
    }

    /**
     * Get the actual instance of `DesignAccessRequestedNotificationContent`. If the actual instance is not `DesignAccessRequestedNotificationContent`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `DesignAccessRequestedNotificationContent`
     * @throws ClassCastException if the instance is not `DesignAccessRequestedNotificationContent`
     */
    public DesignAccessRequestedNotificationContent getDesignAccessRequestedNotificationContent() throws ClassCastException {
        return (DesignAccessRequestedNotificationContent)super.getActualInstance();
    }

    /**
     * Get the actual instance of `DesignApprovalRequestedNotificationContent`. If the actual instance is not `DesignApprovalRequestedNotificationContent`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `DesignApprovalRequestedNotificationContent`
     * @throws ClassCastException if the instance is not `DesignApprovalRequestedNotificationContent`
     */
    public DesignApprovalRequestedNotificationContent getDesignApprovalRequestedNotificationContent() throws ClassCastException {
        return (DesignApprovalRequestedNotificationContent)super.getActualInstance();
    }

    /**
     * Get the actual instance of `DesignApprovalResponseNotificationContent`. If the actual instance is not `DesignApprovalResponseNotificationContent`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `DesignApprovalResponseNotificationContent`
     * @throws ClassCastException if the instance is not `DesignApprovalResponseNotificationContent`
     */
    public DesignApprovalResponseNotificationContent getDesignApprovalResponseNotificationContent() throws ClassCastException {
        return (DesignApprovalResponseNotificationContent)super.getActualInstance();
    }

    /**
     * Get the actual instance of `DesignApprovalReviewerInvalidatedNotificationContent`. If the actual instance is not `DesignApprovalReviewerInvalidatedNotificationContent`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `DesignApprovalReviewerInvalidatedNotificationContent`
     * @throws ClassCastException if the instance is not `DesignApprovalReviewerInvalidatedNotificationContent`
     */
    public DesignApprovalReviewerInvalidatedNotificationContent getDesignApprovalReviewerInvalidatedNotificationContent() throws ClassCastException {
        return (DesignApprovalReviewerInvalidatedNotificationContent)super.getActualInstance();
    }

    /**
     * Get the actual instance of `DesignMentionNotificationContent`. If the actual instance is not `DesignMentionNotificationContent`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `DesignMentionNotificationContent`
     * @throws ClassCastException if the instance is not `DesignMentionNotificationContent`
     */
    public DesignMentionNotificationContent getDesignMentionNotificationContent() throws ClassCastException {
        return (DesignMentionNotificationContent)super.getActualInstance();
    }

    /**
     * Get the actual instance of `TeamInviteNotificationContent`. If the actual instance is not `TeamInviteNotificationContent`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `TeamInviteNotificationContent`
     * @throws ClassCastException if the instance is not `TeamInviteNotificationContent`
     */
    public TeamInviteNotificationContent getTeamInviteNotificationContent() throws ClassCastException {
        return (TeamInviteNotificationContent)super.getActualInstance();
    }

    /**
     * Get the actual instance of `FolderAccessRequestedNotificationContent`. If the actual instance is not `FolderAccessRequestedNotificationContent`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `FolderAccessRequestedNotificationContent`
     * @throws ClassCastException if the instance is not `FolderAccessRequestedNotificationContent`
     */
    public FolderAccessRequestedNotificationContent getFolderAccessRequestedNotificationContent() throws ClassCastException {
        return (FolderAccessRequestedNotificationContent)super.getActualInstance();
    }

    /**
     * Get the actual instance of `SuggestionNotificationContent`. If the actual instance is not `SuggestionNotificationContent`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `SuggestionNotificationContent`
     * @throws ClassCastException if the instance is not `SuggestionNotificationContent`
     */
    public SuggestionNotificationContent getSuggestionNotificationContent() throws ClassCastException {
        return (SuggestionNotificationContent)super.getActualInstance();
    }

    /**
     * Validates the JSON Element and throws an exception if issues found
     *
     * @param jsonElement JSON Element
     * @throws IOException if the JSON Element is invalid with respect to NotificationContent
     */
    public static void validateJsonElement(JsonElement jsonElement) throws IOException {
        // validate oneOf schemas one by one
        int validCount = 0;
        ArrayList<String> errorMessages = new ArrayList<>();
        // validate the json string with ShareDesignNotificationContent
        try {
            ShareDesignNotificationContent.validateJsonElement(jsonElement);
            validCount++;
        } catch (Exception e) {
            errorMessages.add(String.format("Deserialization for ShareDesignNotificationContent failed with `%s`.", e.getMessage()));
            // continue to the next one
        }
        // validate the json string with ShareFolderNotificationContent
        try {
            ShareFolderNotificationContent.validateJsonElement(jsonElement);
            validCount++;
        } catch (Exception e) {
            errorMessages.add(String.format("Deserialization for ShareFolderNotificationContent failed with `%s`.", e.getMessage()));
            // continue to the next one
        }
        // validate the json string with CommentNotificationContent
        try {
            CommentNotificationContent.validateJsonElement(jsonElement);
            validCount++;
        } catch (Exception e) {
            errorMessages.add(String.format("Deserialization for CommentNotificationContent failed with `%s`.", e.getMessage()));
            // continue to the next one
        }
        // validate the json string with DesignAccessRequestedNotificationContent
        try {
            DesignAccessRequestedNotificationContent.validateJsonElement(jsonElement);
            validCount++;
        } catch (Exception e) {
            errorMessages.add(String.format("Deserialization for DesignAccessRequestedNotificationContent failed with `%s`.", e.getMessage()));
            // continue to the next one
        }
        // validate the json string with DesignApprovalRequestedNotificationContent
        try {
            DesignApprovalRequestedNotificationContent.validateJsonElement(jsonElement);
            validCount++;
        } catch (Exception e) {
            errorMessages.add(String.format("Deserialization for DesignApprovalRequestedNotificationContent failed with `%s`.", e.getMessage()));
            // continue to the next one
        }
        // validate the json string with DesignApprovalResponseNotificationContent
        try {
            DesignApprovalResponseNotificationContent.validateJsonElement(jsonElement);
            validCount++;
        } catch (Exception e) {
            errorMessages.add(String.format("Deserialization for DesignApprovalResponseNotificationContent failed with `%s`.", e.getMessage()));
            // continue to the next one
        }
        // validate the json string with DesignApprovalReviewerInvalidatedNotificationContent
        try {
            DesignApprovalReviewerInvalidatedNotificationContent.validateJsonElement(jsonElement);
            validCount++;
        } catch (Exception e) {
            errorMessages.add(String.format("Deserialization for DesignApprovalReviewerInvalidatedNotificationContent failed with `%s`.", e.getMessage()));
            // continue to the next one
        }
        // validate the json string with DesignMentionNotificationContent
        try {
            DesignMentionNotificationContent.validateJsonElement(jsonElement);
            validCount++;
        } catch (Exception e) {
            errorMessages.add(String.format("Deserialization for DesignMentionNotificationContent failed with `%s`.", e.getMessage()));
            // continue to the next one
        }
        // validate the json string with TeamInviteNotificationContent
        try {
            TeamInviteNotificationContent.validateJsonElement(jsonElement);
            validCount++;
        } catch (Exception e) {
            errorMessages.add(String.format("Deserialization for TeamInviteNotificationContent failed with `%s`.", e.getMessage()));
            // continue to the next one
        }
        // validate the json string with FolderAccessRequestedNotificationContent
        try {
            FolderAccessRequestedNotificationContent.validateJsonElement(jsonElement);
            validCount++;
        } catch (Exception e) {
            errorMessages.add(String.format("Deserialization for FolderAccessRequestedNotificationContent failed with `%s`.", e.getMessage()));
            // continue to the next one
        }
        // validate the json string with SuggestionNotificationContent
        try {
            SuggestionNotificationContent.validateJsonElement(jsonElement);
            validCount++;
        } catch (Exception e) {
            errorMessages.add(String.format("Deserialization for SuggestionNotificationContent failed with `%s`.", e.getMessage()));
            // continue to the next one
        }
        if (validCount != 1) {
            throw new IOException(String.format("The JSON string is invalid for NotificationContent with oneOf schemas: CommentNotificationContent, DesignAccessRequestedNotificationContent, DesignApprovalRequestedNotificationContent, DesignApprovalResponseNotificationContent, DesignApprovalReviewerInvalidatedNotificationContent, DesignMentionNotificationContent, FolderAccessRequestedNotificationContent, ShareDesignNotificationContent, ShareFolderNotificationContent, SuggestionNotificationContent, TeamInviteNotificationContent. %d class(es) match the result, expected 1. Detailed failure message for oneOf schemas: %s. JSON: %s", validCount, errorMessages, jsonElement.toString()));
        }
    }

    /**
     * Create an instance of NotificationContent given an JSON string
     *
     * @param jsonString JSON string
     * @return An instance of NotificationContent
     * @throws IOException if the JSON string is invalid with respect to NotificationContent
     */
    public static NotificationContent fromJson(String jsonString) throws IOException {
        return JSON.getGson().fromJson(jsonString, NotificationContent.class);
    }

    /**
     * Convert an instance of NotificationContent to an JSON string
     *
     * @return JSON string
     */
    public String toJson() {
        return JSON.getGson().toJson(this);
    }
}


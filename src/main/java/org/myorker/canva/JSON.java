

package org.myorker.canva;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.util.ISO8601Utils;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.google.gson.JsonElement;
import io.gsonfire.GsonFireBuilder;
import io.gsonfire.TypeSelector;

import okio.ByteString;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Map;
import java.util.HashMap;

/*
 * A JSON utility class
 *
 * NOTE: in the future, this class may be converted to static, which may break
 *       backward-compatibility
 */
public class JSON {
    private static Gson gson;
    private static boolean isLenientOnJson = false;
    private static DateTypeAdapter dateTypeAdapter = new DateTypeAdapter();
    private static SqlDateTypeAdapter sqlDateTypeAdapter = new SqlDateTypeAdapter();
    private static OffsetDateTimeTypeAdapter offsetDateTimeTypeAdapter = new OffsetDateTimeTypeAdapter();
    private static LocalDateTypeAdapter localDateTypeAdapter = new LocalDateTypeAdapter();
    private static ByteArrayAdapter byteArrayAdapter = new ByteArrayAdapter();

    @SuppressWarnings("unchecked")
    public static GsonBuilder createGson() {
        GsonFireBuilder fireBuilder = new GsonFireBuilder()
                .registerTypeSelector(org.myorker.canva.model.Comment.class, new TypeSelector<org.myorker.canva.model.Comment>() {
                    @Override
                    public Class<? extends org.myorker.canva.model.Comment> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("parent", org.myorker.canva.model.ParentComment.class);
                        classByDiscriminatorValue.put("reply", org.myorker.canva.model.ReplyComment.class);
                        classByDiscriminatorValue.put("ParentComment", org.myorker.canva.model.ParentComment.class);
                        classByDiscriminatorValue.put("ReplyComment", org.myorker.canva.model.ReplyComment.class);
                        classByDiscriminatorValue.put("Comment", org.myorker.canva.model.Comment.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "type"));
                    }
          })
                .registerTypeSelector(org.myorker.canva.model.CommentEvent.class, new TypeSelector<org.myorker.canva.model.CommentEvent>() {
                    @Override
                    public Class<? extends org.myorker.canva.model.CommentEvent> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("assigned", org.myorker.canva.model.AssignedCommentEvent.class);
                        classByDiscriminatorValue.put("mention", org.myorker.canva.model.MentionCommentEvent.class);
                        classByDiscriminatorValue.put("new", org.myorker.canva.model.NewCommentEvent.class);
                        classByDiscriminatorValue.put("reply", org.myorker.canva.model.ReplyCommentEvent.class);
                        classByDiscriminatorValue.put("resolved", org.myorker.canva.model.ResolvedCommentEvent.class);
                        classByDiscriminatorValue.put("AssignedCommentEvent", org.myorker.canva.model.AssignedCommentEvent.class);
                        classByDiscriminatorValue.put("MentionCommentEvent", org.myorker.canva.model.MentionCommentEvent.class);
                        classByDiscriminatorValue.put("NewCommentEvent", org.myorker.canva.model.NewCommentEvent.class);
                        classByDiscriminatorValue.put("ReplyCommentEvent", org.myorker.canva.model.ReplyCommentEvent.class);
                        classByDiscriminatorValue.put("ResolvedCommentEvent", org.myorker.canva.model.ResolvedCommentEvent.class);
                        classByDiscriminatorValue.put("CommentEvent", org.myorker.canva.model.CommentEvent.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "type"));
                    }
          })
                .registerTypeSelector(org.myorker.canva.model.DataField.class, new TypeSelector<org.myorker.canva.model.DataField>() {
                    @Override
                    public Class<? extends org.myorker.canva.model.DataField> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("chart", org.myorker.canva.model.ChartDataField.class);
                        classByDiscriminatorValue.put("image", org.myorker.canva.model.ImageDataField.class);
                        classByDiscriminatorValue.put("text", org.myorker.canva.model.TextDataField.class);
                        classByDiscriminatorValue.put("ChartDataField", org.myorker.canva.model.ChartDataField.class);
                        classByDiscriminatorValue.put("ImageDataField", org.myorker.canva.model.ImageDataField.class);
                        classByDiscriminatorValue.put("TextDataField", org.myorker.canva.model.TextDataField.class);
                        classByDiscriminatorValue.put("DataField", org.myorker.canva.model.DataField.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "type"));
                    }
          })
                .registerTypeSelector(org.myorker.canva.model.DataTableCell.class, new TypeSelector<org.myorker.canva.model.DataTableCell>() {
                    @Override
                    public Class<? extends org.myorker.canva.model.DataTableCell> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("boolean", org.myorker.canva.model.BooleanDataTableCell.class);
                        classByDiscriminatorValue.put("date", org.myorker.canva.model.DateDataTableCell.class);
                        classByDiscriminatorValue.put("number", org.myorker.canva.model.NumberDataTableCell.class);
                        classByDiscriminatorValue.put("string", org.myorker.canva.model.StringDataTableCell.class);
                        classByDiscriminatorValue.put("BooleanDataTableCell", org.myorker.canva.model.BooleanDataTableCell.class);
                        classByDiscriminatorValue.put("DateDataTableCell", org.myorker.canva.model.DateDataTableCell.class);
                        classByDiscriminatorValue.put("NumberDataTableCell", org.myorker.canva.model.NumberDataTableCell.class);
                        classByDiscriminatorValue.put("StringDataTableCell", org.myorker.canva.model.StringDataTableCell.class);
                        classByDiscriminatorValue.put("DataTableCell", org.myorker.canva.model.DataTableCell.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "type"));
                    }
          })
                .registerTypeSelector(org.myorker.canva.model.DatasetValue.class, new TypeSelector<org.myorker.canva.model.DatasetValue>() {
                    @Override
                    public Class<? extends org.myorker.canva.model.DatasetValue> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("chart", org.myorker.canva.model.DatasetChartValue.class);
                        classByDiscriminatorValue.put("image", org.myorker.canva.model.DatasetImageValue.class);
                        classByDiscriminatorValue.put("text", org.myorker.canva.model.DatasetTextValue.class);
                        classByDiscriminatorValue.put("DatasetChartValue", org.myorker.canva.model.DatasetChartValue.class);
                        classByDiscriminatorValue.put("DatasetImageValue", org.myorker.canva.model.DatasetImageValue.class);
                        classByDiscriminatorValue.put("DatasetTextValue", org.myorker.canva.model.DatasetTextValue.class);
                        classByDiscriminatorValue.put("DatasetValue", org.myorker.canva.model.DatasetValue.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "type"));
                    }
          })
                .registerTypeSelector(org.myorker.canva.model.DesignTypeInput.class, new TypeSelector<org.myorker.canva.model.DesignTypeInput>() {
                    @Override
                    public Class<? extends org.myorker.canva.model.DesignTypeInput> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("custom", org.myorker.canva.model.CustomDesignTypeInput.class);
                        classByDiscriminatorValue.put("preset", org.myorker.canva.model.PresetDesignTypeInput.class);
                        classByDiscriminatorValue.put("CustomDesignTypeInput", org.myorker.canva.model.CustomDesignTypeInput.class);
                        classByDiscriminatorValue.put("PresetDesignTypeInput", org.myorker.canva.model.PresetDesignTypeInput.class);
                        classByDiscriminatorValue.put("DesignTypeInput", org.myorker.canva.model.DesignTypeInput.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "type"));
                    }
          })
                .registerTypeSelector(org.myorker.canva.model.ExportFormat.class, new TypeSelector<org.myorker.canva.model.ExportFormat>() {
                    @Override
                    public Class<? extends org.myorker.canva.model.ExportFormat> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("gif", org.myorker.canva.model.GifExportFormat.class);
                        classByDiscriminatorValue.put("jpg", org.myorker.canva.model.JpgExportFormat.class);
                        classByDiscriminatorValue.put("mp4", org.myorker.canva.model.Mp4ExportFormat.class);
                        classByDiscriminatorValue.put("pdf", org.myorker.canva.model.PdfExportFormat.class);
                        classByDiscriminatorValue.put("png", org.myorker.canva.model.PngExportFormat.class);
                        classByDiscriminatorValue.put("pptx", org.myorker.canva.model.PptxExportFormat.class);
                        classByDiscriminatorValue.put("GifExportFormat", org.myorker.canva.model.GifExportFormat.class);
                        classByDiscriminatorValue.put("JpgExportFormat", org.myorker.canva.model.JpgExportFormat.class);
                        classByDiscriminatorValue.put("Mp4ExportFormat", org.myorker.canva.model.Mp4ExportFormat.class);
                        classByDiscriminatorValue.put("PdfExportFormat", org.myorker.canva.model.PdfExportFormat.class);
                        classByDiscriminatorValue.put("PngExportFormat", org.myorker.canva.model.PngExportFormat.class);
                        classByDiscriminatorValue.put("PptxExportFormat", org.myorker.canva.model.PptxExportFormat.class);
                        classByDiscriminatorValue.put("ExportFormat", org.myorker.canva.model.ExportFormat.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "type"));
                    }
          })
                .registerTypeSelector(org.myorker.canva.model.FolderItemSummary.class, new TypeSelector<org.myorker.canva.model.FolderItemSummary>() {
                    @Override
                    public Class<? extends org.myorker.canva.model.FolderItemSummary> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("design", org.myorker.canva.model.DesignItem.class);
                        classByDiscriminatorValue.put("folder", org.myorker.canva.model.FolderItem.class);
                        classByDiscriminatorValue.put("image", org.myorker.canva.model.ImageItem.class);
                        classByDiscriminatorValue.put("DesignItem", org.myorker.canva.model.DesignItem.class);
                        classByDiscriminatorValue.put("FolderItem", org.myorker.canva.model.FolderItem.class);
                        classByDiscriminatorValue.put("ImageItem", org.myorker.canva.model.ImageItem.class);
                        classByDiscriminatorValue.put("FolderItemSummary", org.myorker.canva.model.FolderItemSummary.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "type"));
                    }
          })
                .registerTypeSelector(org.myorker.canva.model.MentionEventContent.class, new TypeSelector<org.myorker.canva.model.MentionEventContent>() {
                    @Override
                    public Class<? extends org.myorker.canva.model.MentionEventContent> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("reply", org.myorker.canva.model.ReplyMentionEventContent.class);
                        classByDiscriminatorValue.put("thread", org.myorker.canva.model.ThreadMentionEventContent.class);
                        classByDiscriminatorValue.put("ReplyMentionEventContent", org.myorker.canva.model.ReplyMentionEventContent.class);
                        classByDiscriminatorValue.put("ThreadMentionEventContent", org.myorker.canva.model.ThreadMentionEventContent.class);
                        classByDiscriminatorValue.put("MentionEventContent", org.myorker.canva.model.MentionEventContent.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "type"));
                    }
          })
                .registerTypeSelector(org.myorker.canva.model.NotificationContent.class, new TypeSelector<org.myorker.canva.model.NotificationContent>() {
                    @Override
                    public Class<? extends org.myorker.canva.model.NotificationContent> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("comment", org.myorker.canva.model.CommentNotificationContent.class);
                        classByDiscriminatorValue.put("design_access_requested", org.myorker.canva.model.DesignAccessRequestedNotificationContent.class);
                        classByDiscriminatorValue.put("design_approval_requested", org.myorker.canva.model.DesignApprovalRequestedNotificationContent.class);
                        classByDiscriminatorValue.put("design_approval_response", org.myorker.canva.model.DesignApprovalResponseNotificationContent.class);
                        classByDiscriminatorValue.put("design_approval_reviewer_invalidated", org.myorker.canva.model.DesignApprovalReviewerInvalidatedNotificationContent.class);
                        classByDiscriminatorValue.put("design_mention", org.myorker.canva.model.DesignMentionNotificationContent.class);
                        classByDiscriminatorValue.put("folder_access_requested", org.myorker.canva.model.FolderAccessRequestedNotificationContent.class);
                        classByDiscriminatorValue.put("share_design", org.myorker.canva.model.ShareDesignNotificationContent.class);
                        classByDiscriminatorValue.put("share_folder", org.myorker.canva.model.ShareFolderNotificationContent.class);
                        classByDiscriminatorValue.put("suggestion", org.myorker.canva.model.SuggestionNotificationContent.class);
                        classByDiscriminatorValue.put("team_invite", org.myorker.canva.model.TeamInviteNotificationContent.class);
                        classByDiscriminatorValue.put("CommentNotificationContent", org.myorker.canva.model.CommentNotificationContent.class);
                        classByDiscriminatorValue.put("DesignAccessRequestedNotificationContent", org.myorker.canva.model.DesignAccessRequestedNotificationContent.class);
                        classByDiscriminatorValue.put("DesignApprovalRequestedNotificationContent", org.myorker.canva.model.DesignApprovalRequestedNotificationContent.class);
                        classByDiscriminatorValue.put("DesignApprovalResponseNotificationContent", org.myorker.canva.model.DesignApprovalResponseNotificationContent.class);
                        classByDiscriminatorValue.put("DesignApprovalReviewerInvalidatedNotificationContent", org.myorker.canva.model.DesignApprovalReviewerInvalidatedNotificationContent.class);
                        classByDiscriminatorValue.put("DesignMentionNotificationContent", org.myorker.canva.model.DesignMentionNotificationContent.class);
                        classByDiscriminatorValue.put("FolderAccessRequestedNotificationContent", org.myorker.canva.model.FolderAccessRequestedNotificationContent.class);
                        classByDiscriminatorValue.put("ShareDesignNotificationContent", org.myorker.canva.model.ShareDesignNotificationContent.class);
                        classByDiscriminatorValue.put("ShareFolderNotificationContent", org.myorker.canva.model.ShareFolderNotificationContent.class);
                        classByDiscriminatorValue.put("SuggestionNotificationContent", org.myorker.canva.model.SuggestionNotificationContent.class);
                        classByDiscriminatorValue.put("TeamInviteNotificationContent", org.myorker.canva.model.TeamInviteNotificationContent.class);
                        classByDiscriminatorValue.put("NotificationContent", org.myorker.canva.model.NotificationContent.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "type"));
                    }
          })
                .registerTypeSelector(org.myorker.canva.model.SuggestedEdit.class, new TypeSelector<org.myorker.canva.model.SuggestedEdit>() {
                    @Override
                    public Class<? extends org.myorker.canva.model.SuggestedEdit> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("add", org.myorker.canva.model.AddSuggestedEdit.class);
                        classByDiscriminatorValue.put("delete", org.myorker.canva.model.DeleteSuggestedEdit.class);
                        classByDiscriminatorValue.put("format", org.myorker.canva.model.FormatSuggestedEdit.class);
                        classByDiscriminatorValue.put("AddSuggestedEdit", org.myorker.canva.model.AddSuggestedEdit.class);
                        classByDiscriminatorValue.put("DeleteSuggestedEdit", org.myorker.canva.model.DeleteSuggestedEdit.class);
                        classByDiscriminatorValue.put("FormatSuggestedEdit", org.myorker.canva.model.FormatSuggestedEdit.class);
                        classByDiscriminatorValue.put("SuggestedEdit", org.myorker.canva.model.SuggestedEdit.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "type"));
                    }
          })
                .registerTypeSelector(org.myorker.canva.model.SuggestionEventType.class, new TypeSelector<org.myorker.canva.model.SuggestionEventType>() {
                    @Override
                    public Class<? extends org.myorker.canva.model.SuggestionEventType> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("accepted", org.myorker.canva.model.AcceptedSuggestionEventType.class);
                        classByDiscriminatorValue.put("mention", org.myorker.canva.model.MentionSuggestionEventType.class);
                        classByDiscriminatorValue.put("new", org.myorker.canva.model.NewSuggestionEventType.class);
                        classByDiscriminatorValue.put("rejected", org.myorker.canva.model.RejectedSuggestionEventType.class);
                        classByDiscriminatorValue.put("reply", org.myorker.canva.model.ReplySuggestionEventType.class);
                        classByDiscriminatorValue.put("AcceptedSuggestionEventType", org.myorker.canva.model.AcceptedSuggestionEventType.class);
                        classByDiscriminatorValue.put("MentionSuggestionEventType", org.myorker.canva.model.MentionSuggestionEventType.class);
                        classByDiscriminatorValue.put("NewSuggestionEventType", org.myorker.canva.model.NewSuggestionEventType.class);
                        classByDiscriminatorValue.put("RejectedSuggestionEventType", org.myorker.canva.model.RejectedSuggestionEventType.class);
                        classByDiscriminatorValue.put("ReplySuggestionEventType", org.myorker.canva.model.ReplySuggestionEventType.class);
                        classByDiscriminatorValue.put("SuggestionEventType", org.myorker.canva.model.SuggestionEventType.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "type"));
                    }
          })
                .registerTypeSelector(org.myorker.canva.model.ThreadType.class, new TypeSelector<org.myorker.canva.model.ThreadType>() {
                    @Override
                    public Class<? extends org.myorker.canva.model.ThreadType> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("comment", org.myorker.canva.model.CommentThreadType.class);
                        classByDiscriminatorValue.put("suggestion", org.myorker.canva.model.SuggestionThreadType.class);
                        classByDiscriminatorValue.put("CommentThreadType", org.myorker.canva.model.CommentThreadType.class);
                        classByDiscriminatorValue.put("SuggestionThreadType", org.myorker.canva.model.SuggestionThreadType.class);
                        classByDiscriminatorValue.put("ThreadType", org.myorker.canva.model.ThreadType.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "type"));
                    }
          })
        ;
        GsonBuilder builder = fireBuilder.createGsonBuilder();
        return builder;
    }

    private static String getDiscriminatorValue(JsonElement readElement, String discriminatorField) {
        JsonElement element = readElement.getAsJsonObject().get(discriminatorField);
        if (null == element) {
            throw new IllegalArgumentException("missing discriminator field: <" + discriminatorField + ">");
        }
        return element.getAsString();
    }

    /**
     * Returns the Java class that implements the OpenAPI schema for the specified discriminator value.
     *
     * @param classByDiscriminatorValue The map of discriminator values to Java classes.
     * @param discriminatorValue The value of the OpenAPI discriminator in the input data.
     * @return The Java class that implements the OpenAPI schema
     */
    private static Class getClassByDiscriminator(Map classByDiscriminatorValue, String discriminatorValue) {
        Class clazz = (Class) classByDiscriminatorValue.get(discriminatorValue);
        if (null == clazz) {
            throw new IllegalArgumentException("cannot determine model class of name: <" + discriminatorValue + ">");
        }
        return clazz;
    }

    static {
        GsonBuilder gsonBuilder = createGson();
        gsonBuilder.registerTypeAdapter(Date.class, dateTypeAdapter);
        gsonBuilder.registerTypeAdapter(java.sql.Date.class, sqlDateTypeAdapter);
        gsonBuilder.registerTypeAdapter(OffsetDateTime.class, offsetDateTimeTypeAdapter);
        gsonBuilder.registerTypeAdapter(LocalDate.class, localDateTypeAdapter);
        gsonBuilder.registerTypeAdapter(byte[].class, byteArrayAdapter);
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.AcceptedSuggestionEventType.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.AddSuggestedEdit.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.ApprovalRequestAction.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.ApprovalResponseAction.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.Asset.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.AssetSummary.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.AssetUploadError.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.AssetUploadJob.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.AssetUploadMetadata.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.AssignedCommentEvent.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.AutofillError.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.BooleanDataTableCell.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.BrandTemplate.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.ChartDataField.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.Comment.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.CommentContent.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.CommentEvent.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.CommentEventDeprecated.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.CommentNotificationContent.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.CommentThreadType.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.CreateAssetUploadJobResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.CreateCommentRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.CreateCommentResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.CreateDesignAutofillJobRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.CreateDesignAutofillJobResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.CreateDesignAutofillJobResult.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.CreateDesignExportJobRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.CreateDesignExportJobResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.CreateDesignImportJobResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.CreateDesignRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.CreateDesignResizeJobRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.CreateDesignResizeJobResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.CreateDesignResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.CreateFolderRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.CreateFolderResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.CreateReplyRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.CreateReplyResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.CreateReplyV2Request.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.CreateReplyV2Response.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.CreateThreadRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.CreateThreadResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.CreateUrlAssetUploadJobRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.CreateUrlAssetUploadJobResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.CreateUrlImportJobRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.CreateUrlImportJobResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.CustomDesignTypeInput.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.DataField.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.DataTable.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.DataTableCell.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.DataTableRow.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.DatasetChartValue.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.DatasetImageValue.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.DatasetTextValue.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.DatasetValue.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.DateDataTableCell.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.DeleteSuggestedEdit.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.Design.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.DesignAccessRequestedNotificationContent.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.DesignApprovalRequestedNotificationContent.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.DesignApprovalResponseNotificationContent.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.DesignApprovalReviewerInvalidatedNotificationContent.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.DesignAutofillJob.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.DesignCommentObject.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.DesignCommentObjectInput.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.DesignImportError.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.DesignImportJob.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.DesignImportJobResult.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.DesignImportMetadata.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.DesignItem.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.DesignLinks.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.DesignMentionNotificationContent.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.DesignPage.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.DesignResizeError.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.DesignResizeJob.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.DesignResizeJobResult.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.DesignSummary.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.DesignTypeInput.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.EdDsaJwk.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.Error.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.ExchangeAccessTokenResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.ExportError.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.ExportFormat.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.ExportFormatOptions.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.ExportJob.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.Folder.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.FolderAccessRequestedNotificationContent.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.FolderItem.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.FolderItemSummary.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.FolderSummary.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.FormatSuggestedEdit.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.GetAppJwksResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.GetAssetResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.GetAssetUploadJobResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.GetBrandTemplateDatasetResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.GetBrandTemplateResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.GetDesignAutofillJobResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.GetDesignExportFormatsResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.GetDesignExportJobResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.GetDesignImportJobResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.GetDesignPagesResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.GetDesignResizeJobResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.GetDesignResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.GetFolderResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.GetListDesignResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.GetReplyResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.GetSigningPublicKeysResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.GetThreadResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.GetUrlAssetUploadJobResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.GetUrlImportJobResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.GetUserCapabilitiesResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.GifExportFormat.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.Group.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.ImageDataField.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.ImageItem.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.ImportError.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.ImportStatus.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.IntrospectTokenResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.JpgExportFormat.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.JsonWebKey.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.ListBrandTemplatesResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.ListFolderItemsResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.ListRepliesResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.MentionCommentEvent.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.MentionEventContent.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.MentionSuggestionEventType.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.MoveFolderItemRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.Mp4ExportFormat.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.NewCommentEvent.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.NewSuggestionEventType.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.Notification.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.NotificationContent.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.NumberDataTableCell.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.OauthError.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.ParentComment.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.PdfExportFormat.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.PngExportFormat.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.PptxExportFormat.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.PresetDesignTypeInput.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.RejectedSuggestionEventType.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.Reply.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.ReplyComment.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.ReplyCommentEvent.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.ReplyMentionEventContent.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.ReplySuggestionEventType.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.ResolvedCommentEvent.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.ShareAction.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.ShareDesignNotificationContent.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.ShareFolderNotificationContent.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.StringDataTableCell.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.SuggestedEdit.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.SuggestionEventType.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.SuggestionNotificationContent.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.SuggestionThreadType.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.Team.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.TeamInviteNotificationContent.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.TeamUser.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.TeamUserSummary.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.TextDataField.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.Thread.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.ThreadMentionEventContent.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.ThreadType.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.Thumbnail.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.UpdateAssetRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.UpdateAssetResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.UpdateFolderRequest.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.UpdateFolderResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.User.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.UserMention.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.UserProfile.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.UserProfileResponse.CustomTypeAdapterFactory());
        gsonBuilder.registerTypeAdapterFactory(new org.myorker.canva.model.UsersMeResponse.CustomTypeAdapterFactory());
        gson = gsonBuilder.create();
    }

    /**
     * Get Gson.
     *
     * @return Gson
     */
    public static Gson getGson() {
        return gson;
    }

    /**
     * Set Gson.
     *
     * @param gson Gson
     */
    public static void setGson(Gson gson) {
        JSON.gson = gson;
    }

    public static void setLenientOnJson(boolean lenientOnJson) {
        isLenientOnJson = lenientOnJson;
    }

    /**
     * Serialize the given Java object into JSON string.
     *
     * @param obj Object
     * @return String representation of the JSON
     */
    public static String serialize(Object obj) {
        return gson.toJson(obj);
    }

    /**
     * Deserialize the given JSON string to Java object.
     *
     * @param <T>        Type
     * @param body       The JSON string
     * @param returnType The type to deserialize into
     * @return The deserialized Java object
     */
    @SuppressWarnings("unchecked")
    public static <T> T deserialize(String body, Type returnType) {
        try {
            if (isLenientOnJson) {
                JsonReader jsonReader = new JsonReader(new StringReader(body));
                // see https://google-gson.googlecode.com/svn/trunk/gson/docs/javadocs/com/google/gson/stream/JsonReader.html#setLenient(boolean)
                jsonReader.setLenient(true);
                return gson.fromJson(jsonReader, returnType);
            } else {
                return gson.fromJson(body, returnType);
            }
        } catch (JsonParseException e) {
            // Fallback processing when failed to parse JSON form response body:
            // return the response body string directly for the String return type;
            if (returnType.equals(String.class)) {
                return (T) body;
            } else {
                throw (e);
            }
        }
    }

    /**
    * Deserialize the given JSON InputStream to a Java object.
    *
    * @param <T>         Type
    * @param inputStream The JSON InputStream
    * @param returnType  The type to deserialize into
    * @return The deserialized Java object
    */
    @SuppressWarnings("unchecked")
    public static <T> T deserialize(InputStream inputStream, Type returnType) throws IOException {
        try (InputStreamReader reader = new InputStreamReader(inputStream, StandardCharsets.UTF_8)) {
        if (isLenientOnJson) {
            // see https://google-gson.googlecode.com/svn/trunk/gson/docs/javadocs/com/google/gson/stream/JsonReader.html#setLenient(boolean)
            JsonReader jsonReader = new JsonReader(reader);
            jsonReader.setLenient(true);
            return gson.fromJson(jsonReader, returnType);
            } else {
                return gson.fromJson(reader, returnType);
            }
        }
    }

    /**
     * Gson TypeAdapter for Byte Array type
     */
    public static class ByteArrayAdapter extends TypeAdapter<byte[]> {

        @Override
        public void write(JsonWriter out, byte[] value) throws IOException {
            if (value == null) {
                out.nullValue();
            } else {
                out.value(ByteString.of(value).base64());
            }
        }

        @Override
        public byte[] read(JsonReader in) throws IOException {
            switch (in.peek()) {
                case NULL:
                    in.nextNull();
                    return null;
                default:
                    String bytesAsBase64 = in.nextString();
                    ByteString byteString = ByteString.decodeBase64(bytesAsBase64);
                    return byteString.toByteArray();
            }
        }
    }

    /**
     * Gson TypeAdapter for JSR310 OffsetDateTime type
     */
    public static class OffsetDateTimeTypeAdapter extends TypeAdapter<OffsetDateTime> {

        private DateTimeFormatter formatter;

        public OffsetDateTimeTypeAdapter() {
            this(DateTimeFormatter.ISO_OFFSET_DATE_TIME);
        }

        public OffsetDateTimeTypeAdapter(DateTimeFormatter formatter) {
            this.formatter = formatter;
        }

        public void setFormat(DateTimeFormatter dateFormat) {
            this.formatter = dateFormat;
        }

        @Override
        public void write(JsonWriter out, OffsetDateTime date) throws IOException {
            if (date == null) {
                out.nullValue();
            } else {
                out.value(formatter.format(date));
            }
        }

        @Override
        public OffsetDateTime read(JsonReader in) throws IOException {
            switch (in.peek()) {
                case NULL:
                    in.nextNull();
                    return null;
                default:
                    String date = in.nextString();
                    if (date.endsWith("+0000")) {
                        date = date.substring(0, date.length()-5) + "Z";
                    }
                    return OffsetDateTime.parse(date, formatter);
            }
        }
    }

    /**
     * Gson TypeAdapter for JSR310 LocalDate type
     */
    public static class LocalDateTypeAdapter extends TypeAdapter<LocalDate> {

        private DateTimeFormatter formatter;

        public LocalDateTypeAdapter() {
            this(DateTimeFormatter.ISO_LOCAL_DATE);
        }

        public LocalDateTypeAdapter(DateTimeFormatter formatter) {
            this.formatter = formatter;
        }

        public void setFormat(DateTimeFormatter dateFormat) {
            this.formatter = dateFormat;
        }

        @Override
        public void write(JsonWriter out, LocalDate date) throws IOException {
            if (date == null) {
                out.nullValue();
            } else {
                out.value(formatter.format(date));
            }
        }

        @Override
        public LocalDate read(JsonReader in) throws IOException {
            switch (in.peek()) {
                case NULL:
                    in.nextNull();
                    return null;
                default:
                    String date = in.nextString();
                    return LocalDate.parse(date, formatter);
            }
        }
    }

    public static void setOffsetDateTimeFormat(DateTimeFormatter dateFormat) {
        offsetDateTimeTypeAdapter.setFormat(dateFormat);
    }

    public static void setLocalDateFormat(DateTimeFormatter dateFormat) {
        localDateTypeAdapter.setFormat(dateFormat);
    }

    /**
     * Gson TypeAdapter for java.sql.Date type
     * If the dateFormat is null, a simple "yyyy-MM-dd" format will be used
     * (more efficient than SimpleDateFormat).
     */
    public static class SqlDateTypeAdapter extends TypeAdapter<java.sql.Date> {

        private DateFormat dateFormat;

        public SqlDateTypeAdapter() {}

        public SqlDateTypeAdapter(DateFormat dateFormat) {
            this.dateFormat = dateFormat;
        }

        public void setFormat(DateFormat dateFormat) {
            this.dateFormat = dateFormat;
        }

        @Override
        public void write(JsonWriter out, java.sql.Date date) throws IOException {
            if (date == null) {
                out.nullValue();
            } else {
                String value;
                if (dateFormat != null) {
                    value = dateFormat.format(date);
                } else {
                    value = date.toString();
                }
                out.value(value);
            }
        }

        @Override
        public java.sql.Date read(JsonReader in) throws IOException {
            switch (in.peek()) {
                case NULL:
                    in.nextNull();
                    return null;
                default:
                    String date = in.nextString();
                    try {
                        if (dateFormat != null) {
                            return new java.sql.Date(dateFormat.parse(date).getTime());
                        }
                        return new java.sql.Date(ISO8601Utils.parse(date, new ParsePosition(0)).getTime());
                    } catch (ParseException e) {
                        throw new JsonParseException(e);
                    }
            }
        }
    }

    /**
     * Gson TypeAdapter for java.util.Date type
     * If the dateFormat is null, ISO8601Utils will be used.
     */
    public static class DateTypeAdapter extends TypeAdapter<Date> {

        private DateFormat dateFormat;

        public DateTypeAdapter() {}

        public DateTypeAdapter(DateFormat dateFormat) {
            this.dateFormat = dateFormat;
        }

        public void setFormat(DateFormat dateFormat) {
            this.dateFormat = dateFormat;
        }

        @Override
        public void write(JsonWriter out, Date date) throws IOException {
            if (date == null) {
                out.nullValue();
            } else {
                String value;
                if (dateFormat != null) {
                    value = dateFormat.format(date);
                } else {
                    value = ISO8601Utils.format(date, true);
                }
                out.value(value);
            }
        }

        @Override
        public Date read(JsonReader in) throws IOException {
            try {
                switch (in.peek()) {
                    case NULL:
                        in.nextNull();
                        return null;
                    default:
                        String date = in.nextString();
                        try {
                            if (dateFormat != null) {
                                return dateFormat.parse(date);
                            }
                            return ISO8601Utils.parse(date, new ParsePosition(0));
                        } catch (ParseException e) {
                            throw new JsonParseException(e);
                        }
                }
            } catch (IllegalArgumentException e) {
                throw new JsonParseException(e);
            }
        }
    }

    public static void setDateFormat(DateFormat dateFormat) {
        dateTypeAdapter.setFormat(dateFormat);
    }

    public static void setSqlDateFormat(DateFormat dateFormat) {
        sqlDateTypeAdapter.setFormat(dateFormat);
    }
}



package org.myorker.canva.model;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;


import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.JsonElement;

import org.myorker.canva.JSON;

@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-10-04T18:50:05.995085500+05:30[Asia/Calcutta]", comments = "Generator version: 7.14.0")
public class MentionEventContent extends AbstractOpenApiSchema {
    private static final Logger log = Logger.getLogger(MentionEventContent.class.getName());

    public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
        @SuppressWarnings("unchecked")
        @Override
        public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
            if (!MentionEventContent.class.isAssignableFrom(type.getRawType())) {
                return null; // this class only serializes 'MentionEventContent' and its subtypes
            }
            final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
            final TypeAdapter<ThreadMentionEventContent> adapterThreadMentionEventContent = gson.getDelegateAdapter(this, TypeToken.get(ThreadMentionEventContent.class));
            final TypeAdapter<ReplyMentionEventContent> adapterReplyMentionEventContent = gson.getDelegateAdapter(this, TypeToken.get(ReplyMentionEventContent.class));

            return (TypeAdapter<T>) new TypeAdapter<MentionEventContent>() {
                @Override
                public void write(JsonWriter out, MentionEventContent value) throws IOException {
                    if (value == null || value.getActualInstance() == null) {
                        elementAdapter.write(out, null);
                        return;
                    }

                    // check if the actual instance is of the type `ThreadMentionEventContent`
                    if (value.getActualInstance() instanceof ThreadMentionEventContent) {
                        JsonElement element = adapterThreadMentionEventContent.toJsonTree((ThreadMentionEventContent)value.getActualInstance());
                        elementAdapter.write(out, element);
                        return;
                    }
                    // check if the actual instance is of the type `ReplyMentionEventContent`
                    if (value.getActualInstance() instanceof ReplyMentionEventContent) {
                        JsonElement element = adapterReplyMentionEventContent.toJsonTree((ReplyMentionEventContent)value.getActualInstance());
                        elementAdapter.write(out, element);
                        return;
                    }
                    throw new IOException("Failed to serialize as the type doesn't match oneOf schemas: ReplyMentionEventContent, ThreadMentionEventContent");
                }

                @Override
                public MentionEventContent read(JsonReader in) throws IOException {
                    Object deserialized = null;
                    JsonElement jsonElement = elementAdapter.read(in);

                    int match = 0;
                    ArrayList<String> errorMessages = new ArrayList<>();
                    TypeAdapter actualAdapter = elementAdapter;

                    // deserialize ThreadMentionEventContent
                    try {
                        // validate the JSON object to see if any exception is thrown
                        ThreadMentionEventContent.validateJsonElement(jsonElement);
                        actualAdapter = adapterThreadMentionEventContent;
                        match++;
                        log.log(Level.FINER, "Input data matches schema 'ThreadMentionEventContent'");
                    } catch (Exception e) {
                        // deserialization failed, continue
                        errorMessages.add(String.format("Deserialization for ThreadMentionEventContent failed with `%s`.", e.getMessage()));
                        log.log(Level.FINER, "Input data does not match schema 'ThreadMentionEventContent'", e);
                    }
                    // deserialize ReplyMentionEventContent
                    try {
                        // validate the JSON object to see if any exception is thrown
                        ReplyMentionEventContent.validateJsonElement(jsonElement);
                        actualAdapter = adapterReplyMentionEventContent;
                        match++;
                        log.log(Level.FINER, "Input data matches schema 'ReplyMentionEventContent'");
                    } catch (Exception e) {
                        // deserialization failed, continue
                        errorMessages.add(String.format("Deserialization for ReplyMentionEventContent failed with `%s`.", e.getMessage()));
                        log.log(Level.FINER, "Input data does not match schema 'ReplyMentionEventContent'", e);
                    }

                    if (match == 1) {
                        MentionEventContent ret = new MentionEventContent();
                        ret.setActualInstance(actualAdapter.fromJsonTree(jsonElement));
                        return ret;
                    }

                    throw new IOException(String.format("Failed deserialization for MentionEventContent: %d classes match result, expected 1. Detailed failure message for oneOf schemas: %s. JSON: %s", match, errorMessages, jsonElement.toString()));
                }
            }.nullSafe();
        }
    }

    // store a list of schema names defined in oneOf
    public static final Map<String, Class<?>> schemas = new HashMap<String, Class<?>>();

    public MentionEventContent() {
        super("oneOf", Boolean.FALSE);
    }

    public MentionEventContent(Object o) {
        super("oneOf", Boolean.FALSE);
        setActualInstance(o);
    }

    static {
        schemas.put("ThreadMentionEventContent", ThreadMentionEventContent.class);
        schemas.put("ReplyMentionEventContent", ReplyMentionEventContent.class);
    }

    @Override
    public Map<String, Class<?>> getSchemas() {
        return MentionEventContent.schemas;
    }

    /**
     * Set the instance that matches the oneOf child schema, check
     * the instance parameter is valid against the oneOf child schemas:
     * ReplyMentionEventContent, ThreadMentionEventContent
     *
     * It could be an instance of the 'oneOf' schemas.
     */
    @Override
    public void setActualInstance(Object instance) {
        if (instance instanceof ThreadMentionEventContent) {
            super.setActualInstance(instance);
            return;
        }

        if (instance instanceof ReplyMentionEventContent) {
            super.setActualInstance(instance);
            return;
        }

        throw new RuntimeException("Invalid instance type. Must be ReplyMentionEventContent, ThreadMentionEventContent");
    }

    /**
     * Get the actual instance, which can be the following:
     * ReplyMentionEventContent, ThreadMentionEventContent
     *
     * @return The actual instance (ReplyMentionEventContent, ThreadMentionEventContent)
     */
    @SuppressWarnings("unchecked")
    @Override
    public Object getActualInstance() {
        return super.getActualInstance();
    }

    /**
     * Get the actual instance of `ThreadMentionEventContent`. If the actual instance is not `ThreadMentionEventContent`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `ThreadMentionEventContent`
     * @throws ClassCastException if the instance is not `ThreadMentionEventContent`
     */
    public ThreadMentionEventContent getThreadMentionEventContent() throws ClassCastException {
        return (ThreadMentionEventContent)super.getActualInstance();
    }

    /**
     * Get the actual instance of `ReplyMentionEventContent`. If the actual instance is not `ReplyMentionEventContent`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `ReplyMentionEventContent`
     * @throws ClassCastException if the instance is not `ReplyMentionEventContent`
     */
    public ReplyMentionEventContent getReplyMentionEventContent() throws ClassCastException {
        return (ReplyMentionEventContent)super.getActualInstance();
    }

    /**
     * Validates the JSON Element and throws an exception if issues found
     *
     * @param jsonElement JSON Element
     * @throws IOException if the JSON Element is invalid with respect to MentionEventContent
     */
    public static void validateJsonElement(JsonElement jsonElement) throws IOException {
        // validate oneOf schemas one by one
        int validCount = 0;
        ArrayList<String> errorMessages = new ArrayList<>();
        // validate the json string with ThreadMentionEventContent
        try {
            ThreadMentionEventContent.validateJsonElement(jsonElement);
            validCount++;
        } catch (Exception e) {
            errorMessages.add(String.format("Deserialization for ThreadMentionEventContent failed with `%s`.", e.getMessage()));
            // continue to the next one
        }
        // validate the json string with ReplyMentionEventContent
        try {
            ReplyMentionEventContent.validateJsonElement(jsonElement);
            validCount++;
        } catch (Exception e) {
            errorMessages.add(String.format("Deserialization for ReplyMentionEventContent failed with `%s`.", e.getMessage()));
            // continue to the next one
        }
        if (validCount != 1) {
            throw new IOException(String.format("The JSON string is invalid for MentionEventContent with oneOf schemas: ReplyMentionEventContent, ThreadMentionEventContent. %d class(es) match the result, expected 1. Detailed failure message for oneOf schemas: %s. JSON: %s", validCount, errorMessages, jsonElement.toString()));
        }
    }

    /**
     * Create an instance of MentionEventContent given an JSON string
     *
     * @param jsonString JSON string
     * @return An instance of MentionEventContent
     * @throws IOException if the JSON string is invalid with respect to MentionEventContent
     */
    public static MentionEventContent fromJson(String jsonString) throws IOException {
        return JSON.getGson().fromJson(jsonString, MentionEventContent.class);
    }

    /**
     * Convert an instance of MentionEventContent to an JSON string
     *
     * @return JSON string
     */
    public String toJson() {
        return JSON.getGson().toJson(this);
    }
}


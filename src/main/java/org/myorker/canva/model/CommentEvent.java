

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
public class CommentEvent extends AbstractOpenApiSchema {
    private static final Logger log = Logger.getLogger(CommentEvent.class.getName());

    public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
        @SuppressWarnings("unchecked")
        @Override
        public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
            if (!CommentEvent.class.isAssignableFrom(type.getRawType())) {
                return null; // this class only serializes 'CommentEvent' and its subtypes
            }
            final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
            final TypeAdapter<NewCommentEvent> adapterNewCommentEvent = gson.getDelegateAdapter(this, TypeToken.get(NewCommentEvent.class));
            final TypeAdapter<AssignedCommentEvent> adapterAssignedCommentEvent = gson.getDelegateAdapter(this, TypeToken.get(AssignedCommentEvent.class));
            final TypeAdapter<ResolvedCommentEvent> adapterResolvedCommentEvent = gson.getDelegateAdapter(this, TypeToken.get(ResolvedCommentEvent.class));
            final TypeAdapter<ReplyCommentEvent> adapterReplyCommentEvent = gson.getDelegateAdapter(this, TypeToken.get(ReplyCommentEvent.class));
            final TypeAdapter<MentionCommentEvent> adapterMentionCommentEvent = gson.getDelegateAdapter(this, TypeToken.get(MentionCommentEvent.class));

            return (TypeAdapter<T>) new TypeAdapter<CommentEvent>() {
                @Override
                public void write(JsonWriter out, CommentEvent value) throws IOException {
                    if (value == null || value.getActualInstance() == null) {
                        elementAdapter.write(out, null);
                        return;
                    }

                    // check if the actual instance is of the type `NewCommentEvent`
                    if (value.getActualInstance() instanceof NewCommentEvent) {
                        JsonElement element = adapterNewCommentEvent.toJsonTree((NewCommentEvent)value.getActualInstance());
                        elementAdapter.write(out, element);
                        return;
                    }
                    // check if the actual instance is of the type `AssignedCommentEvent`
                    if (value.getActualInstance() instanceof AssignedCommentEvent) {
                        JsonElement element = adapterAssignedCommentEvent.toJsonTree((AssignedCommentEvent)value.getActualInstance());
                        elementAdapter.write(out, element);
                        return;
                    }
                    // check if the actual instance is of the type `ResolvedCommentEvent`
                    if (value.getActualInstance() instanceof ResolvedCommentEvent) {
                        JsonElement element = adapterResolvedCommentEvent.toJsonTree((ResolvedCommentEvent)value.getActualInstance());
                        elementAdapter.write(out, element);
                        return;
                    }
                    // check if the actual instance is of the type `ReplyCommentEvent`
                    if (value.getActualInstance() instanceof ReplyCommentEvent) {
                        JsonElement element = adapterReplyCommentEvent.toJsonTree((ReplyCommentEvent)value.getActualInstance());
                        elementAdapter.write(out, element);
                        return;
                    }
                    // check if the actual instance is of the type `MentionCommentEvent`
                    if (value.getActualInstance() instanceof MentionCommentEvent) {
                        JsonElement element = adapterMentionCommentEvent.toJsonTree((MentionCommentEvent)value.getActualInstance());
                        elementAdapter.write(out, element);
                        return;
                    }
                    throw new IOException("Failed to serialize as the type doesn't match oneOf schemas: AssignedCommentEvent, MentionCommentEvent, NewCommentEvent, ReplyCommentEvent, ResolvedCommentEvent");
                }

                @Override
                public CommentEvent read(JsonReader in) throws IOException {
                    Object deserialized = null;
                    JsonElement jsonElement = elementAdapter.read(in);

                    int match = 0;
                    ArrayList<String> errorMessages = new ArrayList<>();
                    TypeAdapter actualAdapter = elementAdapter;

                    // deserialize NewCommentEvent
                    try {
                        // validate the JSON object to see if any exception is thrown
                        NewCommentEvent.validateJsonElement(jsonElement);
                        actualAdapter = adapterNewCommentEvent;
                        match++;
                        log.log(Level.FINER, "Input data matches schema 'NewCommentEvent'");
                    } catch (Exception e) {
                        // deserialization failed, continue
                        errorMessages.add(String.format("Deserialization for NewCommentEvent failed with `%s`.", e.getMessage()));
                        log.log(Level.FINER, "Input data does not match schema 'NewCommentEvent'", e);
                    }
                    // deserialize AssignedCommentEvent
                    try {
                        // validate the JSON object to see if any exception is thrown
                        AssignedCommentEvent.validateJsonElement(jsonElement);
                        actualAdapter = adapterAssignedCommentEvent;
                        match++;
                        log.log(Level.FINER, "Input data matches schema 'AssignedCommentEvent'");
                    } catch (Exception e) {
                        // deserialization failed, continue
                        errorMessages.add(String.format("Deserialization for AssignedCommentEvent failed with `%s`.", e.getMessage()));
                        log.log(Level.FINER, "Input data does not match schema 'AssignedCommentEvent'", e);
                    }
                    // deserialize ResolvedCommentEvent
                    try {
                        // validate the JSON object to see if any exception is thrown
                        ResolvedCommentEvent.validateJsonElement(jsonElement);
                        actualAdapter = adapterResolvedCommentEvent;
                        match++;
                        log.log(Level.FINER, "Input data matches schema 'ResolvedCommentEvent'");
                    } catch (Exception e) {
                        // deserialization failed, continue
                        errorMessages.add(String.format("Deserialization for ResolvedCommentEvent failed with `%s`.", e.getMessage()));
                        log.log(Level.FINER, "Input data does not match schema 'ResolvedCommentEvent'", e);
                    }
                    // deserialize ReplyCommentEvent
                    try {
                        // validate the JSON object to see if any exception is thrown
                        ReplyCommentEvent.validateJsonElement(jsonElement);
                        actualAdapter = adapterReplyCommentEvent;
                        match++;
                        log.log(Level.FINER, "Input data matches schema 'ReplyCommentEvent'");
                    } catch (Exception e) {
                        // deserialization failed, continue
                        errorMessages.add(String.format("Deserialization for ReplyCommentEvent failed with `%s`.", e.getMessage()));
                        log.log(Level.FINER, "Input data does not match schema 'ReplyCommentEvent'", e);
                    }
                    // deserialize MentionCommentEvent
                    try {
                        // validate the JSON object to see if any exception is thrown
                        MentionCommentEvent.validateJsonElement(jsonElement);
                        actualAdapter = adapterMentionCommentEvent;
                        match++;
                        log.log(Level.FINER, "Input data matches schema 'MentionCommentEvent'");
                    } catch (Exception e) {
                        // deserialization failed, continue
                        errorMessages.add(String.format("Deserialization for MentionCommentEvent failed with `%s`.", e.getMessage()));
                        log.log(Level.FINER, "Input data does not match schema 'MentionCommentEvent'", e);
                    }

                    if (match == 1) {
                        CommentEvent ret = new CommentEvent();
                        ret.setActualInstance(actualAdapter.fromJsonTree(jsonElement));
                        return ret;
                    }

                    throw new IOException(String.format("Failed deserialization for CommentEvent: %d classes match result, expected 1. Detailed failure message for oneOf schemas: %s. JSON: %s", match, errorMessages, jsonElement.toString()));
                }
            }.nullSafe();
        }
    }

    // store a list of schema names defined in oneOf
    public static final Map<String, Class<?>> schemas = new HashMap<String, Class<?>>();

    public CommentEvent() {
        super("oneOf", Boolean.FALSE);
    }

    public CommentEvent(Object o) {
        super("oneOf", Boolean.FALSE);
        setActualInstance(o);
    }

    static {
        schemas.put("NewCommentEvent", NewCommentEvent.class);
        schemas.put("AssignedCommentEvent", AssignedCommentEvent.class);
        schemas.put("ResolvedCommentEvent", ResolvedCommentEvent.class);
        schemas.put("ReplyCommentEvent", ReplyCommentEvent.class);
        schemas.put("MentionCommentEvent", MentionCommentEvent.class);
    }

    @Override
    public Map<String, Class<?>> getSchemas() {
        return CommentEvent.schemas;
    }

    /**
     * Set the instance that matches the oneOf child schema, check
     * the instance parameter is valid against the oneOf child schemas:
     * AssignedCommentEvent, MentionCommentEvent, NewCommentEvent, ReplyCommentEvent, ResolvedCommentEvent
     *
     * It could be an instance of the 'oneOf' schemas.
     */
    @Override
    public void setActualInstance(Object instance) {
        if (instance instanceof NewCommentEvent) {
            super.setActualInstance(instance);
            return;
        }

        if (instance instanceof AssignedCommentEvent) {
            super.setActualInstance(instance);
            return;
        }

        if (instance instanceof ResolvedCommentEvent) {
            super.setActualInstance(instance);
            return;
        }

        if (instance instanceof ReplyCommentEvent) {
            super.setActualInstance(instance);
            return;
        }

        if (instance instanceof MentionCommentEvent) {
            super.setActualInstance(instance);
            return;
        }

        throw new RuntimeException("Invalid instance type. Must be AssignedCommentEvent, MentionCommentEvent, NewCommentEvent, ReplyCommentEvent, ResolvedCommentEvent");
    }

    /**
     * Get the actual instance, which can be the following:
     * AssignedCommentEvent, MentionCommentEvent, NewCommentEvent, ReplyCommentEvent, ResolvedCommentEvent
     *
     * @return The actual instance (AssignedCommentEvent, MentionCommentEvent, NewCommentEvent, ReplyCommentEvent, ResolvedCommentEvent)
     */
    @SuppressWarnings("unchecked")
    @Override
    public Object getActualInstance() {
        return super.getActualInstance();
    }

    /**
     * Get the actual instance of `NewCommentEvent`. If the actual instance is not `NewCommentEvent`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `NewCommentEvent`
     * @throws ClassCastException if the instance is not `NewCommentEvent`
     */
    public NewCommentEvent getNewCommentEvent() throws ClassCastException {
        return (NewCommentEvent)super.getActualInstance();
    }

    /**
     * Get the actual instance of `AssignedCommentEvent`. If the actual instance is not `AssignedCommentEvent`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `AssignedCommentEvent`
     * @throws ClassCastException if the instance is not `AssignedCommentEvent`
     */
    public AssignedCommentEvent getAssignedCommentEvent() throws ClassCastException {
        return (AssignedCommentEvent)super.getActualInstance();
    }

    /**
     * Get the actual instance of `ResolvedCommentEvent`. If the actual instance is not `ResolvedCommentEvent`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `ResolvedCommentEvent`
     * @throws ClassCastException if the instance is not `ResolvedCommentEvent`
     */
    public ResolvedCommentEvent getResolvedCommentEvent() throws ClassCastException {
        return (ResolvedCommentEvent)super.getActualInstance();
    }

    /**
     * Get the actual instance of `ReplyCommentEvent`. If the actual instance is not `ReplyCommentEvent`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `ReplyCommentEvent`
     * @throws ClassCastException if the instance is not `ReplyCommentEvent`
     */
    public ReplyCommentEvent getReplyCommentEvent() throws ClassCastException {
        return (ReplyCommentEvent)super.getActualInstance();
    }

    /**
     * Get the actual instance of `MentionCommentEvent`. If the actual instance is not `MentionCommentEvent`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `MentionCommentEvent`
     * @throws ClassCastException if the instance is not `MentionCommentEvent`
     */
    public MentionCommentEvent getMentionCommentEvent() throws ClassCastException {
        return (MentionCommentEvent)super.getActualInstance();
    }

    /**
     * Validates the JSON Element and throws an exception if issues found
     *
     * @param jsonElement JSON Element
     * @throws IOException if the JSON Element is invalid with respect to CommentEvent
     */
    public static void validateJsonElement(JsonElement jsonElement) throws IOException {
        // validate oneOf schemas one by one
        int validCount = 0;
        ArrayList<String> errorMessages = new ArrayList<>();
        // validate the json string with NewCommentEvent
        try {
            NewCommentEvent.validateJsonElement(jsonElement);
            validCount++;
        } catch (Exception e) {
            errorMessages.add(String.format("Deserialization for NewCommentEvent failed with `%s`.", e.getMessage()));
            // continue to the next one
        }
        // validate the json string with AssignedCommentEvent
        try {
            AssignedCommentEvent.validateJsonElement(jsonElement);
            validCount++;
        } catch (Exception e) {
            errorMessages.add(String.format("Deserialization for AssignedCommentEvent failed with `%s`.", e.getMessage()));
            // continue to the next one
        }
        // validate the json string with ResolvedCommentEvent
        try {
            ResolvedCommentEvent.validateJsonElement(jsonElement);
            validCount++;
        } catch (Exception e) {
            errorMessages.add(String.format("Deserialization for ResolvedCommentEvent failed with `%s`.", e.getMessage()));
            // continue to the next one
        }
        // validate the json string with ReplyCommentEvent
        try {
            ReplyCommentEvent.validateJsonElement(jsonElement);
            validCount++;
        } catch (Exception e) {
            errorMessages.add(String.format("Deserialization for ReplyCommentEvent failed with `%s`.", e.getMessage()));
            // continue to the next one
        }
        // validate the json string with MentionCommentEvent
        try {
            MentionCommentEvent.validateJsonElement(jsonElement);
            validCount++;
        } catch (Exception e) {
            errorMessages.add(String.format("Deserialization for MentionCommentEvent failed with `%s`.", e.getMessage()));
            // continue to the next one
        }
        if (validCount != 1) {
            throw new IOException(String.format("The JSON string is invalid for CommentEvent with oneOf schemas: AssignedCommentEvent, MentionCommentEvent, NewCommentEvent, ReplyCommentEvent, ResolvedCommentEvent. %d class(es) match the result, expected 1. Detailed failure message for oneOf schemas: %s. JSON: %s", validCount, errorMessages, jsonElement.toString()));
        }
    }

    /**
     * Create an instance of CommentEvent given an JSON string
     *
     * @param jsonString JSON string
     * @return An instance of CommentEvent
     * @throws IOException if the JSON string is invalid with respect to CommentEvent
     */
    public static CommentEvent fromJson(String jsonString) throws IOException {
        return JSON.getGson().fromJson(jsonString, CommentEvent.class);
    }

    /**
     * Convert an instance of CommentEvent to an JSON string
     *
     * @return JSON string
     */
    public String toJson() {
        return JSON.getGson().toJson(this);
    }
}


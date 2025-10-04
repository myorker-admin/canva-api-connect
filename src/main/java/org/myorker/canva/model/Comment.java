

package org.myorker.canva.model;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;


import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.ArrayList;

import com.google.gson.Gson;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.JsonElement;

import org.myorker.canva.JSON;

@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-10-04T18:50:05.995085500+05:30[Asia/Calcutta]", comments = "Generator version: 7.14.0")
public class Comment extends AbstractOpenApiSchema {
    private static final Logger log = Logger.getLogger(Comment.class.getName());

    public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
        @SuppressWarnings("unchecked")
        @Override
        public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
            if (!Comment.class.isAssignableFrom(type.getRawType())) {
                return null; // this class only serializes 'Comment' and its subtypes
            }
            final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
            final TypeAdapter<ParentComment> adapterParentComment = gson.getDelegateAdapter(this, TypeToken.get(ParentComment.class));
            final TypeAdapter<ReplyComment> adapterReplyComment = gson.getDelegateAdapter(this, TypeToken.get(ReplyComment.class));

            return (TypeAdapter<T>) new TypeAdapter<Comment>() {
                @Override
                public void write(JsonWriter out, Comment value) throws IOException {
                    if (value == null || value.getActualInstance() == null) {
                        elementAdapter.write(out, null);
                        return;
                    }

                    // check if the actual instance is of the type `ParentComment`
                    if (value.getActualInstance() instanceof ParentComment) {
                        JsonElement element = adapterParentComment.toJsonTree((ParentComment)value.getActualInstance());
                        elementAdapter.write(out, element);
                        return;
                    }
                    // check if the actual instance is of the type `ReplyComment`
                    if (value.getActualInstance() instanceof ReplyComment) {
                        JsonElement element = adapterReplyComment.toJsonTree((ReplyComment)value.getActualInstance());
                        elementAdapter.write(out, element);
                        return;
                    }
                    throw new IOException("Failed to serialize as the type doesn't match oneOf schemas: ParentComment, ReplyComment");
                }

                @Override
                public Comment read(JsonReader in) throws IOException {
                    Object deserialized = null;
                    JsonElement jsonElement = elementAdapter.read(in);

                    int match = 0;
                    ArrayList<String> errorMessages = new ArrayList<>();
                    TypeAdapter actualAdapter = elementAdapter;

                    // deserialize ParentComment
                    try {
                        // validate the JSON object to see if any exception is thrown
                        ParentComment.validateJsonElement(jsonElement);
                        actualAdapter = adapterParentComment;
                        match++;
                        log.log(Level.FINER, "Input data matches schema 'ParentComment'");
                    } catch (Exception e) {
                        // deserialization failed, continue
                        errorMessages.add(String.format("Deserialization for ParentComment failed with `%s`.", e.getMessage()));
                        log.log(Level.FINER, "Input data does not match schema 'ParentComment'", e);
                    }
                    // deserialize ReplyComment
                    try {
                        // validate the JSON object to see if any exception is thrown
                        ReplyComment.validateJsonElement(jsonElement);
                        actualAdapter = adapterReplyComment;
                        match++;
                        log.log(Level.FINER, "Input data matches schema 'ReplyComment'");
                    } catch (Exception e) {
                        // deserialization failed, continue
                        errorMessages.add(String.format("Deserialization for ReplyComment failed with `%s`.", e.getMessage()));
                        log.log(Level.FINER, "Input data does not match schema 'ReplyComment'", e);
                    }

                    if (match == 1) {
                        Comment ret = new Comment();
                        ret.setActualInstance(actualAdapter.fromJsonTree(jsonElement));
                        return ret;
                    }

                    throw new IOException(String.format("Failed deserialization for Comment: %d classes match result, expected 1. Detailed failure message for oneOf schemas: %s. JSON: %s", match, errorMessages, jsonElement.toString()));
                }
            }.nullSafe();
        }
    }

    // store a list of schema names defined in oneOf
    public static final Map<String, Class<?>> schemas = new HashMap<String, Class<?>>();

    public Comment() {
        super("oneOf", Boolean.FALSE);
    }

    public Comment(Object o) {
        super("oneOf", Boolean.FALSE);
        setActualInstance(o);
    }

    static {
        schemas.put("ParentComment", ParentComment.class);
        schemas.put("ReplyComment", ReplyComment.class);
    }

    @Override
    public Map<String, Class<?>> getSchemas() {
        return Comment.schemas;
    }

    /**
     * Set the instance that matches the oneOf child schema, check
     * the instance parameter is valid against the oneOf child schemas:
     * ParentComment, ReplyComment
     *
     * It could be an instance of the 'oneOf' schemas.
     */
    @Override
    public void setActualInstance(Object instance) {
        if (instance instanceof ParentComment) {
            super.setActualInstance(instance);
            return;
        }

        if (instance instanceof ReplyComment) {
            super.setActualInstance(instance);
            return;
        }

        throw new RuntimeException("Invalid instance type. Must be ParentComment, ReplyComment");
    }

    /**
     * Get the actual instance, which can be the following:
     * ParentComment, ReplyComment
     *
     * @return The actual instance (ParentComment, ReplyComment)
     */
    @SuppressWarnings("unchecked")
    @Override
    public Object getActualInstance() {
        return super.getActualInstance();
    }

    /**
     * Get the actual instance of `ParentComment`. If the actual instance is not `ParentComment`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `ParentComment`
     * @throws ClassCastException if the instance is not `ParentComment`
     */
    public ParentComment getParentComment() throws ClassCastException {
        return (ParentComment)super.getActualInstance();
    }

    /**
     * Get the actual instance of `ReplyComment`. If the actual instance is not `ReplyComment`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `ReplyComment`
     * @throws ClassCastException if the instance is not `ReplyComment`
     */
    public ReplyComment getReplyComment() throws ClassCastException {
        return (ReplyComment)super.getActualInstance();
    }

    /**
     * Validates the JSON Element and throws an exception if issues found
     *
     * @param jsonElement JSON Element
     * @throws IOException if the JSON Element is invalid with respect to Comment
     */
    public static void validateJsonElement(JsonElement jsonElement) throws IOException {
        // validate oneOf schemas one by one
        int validCount = 0;
        ArrayList<String> errorMessages = new ArrayList<>();
        // validate the json string with ParentComment
        try {
            ParentComment.validateJsonElement(jsonElement);
            validCount++;
        } catch (Exception e) {
            errorMessages.add(String.format("Deserialization for ParentComment failed with `%s`.", e.getMessage()));
            // continue to the next one
        }
        // validate the json string with ReplyComment
        try {
            ReplyComment.validateJsonElement(jsonElement);
            validCount++;
        } catch (Exception e) {
            errorMessages.add(String.format("Deserialization for ReplyComment failed with `%s`.", e.getMessage()));
            // continue to the next one
        }
        if (validCount != 1) {
            throw new IOException(String.format("The JSON string is invalid for Comment with oneOf schemas: ParentComment, ReplyComment. %d class(es) match the result, expected 1. Detailed failure message for oneOf schemas: %s. JSON: %s", validCount, errorMessages, jsonElement.toString()));
        }
    }

    /**
     * Create an instance of Comment given an JSON string
     *
     * @param jsonString JSON string
     * @return An instance of Comment
     * @throws IOException if the JSON string is invalid with respect to Comment
     */
    public static Comment fromJson(String jsonString) throws IOException {
        return JSON.getGson().fromJson(jsonString, Comment.class);
    }

    /**
     * Convert an instance of Comment to an JSON string
     *
     * @return JSON string
     */
    public String toJson() {
        return JSON.getGson().toJson(this);
    }
}


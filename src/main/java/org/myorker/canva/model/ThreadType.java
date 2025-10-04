

package org.myorker.canva.model;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;


import java.util.logging.Level;
import java.util.logging.Logger;

import com.google.gson.Gson;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.JsonElement;

import org.myorker.canva.JSON;

@javax.annotation.Generated(value = "org.openapitools.codegen.languages.JavaClientCodegen", date = "2025-10-04T18:50:05.995085500+05:30[Asia/Calcutta]", comments = "Generator version: 7.14.0")
public class ThreadType extends AbstractOpenApiSchema {
    private static final Logger log = Logger.getLogger(ThreadType.class.getName());

    public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
        @SuppressWarnings("unchecked")
        @Override
        public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
            if (!ThreadType.class.isAssignableFrom(type.getRawType())) {
                return null; // this class only serializes 'ThreadType' and its subtypes
            }
            final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
            final TypeAdapter<CommentThreadType> adapterCommentThreadType = gson.getDelegateAdapter(this, TypeToken.get(CommentThreadType.class));
            final TypeAdapter<SuggestionThreadType> adapterSuggestionThreadType = gson.getDelegateAdapter(this, TypeToken.get(SuggestionThreadType.class));

            return (TypeAdapter<T>) new TypeAdapter<ThreadType>() {
                @Override
                public void write(JsonWriter out, ThreadType value) throws IOException {
                    if (value == null || value.getActualInstance() == null) {
                        elementAdapter.write(out, null);
                        return;
                    }

                    // check if the actual instance is of the type `CommentThreadType`
                    if (value.getActualInstance() instanceof CommentThreadType) {
                        JsonElement element = adapterCommentThreadType.toJsonTree((CommentThreadType)value.getActualInstance());
                        elementAdapter.write(out, element);
                        return;
                    }
                    // check if the actual instance is of the type `SuggestionThreadType`
                    if (value.getActualInstance() instanceof SuggestionThreadType) {
                        JsonElement element = adapterSuggestionThreadType.toJsonTree((SuggestionThreadType)value.getActualInstance());
                        elementAdapter.write(out, element);
                        return;
                    }
                    throw new IOException("Failed to serialize as the type doesn't match oneOf schemas: CommentThreadType, SuggestionThreadType");
                }

                @Override
                public ThreadType read(JsonReader in) throws IOException {
                    Object deserialized = null;
                    JsonElement jsonElement = elementAdapter.read(in);

                    int match = 0;
                    ArrayList<String> errorMessages = new ArrayList<>();
                    TypeAdapter actualAdapter = elementAdapter;

                    // deserialize CommentThreadType
                    try {
                        // validate the JSON object to see if any exception is thrown
                        CommentThreadType.validateJsonElement(jsonElement);
                        actualAdapter = adapterCommentThreadType;
                        match++;
                        log.log(Level.FINER, "Input data matches schema 'CommentThreadType'");
                    } catch (Exception e) {
                        // deserialization failed, continue
                        errorMessages.add(String.format("Deserialization for CommentThreadType failed with `%s`.", e.getMessage()));
                        log.log(Level.FINER, "Input data does not match schema 'CommentThreadType'", e);
                    }
                    // deserialize SuggestionThreadType
                    try {
                        // validate the JSON object to see if any exception is thrown
                        SuggestionThreadType.validateJsonElement(jsonElement);
                        actualAdapter = adapterSuggestionThreadType;
                        match++;
                        log.log(Level.FINER, "Input data matches schema 'SuggestionThreadType'");
                    } catch (Exception e) {
                        // deserialization failed, continue
                        errorMessages.add(String.format("Deserialization for SuggestionThreadType failed with `%s`.", e.getMessage()));
                        log.log(Level.FINER, "Input data does not match schema 'SuggestionThreadType'", e);
                    }

                    if (match == 1) {
                        ThreadType ret = new ThreadType();
                        ret.setActualInstance(actualAdapter.fromJsonTree(jsonElement));
                        return ret;
                    }

                    throw new IOException(String.format("Failed deserialization for ThreadType: %d classes match result, expected 1. Detailed failure message for oneOf schemas: %s. JSON: %s", match, errorMessages, jsonElement.toString()));
                }
            }.nullSafe();
        }
    }

    // store a list of schema names defined in oneOf
    public static final Map<String, Class<?>> schemas = new HashMap<String, Class<?>>();

    public ThreadType() {
        super("oneOf", Boolean.FALSE);
    }

    public ThreadType(Object o) {
        super("oneOf", Boolean.FALSE);
        setActualInstance(o);
    }

    static {
        schemas.put("CommentThreadType", CommentThreadType.class);
        schemas.put("SuggestionThreadType", SuggestionThreadType.class);
    }

    @Override
    public Map<String, Class<?>> getSchemas() {
        return ThreadType.schemas;
    }

    /**
     * Set the instance that matches the oneOf child schema, check
     * the instance parameter is valid against the oneOf child schemas:
     * CommentThreadType, SuggestionThreadType
     *
     * It could be an instance of the 'oneOf' schemas.
     */
    @Override
    public void setActualInstance(Object instance) {
        if (instance instanceof CommentThreadType) {
            super.setActualInstance(instance);
            return;
        }

        if (instance instanceof SuggestionThreadType) {
            super.setActualInstance(instance);
            return;
        }

        throw new RuntimeException("Invalid instance type. Must be CommentThreadType, SuggestionThreadType");
    }

    /**
     * Get the actual instance, which can be the following:
     * CommentThreadType, SuggestionThreadType
     *
     * @return The actual instance (CommentThreadType, SuggestionThreadType)
     */
    @SuppressWarnings("unchecked")
    @Override
    public Object getActualInstance() {
        return super.getActualInstance();
    }

    /**
     * Get the actual instance of `CommentThreadType`. If the actual instance is not `CommentThreadType`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `CommentThreadType`
     * @throws ClassCastException if the instance is not `CommentThreadType`
     */
    public CommentThreadType getCommentThreadType() throws ClassCastException {
        return (CommentThreadType)super.getActualInstance();
    }

    /**
     * Get the actual instance of `SuggestionThreadType`. If the actual instance is not `SuggestionThreadType`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `SuggestionThreadType`
     * @throws ClassCastException if the instance is not `SuggestionThreadType`
     */
    public SuggestionThreadType getSuggestionThreadType() throws ClassCastException {
        return (SuggestionThreadType)super.getActualInstance();
    }

    /**
     * Validates the JSON Element and throws an exception if issues found
     *
     * @param jsonElement JSON Element
     * @throws IOException if the JSON Element is invalid with respect to ThreadType
     */
    public static void validateJsonElement(JsonElement jsonElement) throws IOException {
        // validate oneOf schemas one by one
        int validCount = 0;
        ArrayList<String> errorMessages = new ArrayList<>();
        // validate the json string with CommentThreadType
        try {
            CommentThreadType.validateJsonElement(jsonElement);
            validCount++;
        } catch (Exception e) {
            errorMessages.add(String.format("Deserialization for CommentThreadType failed with `%s`.", e.getMessage()));
            // continue to the next one
        }
        // validate the json string with SuggestionThreadType
        try {
            SuggestionThreadType.validateJsonElement(jsonElement);
            validCount++;
        } catch (Exception e) {
            errorMessages.add(String.format("Deserialization for SuggestionThreadType failed with `%s`.", e.getMessage()));
            // continue to the next one
        }
        if (validCount != 1) {
            throw new IOException(String.format("The JSON string is invalid for ThreadType with oneOf schemas: CommentThreadType, SuggestionThreadType. %d class(es) match the result, expected 1. Detailed failure message for oneOf schemas: %s. JSON: %s", validCount, errorMessages, jsonElement.toString()));
        }
    }

    /**
     * Create an instance of ThreadType given an JSON string
     *
     * @param jsonString JSON string
     * @return An instance of ThreadType
     * @throws IOException if the JSON string is invalid with respect to ThreadType
     */
    public static ThreadType fromJson(String jsonString) throws IOException {
        return JSON.getGson().fromJson(jsonString, ThreadType.class);
    }

    /**
     * Convert an instance of ThreadType to an JSON string
     *
     * @return JSON string
     */
    public String toJson() {
        return JSON.getGson().toJson(this);
    }
}


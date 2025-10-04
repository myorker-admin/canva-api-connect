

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
public class SuggestionEventType extends AbstractOpenApiSchema {
    private static final Logger log = Logger.getLogger(SuggestionEventType.class.getName());

    public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
        @SuppressWarnings("unchecked")
        @Override
        public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
            if (!SuggestionEventType.class.isAssignableFrom(type.getRawType())) {
                return null; // this class only serializes 'SuggestionEventType' and its subtypes
            }
            final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
            final TypeAdapter<NewSuggestionEventType> adapterNewSuggestionEventType = gson.getDelegateAdapter(this, TypeToken.get(NewSuggestionEventType.class));
            final TypeAdapter<AcceptedSuggestionEventType> adapterAcceptedSuggestionEventType = gson.getDelegateAdapter(this, TypeToken.get(AcceptedSuggestionEventType.class));
            final TypeAdapter<RejectedSuggestionEventType> adapterRejectedSuggestionEventType = gson.getDelegateAdapter(this, TypeToken.get(RejectedSuggestionEventType.class));
            final TypeAdapter<ReplySuggestionEventType> adapterReplySuggestionEventType = gson.getDelegateAdapter(this, TypeToken.get(ReplySuggestionEventType.class));
            final TypeAdapter<MentionSuggestionEventType> adapterMentionSuggestionEventType = gson.getDelegateAdapter(this, TypeToken.get(MentionSuggestionEventType.class));

            return (TypeAdapter<T>) new TypeAdapter<SuggestionEventType>() {
                @Override
                public void write(JsonWriter out, SuggestionEventType value) throws IOException {
                    if (value == null || value.getActualInstance() == null) {
                        elementAdapter.write(out, null);
                        return;
                    }

                    // check if the actual instance is of the type `NewSuggestionEventType`
                    if (value.getActualInstance() instanceof NewSuggestionEventType) {
                        JsonElement element = adapterNewSuggestionEventType.toJsonTree((NewSuggestionEventType)value.getActualInstance());
                        elementAdapter.write(out, element);
                        return;
                    }
                    // check if the actual instance is of the type `AcceptedSuggestionEventType`
                    if (value.getActualInstance() instanceof AcceptedSuggestionEventType) {
                        JsonElement element = adapterAcceptedSuggestionEventType.toJsonTree((AcceptedSuggestionEventType)value.getActualInstance());
                        elementAdapter.write(out, element);
                        return;
                    }
                    // check if the actual instance is of the type `RejectedSuggestionEventType`
                    if (value.getActualInstance() instanceof RejectedSuggestionEventType) {
                        JsonElement element = adapterRejectedSuggestionEventType.toJsonTree((RejectedSuggestionEventType)value.getActualInstance());
                        elementAdapter.write(out, element);
                        return;
                    }
                    // check if the actual instance is of the type `ReplySuggestionEventType`
                    if (value.getActualInstance() instanceof ReplySuggestionEventType) {
                        JsonElement element = adapterReplySuggestionEventType.toJsonTree((ReplySuggestionEventType)value.getActualInstance());
                        elementAdapter.write(out, element);
                        return;
                    }
                    // check if the actual instance is of the type `MentionSuggestionEventType`
                    if (value.getActualInstance() instanceof MentionSuggestionEventType) {
                        JsonElement element = adapterMentionSuggestionEventType.toJsonTree((MentionSuggestionEventType)value.getActualInstance());
                        elementAdapter.write(out, element);
                        return;
                    }
                    throw new IOException("Failed to serialize as the type doesn't match oneOf schemas: AcceptedSuggestionEventType, MentionSuggestionEventType, NewSuggestionEventType, RejectedSuggestionEventType, ReplySuggestionEventType");
                }

                @Override
                public SuggestionEventType read(JsonReader in) throws IOException {
                    Object deserialized = null;
                    JsonElement jsonElement = elementAdapter.read(in);

                    int match = 0;
                    ArrayList<String> errorMessages = new ArrayList<>();
                    TypeAdapter actualAdapter = elementAdapter;

                    // deserialize NewSuggestionEventType
                    try {
                        // validate the JSON object to see if any exception is thrown
                        NewSuggestionEventType.validateJsonElement(jsonElement);
                        actualAdapter = adapterNewSuggestionEventType;
                        match++;
                        log.log(Level.FINER, "Input data matches schema 'NewSuggestionEventType'");
                    } catch (Exception e) {
                        // deserialization failed, continue
                        errorMessages.add(String.format("Deserialization for NewSuggestionEventType failed with `%s`.", e.getMessage()));
                        log.log(Level.FINER, "Input data does not match schema 'NewSuggestionEventType'", e);
                    }
                    // deserialize AcceptedSuggestionEventType
                    try {
                        // validate the JSON object to see if any exception is thrown
                        AcceptedSuggestionEventType.validateJsonElement(jsonElement);
                        actualAdapter = adapterAcceptedSuggestionEventType;
                        match++;
                        log.log(Level.FINER, "Input data matches schema 'AcceptedSuggestionEventType'");
                    } catch (Exception e) {
                        // deserialization failed, continue
                        errorMessages.add(String.format("Deserialization for AcceptedSuggestionEventType failed with `%s`.", e.getMessage()));
                        log.log(Level.FINER, "Input data does not match schema 'AcceptedSuggestionEventType'", e);
                    }
                    // deserialize RejectedSuggestionEventType
                    try {
                        // validate the JSON object to see if any exception is thrown
                        RejectedSuggestionEventType.validateJsonElement(jsonElement);
                        actualAdapter = adapterRejectedSuggestionEventType;
                        match++;
                        log.log(Level.FINER, "Input data matches schema 'RejectedSuggestionEventType'");
                    } catch (Exception e) {
                        // deserialization failed, continue
                        errorMessages.add(String.format("Deserialization for RejectedSuggestionEventType failed with `%s`.", e.getMessage()));
                        log.log(Level.FINER, "Input data does not match schema 'RejectedSuggestionEventType'", e);
                    }
                    // deserialize ReplySuggestionEventType
                    try {
                        // validate the JSON object to see if any exception is thrown
                        ReplySuggestionEventType.validateJsonElement(jsonElement);
                        actualAdapter = adapterReplySuggestionEventType;
                        match++;
                        log.log(Level.FINER, "Input data matches schema 'ReplySuggestionEventType'");
                    } catch (Exception e) {
                        // deserialization failed, continue
                        errorMessages.add(String.format("Deserialization for ReplySuggestionEventType failed with `%s`.", e.getMessage()));
                        log.log(Level.FINER, "Input data does not match schema 'ReplySuggestionEventType'", e);
                    }
                    // deserialize MentionSuggestionEventType
                    try {
                        // validate the JSON object to see if any exception is thrown
                        MentionSuggestionEventType.validateJsonElement(jsonElement);
                        actualAdapter = adapterMentionSuggestionEventType;
                        match++;
                        log.log(Level.FINER, "Input data matches schema 'MentionSuggestionEventType'");
                    } catch (Exception e) {
                        // deserialization failed, continue
                        errorMessages.add(String.format("Deserialization for MentionSuggestionEventType failed with `%s`.", e.getMessage()));
                        log.log(Level.FINER, "Input data does not match schema 'MentionSuggestionEventType'", e);
                    }

                    if (match == 1) {
                        SuggestionEventType ret = new SuggestionEventType();
                        ret.setActualInstance(actualAdapter.fromJsonTree(jsonElement));
                        return ret;
                    }

                    throw new IOException(String.format("Failed deserialization for SuggestionEventType: %d classes match result, expected 1. Detailed failure message for oneOf schemas: %s. JSON: %s", match, errorMessages, jsonElement.toString()));
                }
            }.nullSafe();
        }
    }

    // store a list of schema names defined in oneOf
    public static final Map<String, Class<?>> schemas = new HashMap<String, Class<?>>();

    public SuggestionEventType() {
        super("oneOf", Boolean.FALSE);
    }

    public SuggestionEventType(Object o) {
        super("oneOf", Boolean.FALSE);
        setActualInstance(o);
    }

    static {
        schemas.put("NewSuggestionEventType", NewSuggestionEventType.class);
        schemas.put("AcceptedSuggestionEventType", AcceptedSuggestionEventType.class);
        schemas.put("RejectedSuggestionEventType", RejectedSuggestionEventType.class);
        schemas.put("ReplySuggestionEventType", ReplySuggestionEventType.class);
        schemas.put("MentionSuggestionEventType", MentionSuggestionEventType.class);
    }

    @Override
    public Map<String, Class<?>> getSchemas() {
        return SuggestionEventType.schemas;
    }

    /**
     * Set the instance that matches the oneOf child schema, check
     * the instance parameter is valid against the oneOf child schemas:
     * AcceptedSuggestionEventType, MentionSuggestionEventType, NewSuggestionEventType, RejectedSuggestionEventType, ReplySuggestionEventType
     *
     * It could be an instance of the 'oneOf' schemas.
     */
    @Override
    public void setActualInstance(Object instance) {
        if (instance instanceof NewSuggestionEventType) {
            super.setActualInstance(instance);
            return;
        }

        if (instance instanceof AcceptedSuggestionEventType) {
            super.setActualInstance(instance);
            return;
        }

        if (instance instanceof RejectedSuggestionEventType) {
            super.setActualInstance(instance);
            return;
        }

        if (instance instanceof ReplySuggestionEventType) {
            super.setActualInstance(instance);
            return;
        }

        if (instance instanceof MentionSuggestionEventType) {
            super.setActualInstance(instance);
            return;
        }

        throw new RuntimeException("Invalid instance type. Must be AcceptedSuggestionEventType, MentionSuggestionEventType, NewSuggestionEventType, RejectedSuggestionEventType, ReplySuggestionEventType");
    }

    /**
     * Get the actual instance, which can be the following:
     * AcceptedSuggestionEventType, MentionSuggestionEventType, NewSuggestionEventType, RejectedSuggestionEventType, ReplySuggestionEventType
     *
     * @return The actual instance (AcceptedSuggestionEventType, MentionSuggestionEventType, NewSuggestionEventType, RejectedSuggestionEventType, ReplySuggestionEventType)
     */
    @SuppressWarnings("unchecked")
    @Override
    public Object getActualInstance() {
        return super.getActualInstance();
    }

    /**
     * Get the actual instance of `NewSuggestionEventType`. If the actual instance is not `NewSuggestionEventType`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `NewSuggestionEventType`
     * @throws ClassCastException if the instance is not `NewSuggestionEventType`
     */
    public NewSuggestionEventType getNewSuggestionEventType() throws ClassCastException {
        return (NewSuggestionEventType)super.getActualInstance();
    }

    /**
     * Get the actual instance of `AcceptedSuggestionEventType`. If the actual instance is not `AcceptedSuggestionEventType`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `AcceptedSuggestionEventType`
     * @throws ClassCastException if the instance is not `AcceptedSuggestionEventType`
     */
    public AcceptedSuggestionEventType getAcceptedSuggestionEventType() throws ClassCastException {
        return (AcceptedSuggestionEventType)super.getActualInstance();
    }

    /**
     * Get the actual instance of `RejectedSuggestionEventType`. If the actual instance is not `RejectedSuggestionEventType`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `RejectedSuggestionEventType`
     * @throws ClassCastException if the instance is not `RejectedSuggestionEventType`
     */
    public RejectedSuggestionEventType getRejectedSuggestionEventType() throws ClassCastException {
        return (RejectedSuggestionEventType)super.getActualInstance();
    }

    /**
     * Get the actual instance of `ReplySuggestionEventType`. If the actual instance is not `ReplySuggestionEventType`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `ReplySuggestionEventType`
     * @throws ClassCastException if the instance is not `ReplySuggestionEventType`
     */
    public ReplySuggestionEventType getReplySuggestionEventType() throws ClassCastException {
        return (ReplySuggestionEventType)super.getActualInstance();
    }

    /**
     * Get the actual instance of `MentionSuggestionEventType`. If the actual instance is not `MentionSuggestionEventType`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `MentionSuggestionEventType`
     * @throws ClassCastException if the instance is not `MentionSuggestionEventType`
     */
    public MentionSuggestionEventType getMentionSuggestionEventType() throws ClassCastException {
        return (MentionSuggestionEventType)super.getActualInstance();
    }

    /**
     * Validates the JSON Element and throws an exception if issues found
     *
     * @param jsonElement JSON Element
     * @throws IOException if the JSON Element is invalid with respect to SuggestionEventType
     */
    public static void validateJsonElement(JsonElement jsonElement) throws IOException {
        // validate oneOf schemas one by one
        int validCount = 0;
        ArrayList<String> errorMessages = new ArrayList<>();
        // validate the json string with NewSuggestionEventType
        try {
            NewSuggestionEventType.validateJsonElement(jsonElement);
            validCount++;
        } catch (Exception e) {
            errorMessages.add(String.format("Deserialization for NewSuggestionEventType failed with `%s`.", e.getMessage()));
            // continue to the next one
        }
        // validate the json string with AcceptedSuggestionEventType
        try {
            AcceptedSuggestionEventType.validateJsonElement(jsonElement);
            validCount++;
        } catch (Exception e) {
            errorMessages.add(String.format("Deserialization for AcceptedSuggestionEventType failed with `%s`.", e.getMessage()));
            // continue to the next one
        }
        // validate the json string with RejectedSuggestionEventType
        try {
            RejectedSuggestionEventType.validateJsonElement(jsonElement);
            validCount++;
        } catch (Exception e) {
            errorMessages.add(String.format("Deserialization for RejectedSuggestionEventType failed with `%s`.", e.getMessage()));
            // continue to the next one
        }
        // validate the json string with ReplySuggestionEventType
        try {
            ReplySuggestionEventType.validateJsonElement(jsonElement);
            validCount++;
        } catch (Exception e) {
            errorMessages.add(String.format("Deserialization for ReplySuggestionEventType failed with `%s`.", e.getMessage()));
            // continue to the next one
        }
        // validate the json string with MentionSuggestionEventType
        try {
            MentionSuggestionEventType.validateJsonElement(jsonElement);
            validCount++;
        } catch (Exception e) {
            errorMessages.add(String.format("Deserialization for MentionSuggestionEventType failed with `%s`.", e.getMessage()));
            // continue to the next one
        }
        if (validCount != 1) {
            throw new IOException(String.format("The JSON string is invalid for SuggestionEventType with oneOf schemas: AcceptedSuggestionEventType, MentionSuggestionEventType, NewSuggestionEventType, RejectedSuggestionEventType, ReplySuggestionEventType. %d class(es) match the result, expected 1. Detailed failure message for oneOf schemas: %s. JSON: %s", validCount, errorMessages, jsonElement.toString()));
        }
    }

    /**
     * Create an instance of SuggestionEventType given an JSON string
     *
     * @param jsonString JSON string
     * @return An instance of SuggestionEventType
     * @throws IOException if the JSON string is invalid with respect to SuggestionEventType
     */
    public static SuggestionEventType fromJson(String jsonString) throws IOException {
        return JSON.getGson().fromJson(jsonString, SuggestionEventType.class);
    }

    /**
     * Convert an instance of SuggestionEventType to an JSON string
     *
     * @return JSON string
     */
    public String toJson() {
        return JSON.getGson().toJson(this);
    }
}


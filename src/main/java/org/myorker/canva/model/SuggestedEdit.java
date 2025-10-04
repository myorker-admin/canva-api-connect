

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
public class SuggestedEdit extends AbstractOpenApiSchema {
    private static final Logger log = Logger.getLogger(SuggestedEdit.class.getName());

    public static class CustomTypeAdapterFactory implements TypeAdapterFactory {
        @SuppressWarnings("unchecked")
        @Override
        public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
            if (!SuggestedEdit.class.isAssignableFrom(type.getRawType())) {
                return null; // this class only serializes 'SuggestedEdit' and its subtypes
            }
            final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
            final TypeAdapter<AddSuggestedEdit> adapterAddSuggestedEdit = gson.getDelegateAdapter(this, TypeToken.get(AddSuggestedEdit.class));
            final TypeAdapter<DeleteSuggestedEdit> adapterDeleteSuggestedEdit = gson.getDelegateAdapter(this, TypeToken.get(DeleteSuggestedEdit.class));
            final TypeAdapter<FormatSuggestedEdit> adapterFormatSuggestedEdit = gson.getDelegateAdapter(this, TypeToken.get(FormatSuggestedEdit.class));

            return (TypeAdapter<T>) new TypeAdapter<SuggestedEdit>() {
                @Override
                public void write(JsonWriter out, SuggestedEdit value) throws IOException {
                    if (value == null || value.getActualInstance() == null) {
                        elementAdapter.write(out, null);
                        return;
                    }

                    // check if the actual instance is of the type `AddSuggestedEdit`
                    if (value.getActualInstance() instanceof AddSuggestedEdit) {
                        JsonElement element = adapterAddSuggestedEdit.toJsonTree((AddSuggestedEdit)value.getActualInstance());
                        elementAdapter.write(out, element);
                        return;
                    }
                    // check if the actual instance is of the type `DeleteSuggestedEdit`
                    if (value.getActualInstance() instanceof DeleteSuggestedEdit) {
                        JsonElement element = adapterDeleteSuggestedEdit.toJsonTree((DeleteSuggestedEdit)value.getActualInstance());
                        elementAdapter.write(out, element);
                        return;
                    }
                    // check if the actual instance is of the type `FormatSuggestedEdit`
                    if (value.getActualInstance() instanceof FormatSuggestedEdit) {
                        JsonElement element = adapterFormatSuggestedEdit.toJsonTree((FormatSuggestedEdit)value.getActualInstance());
                        elementAdapter.write(out, element);
                        return;
                    }
                    throw new IOException("Failed to serialize as the type doesn't match oneOf schemas: AddSuggestedEdit, DeleteSuggestedEdit, FormatSuggestedEdit");
                }

                @Override
                public SuggestedEdit read(JsonReader in) throws IOException {
                    Object deserialized = null;
                    JsonElement jsonElement = elementAdapter.read(in);

                    int match = 0;
                    ArrayList<String> errorMessages = new ArrayList<>();
                    TypeAdapter actualAdapter = elementAdapter;

                    // deserialize AddSuggestedEdit
                    try {
                        // validate the JSON object to see if any exception is thrown
                        AddSuggestedEdit.validateJsonElement(jsonElement);
                        actualAdapter = adapterAddSuggestedEdit;
                        match++;
                        log.log(Level.FINER, "Input data matches schema 'AddSuggestedEdit'");
                    } catch (Exception e) {
                        // deserialization failed, continue
                        errorMessages.add(String.format("Deserialization for AddSuggestedEdit failed with `%s`.", e.getMessage()));
                        log.log(Level.FINER, "Input data does not match schema 'AddSuggestedEdit'", e);
                    }
                    // deserialize DeleteSuggestedEdit
                    try {
                        // validate the JSON object to see if any exception is thrown
                        DeleteSuggestedEdit.validateJsonElement(jsonElement);
                        actualAdapter = adapterDeleteSuggestedEdit;
                        match++;
                        log.log(Level.FINER, "Input data matches schema 'DeleteSuggestedEdit'");
                    } catch (Exception e) {
                        // deserialization failed, continue
                        errorMessages.add(String.format("Deserialization for DeleteSuggestedEdit failed with `%s`.", e.getMessage()));
                        log.log(Level.FINER, "Input data does not match schema 'DeleteSuggestedEdit'", e);
                    }
                    // deserialize FormatSuggestedEdit
                    try {
                        // validate the JSON object to see if any exception is thrown
                        FormatSuggestedEdit.validateJsonElement(jsonElement);
                        actualAdapter = adapterFormatSuggestedEdit;
                        match++;
                        log.log(Level.FINER, "Input data matches schema 'FormatSuggestedEdit'");
                    } catch (Exception e) {
                        // deserialization failed, continue
                        errorMessages.add(String.format("Deserialization for FormatSuggestedEdit failed with `%s`.", e.getMessage()));
                        log.log(Level.FINER, "Input data does not match schema 'FormatSuggestedEdit'", e);
                    }

                    if (match == 1) {
                        SuggestedEdit ret = new SuggestedEdit();
                        ret.setActualInstance(actualAdapter.fromJsonTree(jsonElement));
                        return ret;
                    }

                    throw new IOException(String.format("Failed deserialization for SuggestedEdit: %d classes match result, expected 1. Detailed failure message for oneOf schemas: %s. JSON: %s", match, errorMessages, jsonElement.toString()));
                }
            }.nullSafe();
        }
    }

    // store a list of schema names defined in oneOf
    public static final Map<String, Class<?>> schemas = new HashMap<String, Class<?>>();

    public SuggestedEdit() {
        super("oneOf", Boolean.FALSE);
    }

    public SuggestedEdit(Object o) {
        super("oneOf", Boolean.FALSE);
        setActualInstance(o);
    }

    static {
        schemas.put("AddSuggestedEdit", AddSuggestedEdit.class);
        schemas.put("DeleteSuggestedEdit", DeleteSuggestedEdit.class);
        schemas.put("FormatSuggestedEdit", FormatSuggestedEdit.class);
    }

    @Override
    public Map<String, Class<?>> getSchemas() {
        return SuggestedEdit.schemas;
    }

    /**
     * Set the instance that matches the oneOf child schema, check
     * the instance parameter is valid against the oneOf child schemas:
     * AddSuggestedEdit, DeleteSuggestedEdit, FormatSuggestedEdit
     *
     * It could be an instance of the 'oneOf' schemas.
     */
    @Override
    public void setActualInstance(Object instance) {
        if (instance instanceof AddSuggestedEdit) {
            super.setActualInstance(instance);
            return;
        }

        if (instance instanceof DeleteSuggestedEdit) {
            super.setActualInstance(instance);
            return;
        }

        if (instance instanceof FormatSuggestedEdit) {
            super.setActualInstance(instance);
            return;
        }

        throw new RuntimeException("Invalid instance type. Must be AddSuggestedEdit, DeleteSuggestedEdit, FormatSuggestedEdit");
    }

    /**
     * Get the actual instance, which can be the following:
     * AddSuggestedEdit, DeleteSuggestedEdit, FormatSuggestedEdit
     *
     * @return The actual instance (AddSuggestedEdit, DeleteSuggestedEdit, FormatSuggestedEdit)
     */
    @SuppressWarnings("unchecked")
    @Override
    public Object getActualInstance() {
        return super.getActualInstance();
    }

    /**
     * Get the actual instance of `AddSuggestedEdit`. If the actual instance is not `AddSuggestedEdit`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `AddSuggestedEdit`
     * @throws ClassCastException if the instance is not `AddSuggestedEdit`
     */
    public AddSuggestedEdit getAddSuggestedEdit() throws ClassCastException {
        return (AddSuggestedEdit)super.getActualInstance();
    }

    /**
     * Get the actual instance of `DeleteSuggestedEdit`. If the actual instance is not `DeleteSuggestedEdit`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `DeleteSuggestedEdit`
     * @throws ClassCastException if the instance is not `DeleteSuggestedEdit`
     */
    public DeleteSuggestedEdit getDeleteSuggestedEdit() throws ClassCastException {
        return (DeleteSuggestedEdit)super.getActualInstance();
    }

    /**
     * Get the actual instance of `FormatSuggestedEdit`. If the actual instance is not `FormatSuggestedEdit`,
     * the ClassCastException will be thrown.
     *
     * @return The actual instance of `FormatSuggestedEdit`
     * @throws ClassCastException if the instance is not `FormatSuggestedEdit`
     */
    public FormatSuggestedEdit getFormatSuggestedEdit() throws ClassCastException {
        return (FormatSuggestedEdit)super.getActualInstance();
    }

    /**
     * Validates the JSON Element and throws an exception if issues found
     *
     * @param jsonElement JSON Element
     * @throws IOException if the JSON Element is invalid with respect to SuggestedEdit
     */
    public static void validateJsonElement(JsonElement jsonElement) throws IOException {
        // validate oneOf schemas one by one
        int validCount = 0;
        ArrayList<String> errorMessages = new ArrayList<>();
        // validate the json string with AddSuggestedEdit
        try {
            AddSuggestedEdit.validateJsonElement(jsonElement);
            validCount++;
        } catch (Exception e) {
            errorMessages.add(String.format("Deserialization for AddSuggestedEdit failed with `%s`.", e.getMessage()));
            // continue to the next one
        }
        // validate the json string with DeleteSuggestedEdit
        try {
            DeleteSuggestedEdit.validateJsonElement(jsonElement);
            validCount++;
        } catch (Exception e) {
            errorMessages.add(String.format("Deserialization for DeleteSuggestedEdit failed with `%s`.", e.getMessage()));
            // continue to the next one
        }
        // validate the json string with FormatSuggestedEdit
        try {
            FormatSuggestedEdit.validateJsonElement(jsonElement);
            validCount++;
        } catch (Exception e) {
            errorMessages.add(String.format("Deserialization for FormatSuggestedEdit failed with `%s`.", e.getMessage()));
            // continue to the next one
        }
        if (validCount != 1) {
            throw new IOException(String.format("The JSON string is invalid for SuggestedEdit with oneOf schemas: AddSuggestedEdit, DeleteSuggestedEdit, FormatSuggestedEdit. %d class(es) match the result, expected 1. Detailed failure message for oneOf schemas: %s. JSON: %s", validCount, errorMessages, jsonElement.toString()));
        }
    }

    /**
     * Create an instance of SuggestedEdit given an JSON string
     *
     * @param jsonString JSON string
     * @return An instance of SuggestedEdit
     * @throws IOException if the JSON string is invalid with respect to SuggestedEdit
     */
    public static SuggestedEdit fromJson(String jsonString) throws IOException {
        return JSON.getGson().fromJson(jsonString, SuggestedEdit.class);
    }

    /**
     * Convert an instance of SuggestedEdit to an JSON string
     *
     * @return JSON string
     */
    public String toJson() {
        return JSON.getGson().toJson(this);
    }
}

